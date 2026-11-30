package com.snap.camerakit.internal;

import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yn5 {
    public String a = null;
    public Boolean b = null;

    public static String b(String str, Object[] objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public final yn5 a(String str) {
        String.format(Locale.ROOT, str, 0);
        this.a = str;
        return this;
    }
}
