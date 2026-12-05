package com.mina.grouplist;

import android.content.Context;
import android.webkit.JavascriptInterface;
import java.util.Locale;

/** The app language (Arabic or English) chosen in Settings, for the texts made outside the page: notifications, alerts, widgets. */
public class MKLang {
    private final Context c;
    public MKLang(Context c) { this.c = c.getApplicationContext(); }
    @JavascriptInterface public void set(String l) { c.getSharedPreferences("mklang", Context.MODE_PRIVATE).edit().putString("lang", "ar".equals(l) ? "ar" : "en").apply(); }
    @JavascriptInterface public String get() { return ar(c) ? "ar" : "en"; }
    public static boolean ar(Context c) {
        String l = c.getSharedPreferences("mklang", Context.MODE_PRIVATE).getString("lang", "");
        return l.isEmpty() ? "ar".equals(Locale.getDefault().getLanguage()) : "ar".equals(l);
    }
    /** English text, or its Arabic when the app is in Arabic. */
    public static String L(Context c, String en, String ar) { return ar(c) ? ar : en; }
}
