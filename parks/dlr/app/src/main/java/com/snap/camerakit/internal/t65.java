package com.snap.camerakit.internal;

import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class t65 {
    public static final String a(String str) {
        Locale locale = Locale.ROOT;
        vc0.i(locale, "ROOT");
        String lowerCase = str.toLowerCase(locale);
        vc0.i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
