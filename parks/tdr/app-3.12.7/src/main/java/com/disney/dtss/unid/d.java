package com.disney.dtss.unid;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f25663a = new AtomicBoolean(false);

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
        } catch (MissingResourceException e10) {
            Log.w("Util", e10);
            return null;
        }
    }

    public static String c(String str) {
        return (str == null || TextUtils.isEmpty(str)) ? str : str.replaceAll("\\s+", "");
    }
}
