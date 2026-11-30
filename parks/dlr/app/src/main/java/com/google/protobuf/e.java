package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class e {
    private static final Class<?> a = a("libcore.io.Memory");
    private static final boolean b = false;

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return a;
    }

    static boolean c() {
        return true;
    }
}
