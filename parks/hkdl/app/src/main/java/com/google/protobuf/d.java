package com.google.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class d {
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
