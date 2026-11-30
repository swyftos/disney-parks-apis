package com.google.common.base;

import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class r {
    private static final q a = d();

    private static final class b implements q {
        private b() {
        }
    }

    static String a(String str) {
        if (f(str)) {
            return null;
        }
        return str;
    }

    static String b(double d) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d));
    }

    static <T extends Enum<T>> p<T> c(Class<T> cls, String str) {
        WeakReference<? extends Enum<?>> weakReference = h.a(cls).get(str);
        return weakReference == null ? p.a() : p.b(cls.cast(weakReference.get()));
    }

    private static q d() {
        return new b();
    }

    static String e(String str) {
        return str == null ? "" : str;
    }

    static boolean f(String str) {
        return str == null || str.isEmpty();
    }
}
