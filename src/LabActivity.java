package edu.capturelab.demo;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

public class LabActivity extends Activity {
    static final int NAVY = 0xff132b43, MINT = 0xffa8ecd6, PAPER = 0xfff3f6f5;
    static final int MUTED = 0xff415b66, SIGNAL = 0xffffd564;
    boolean protectedWindow() { return false; }
    int dp(int value) { return Math.round(getResources().getDisplayMetrics().density * value); }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        boolean secure = protectedWindow();
        if (secure) getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        getWindow().setStatusBarColor(NAVY);
        getWindow().setNavigationBarColor(NAVY);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(PAPER);
        LinearLayout page = column(0);
        scroll.addView(page);
        LinearLayout header = column(20);
        header.setBackgroundColor(NAVY);
        page.addView(header);
        label(header, "CAPTURE POLICY LAB", 13, MINT, true);
        label(header, secure ? "Protected window" : "Baseline window", 32, -1, true);
        label(header, secure ? "Trial B   /   FLAG_SECURE enabled" : "Trial A   /   Default capture policy", 16, -1, false);

        LinearLayout body = column(18);
        page.addView(body);
        LinearLayout card = column(16);
        GradientDrawable panel = new GradientDrawable();
        panel.setColor(-1);
        panel.setCornerRadius(dp(14));
        panel.setStroke(dp(1), 0xffcbd8d8);
        card.setBackground(panel);
        body.addView(card);
        label(card, "SYNTHETIC TRANSIT SAMPLE", 13, MUTED, true);
        label(card, "Alder Studio  →  Paper Junction", 22, NAVY, true);
        card.addView(new Specimen(), new LinearLayout.LayoutParams(-1, dp(202)));
        label(card, "Classroom illustration · No travel value", 15, MUTED, false);

        label(body, "Compare captures", 20, NAVY, true);
        label(body, "Take a system screenshot here. For video, start the recorder in baseline and switch windows.", 16, MUTED, false);
        Button action = new Button(this);
        action.setText(secure ? "Return to baseline" : "Open protected window");
        action.setAllCaps(false);
        action.setTextSize(17);
        action.setMinHeight(dp(52));
        action.setTextColor(-1);
        action.setBackgroundTintList(ColorStateList.valueOf(NAVY));
        action.setOnClickListener(v -> {
            if (secure) finish();
            else startActivity(new Intent(this, ProtectedActivity.class));
        });
        body.addView(action);
        setContentView(scroll);
    }

    LinearLayout column(int pad) {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        int inset = dp(pad);
        container.setPadding(inset, inset, inset, inset);
        return container;
    }

    void label(LinearLayout parent, String value, int size, int color, boolean bold) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextColor(color);
        text.setTextSize(size);
        if (bold) text.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        text.setPadding(0, dp(4), 0, dp(6));
        parent.addView(text);
    }

    final class Specimen extends View {
        final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        Specimen() {
            super(LabActivity.this);
            setContentDescription("Fictional transit diagram with a decorative grid marked LAB ONLY. No encoded data.");
        }
        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawColor(0xffe8f5f0);
            float scale = Math.min(getWidth()/300f, getHeight()/202f);
            canvas.save();
            canvas.translate((getWidth()-300*scale)/2, (getHeight()-202*scale)/2);
            canvas.scale(scale, scale);
            paint.setColor(0xff32705f);
            paint.setStrokeWidth(4);
            Path line = new Path();
            line.moveTo(12, 137);
            line.lineTo(42, 137);
            line.lineTo(79, 100);
            line.lineTo(221, 100);
            line.lineTo(258, 63);
            line.lineTo(288, 63);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawPath(line, paint);
            paint.setStyle(Paint.Style.FILL);
            station(canvas, 16, 137);
            station(canvas, 284, 63);
            paint.setColor(-1);
            canvas.drawRoundRect(70, 12, 230, 190, 8, 8, paint);
            paint.setColor(NAVY);
            // Decorative cells only. This drawing has no encoded payload.
            for (int row=0; row<17; row++) {
                for (int col=0; col<17; col++) {
                    if ((row*7 + col*5 + row*col) % 11 < 5) {
                        int x = 82+col*8, y = 32+row*8;
                        canvas.drawRect(x,y,x+7,y+7,paint);
                    }
                }
            }
            canvas.rotate(-8,150,101);
            paint.setColor(SIGNAL);
            canvas.drawRect(54,79,246,123,paint);
            paint.setColor(NAVY);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            paint.setTextSize(29);
            canvas.drawText("LAB ONLY",150,111,paint);
            canvas.restore();
        }
        void station(Canvas canvas, int x, int y) {
            paint.setColor(NAVY);
            canvas.drawCircle(x,y,9,paint);
            paint.setColor(MINT);
            canvas.drawCircle(x,y,5,paint);
        }
    }
}
