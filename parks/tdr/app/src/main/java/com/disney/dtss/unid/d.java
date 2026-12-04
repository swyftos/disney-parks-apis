package com.disney.dtss.unid;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f16185a = new AtomicBoolean(false);

    public static boolean a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static String b() {
        try {
            Locale locale = Locale.getDefault();
            return String.format("%s-%s", locale.getISO3Language(), locale.getISO3Country());
        } catch (MissingResourceException e5) {
            Log.w("Util", e5);
            return null;
        }
    }

    public static String c(String str) {
        return (str == null || TextUtils.isEmpty(str)) ? str : str.replaceAll("\\s+", "");
    }
}
