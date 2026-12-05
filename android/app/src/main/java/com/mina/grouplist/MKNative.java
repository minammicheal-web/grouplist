package com.mina.grouplist;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* Shared native helpers for Mina's Material kit (same file in every app): haptics and Material You colours. */
public class MKNative {
    private final Activity act;
    private final WebView web;

    public MKNative(Activity act, WebView web) { this.act = act; this.web = web; }

    /* kind: tick | tap | long | confirm | reject */
    @JavascriptInterface
    public void haptic(final String kind) {
        act.runOnUiThread(new Runnable() { public void run() {
            int c = HapticFeedbackConstants.VIRTUAL_KEY;
            if ("tick".equals(kind)) c = Build.VERSION.SDK_INT >= 27 ? HapticFeedbackConstants.TEXT_HANDLE_MOVE : HapticFeedbackConstants.CLOCK_TICK;
            else if ("long".equals(kind)) c = HapticFeedbackConstants.LONG_PRESS;
            else if ("confirm".equals(kind)) c = Build.VERSION.SDK_INT >= 30 ? HapticFeedbackConstants.CONFIRM : HapticFeedbackConstants.VIRTUAL_KEY;
            else if ("reject".equals(kind)) c = Build.VERSION.SDK_INT >= 30 ? HapticFeedbackConstants.REJECT : HapticFeedbackConstants.LONG_PRESS;
            try { web.performHapticFeedback(c); } catch (Exception ignored) { }
        }});
    }

    /* Material You palette from the wallpaper (Android 12+), as JSON {"a":[...13 accent1 shades],"n":[...neutral1]} or "" */
    @JavascriptInterface
    public String sysColors() {
        if (Build.VERSION.SDK_INT < 31) return "";
        try {
            int[] a = {android.R.color.system_accent1_0, android.R.color.system_accent1_10, android.R.color.system_accent1_50, android.R.color.system_accent1_100,
                android.R.color.system_accent1_200, android.R.color.system_accent1_300, android.R.color.system_accent1_400, android.R.color.system_accent1_500,
                android.R.color.system_accent1_600, android.R.color.system_accent1_700, android.R.color.system_accent1_800, android.R.color.system_accent1_900, android.R.color.system_accent1_1000};
            int[] n = {android.R.color.system_neutral1_0, android.R.color.system_neutral1_10, android.R.color.system_neutral1_50, android.R.color.system_neutral1_100,
                android.R.color.system_neutral1_200, android.R.color.system_neutral1_300, android.R.color.system_neutral1_400, android.R.color.system_neutral1_500,
                android.R.color.system_neutral1_600, android.R.color.system_neutral1_700, android.R.color.system_neutral1_800, android.R.color.system_neutral1_900, android.R.color.system_neutral1_1000};
            StringBuilder sb = new StringBuilder("{\"a\":[");
            for (int i = 0; i < a.length; i++) { if (i > 0) sb.append(','); sb.append('"').append(hex(act.getColor(a[i]))).append('"'); }
            sb.append("],\"n\":[");
            for (int i = 0; i < n.length; i++) { if (i > 0) sb.append(','); sb.append('"').append(hex(act.getColor(n[i]))).append('"'); }
            return sb.append("]}").toString();
        } catch (Exception e) { return ""; }
    }

    private static String hex(int c) { return String.format("#%06X", 0xFFFFFF & c); }
}
