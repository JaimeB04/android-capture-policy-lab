package edu.capturelab.demo;

import android.app.Activity;
import android.content.Intent;
import android.graphics.*;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

public class LabActivity extends Activity {
    static final int INK = 0xff183732, PAPER = 0xfff3efe5, ACCENT = 0xffa43b25;
    boolean protectedWindow() { return false; }
    int dp(int n) { return Math.round(getResources().getDisplayMetrics().density * n); }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        boolean secure = protectedWindow();
        if (secure) getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        getWindow().setStatusBarColor(INK);
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(PAPER);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(30), dp(24), dp(24));
        scroll.addView(page);
        label(page, "CAPTURE POLICY LAB", 13, ACCENT);
        label(page, secure ? "Protected window" : "Baseline window", 32, INK);
        label(page, "Mock transit specimen", 19, INK);
        page.addView(new Specimen(), new LinearLayout.LayoutParams(-1, dp(250)));
        label(page, "Alder Studio  →  Paper Junction", 21, INK);
        label(page, secure ? "This window requests FLAG_SECURE." : "This window uses the default capture policy.", 16, INK);
        Button switchMode = new Button(this);
        switchMode.setText(secure ? "Return to baseline" : "Open protected window");
        switchMode.setOnClickListener(v -> {
            if (secure) finish();
            else startActivity(new Intent(this, ProtectedActivity.class));
        });
        page.addView(switchMode);
        setContentView(scroll);
    }

    void label(LinearLayout page, String value, int size, int color) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextColor(color);
        text.setTextSize(size);
        text.setPadding(0, dp(4), 0, dp(8));
        page.addView(text);
    }

    final class Specimen extends View {
        final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        Specimen() {
            super(LabActivity.this);
            setContentDescription("Decorative mock QR grid marked LAB ONLY. No encoded data.");
        }
        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float side = Math.min(getWidth(), getHeight());
            canvas.save();
            canvas.translate((getWidth()-side)/2, (getHeight()-side)/2);
            canvas.scale(side/240f, side/240f);
            canvas.drawColor(0xffe1e9dd);
            paint.setColor(INK);
            // A fixed illustration with no QR encoding or finder patterns.
            for (int row=0; row<17; row++) {
                for (int col=0; col<17; col++) {
                    if ((row*7 + col*5 + row*col) % 11 < 5) {
                        int x = 35+col*10, y = 35+row*10;
                        canvas.drawRect(x,y,x+9,y+9,paint);
                    }
                }
            }
            canvas.rotate(-12,120,120);
            paint.setColor(ACCENT);
            canvas.drawRect(14,99,226,141,paint);
            paint.setColor(-1);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            paint.setTextSize(27);
            canvas.drawText("LAB ONLY",120,130,paint);
            canvas.restore();
        }
    }
}
