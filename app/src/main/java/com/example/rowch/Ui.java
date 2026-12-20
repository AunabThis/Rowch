package com.example.rowch;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Ui {

    /** Keeps content out of the status bar / navigation bar / keyboard. */
    public static void applyInsets(View v) {
        final int l = v.getPaddingLeft(), t = v.getPaddingTop(),
                r = v.getPaddingRight(), b = v.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(v, (view, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            view.setPadding(l + bars.left, t + bars.top, r + bars.right, b + bars.bottom);
            return insets;
        });
    }

    /** Opens the phone dialer. Change the number to your local emergency number. */
    public static final String EMERGENCY_NUMBER = "1122";

    public static void dialEmergency(Context c) {
        c.startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + EMERGENCY_NUMBER)));
    }
}
