package com.google.common.base;

import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class o {
    private static final n a = c();

    private static final class b implements n {
        private b() {
        }
    }

    static String a(String str) {
        if (e(str)) {
            return null;
        }
        return str;
    }

    static String b(double d) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d));
    }

    private static n c() {
        return new b();
    }

    static String d(String str) {
        return str == null ? "" : str;
    }

    static boolean e(String str) {
        return str == null || str.isEmpty();
    }
}
