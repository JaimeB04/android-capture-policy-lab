"""Build and verify the classroom APK with the Android SDK and a local demo key."""
import os
from pathlib import Path
import subprocess
import tempfile
import zipfile

root = Path(__file__).resolve().parent
sdk = Path(os.environ["ANDROID_HOME"])
platform = sdk / "platforms/android-35/android.jar"
tools = sdk / "build-tools/35.0.0"
jdk = Path(os.environ["JAVA_HOME"]) / "bin"
exe = ".exe" if os.name == "nt" else ""
apk = root / "download/capture-policy-lab.apk"
key = Path.home() / ".android/capture-policy-lab-demo.p12"

def run(*args):
    subprocess.run(list(map(str, args)), check=True)

with tempfile.TemporaryDirectory() as tmp:
    work = Path(tmp)
    classes = work / "classes"
    classes.mkdir()
    run(jdk / ("javac"+exe), "--release", "8", "-encoding", "UTF-8", "-cp", platform,
        "-d", classes, *sorted((root/"src").glob("*.java")))
    run(jdk / ("java"+exe), "-cp", tools/"lib/d8.jar", "com.android.tools.r8.D8",
        "--min-api", "24", "--lib", platform, "--output", work, *classes.rglob("*.class"))
    unsigned = work / "unsigned.apk"
    run(tools/("aapt"+exe), "package", "-f", "-M", root/"AndroidManifest.xml",
        "-I", platform, "-F", unsigned)
    with zipfile.ZipFile(unsigned, "a") as archive:
        archive.write(work/"classes.dex", "classes.dex")
    aligned = work/"aligned.apk"
    run(tools/("zipalign"+exe), "-f", "4", unsigned, aligned)
    key.parent.mkdir(parents=True, exist_ok=True)
    if not key.exists():
        run(jdk/("keytool"+exe), "-genkeypair", "-storetype", "PKCS12", "-keystore", key,
            "-storepass", "android", "-alias", "lab", "-keyalg", "RSA", "-keysize", "3072",
            "-validity", "3650", "-dname", "CN=Capture Policy Lab Demo")
    signer = [jdk/("java"+exe), "-jar", tools/"lib/apksigner.jar"]
    signed = work/"signed.apk"
    run(*signer, "sign", "--ks", key, "--ks-pass", "pass:android", "--out", signed, aligned)
    run(*signer, "verify", "--verbose", signed)
    run(tools/("aapt"+exe), "dump", "badging", signed)
    apk.parent.mkdir(exist_ok=True)
    apk.write_bytes(signed.read_bytes())
print(apk)
