package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class v1 {
    private static final s1 a = c();
    private static final s1 b = new u1();

    static s1 a() {
        return a;
    }

    static s1 b() {
        return b;
    }

    private static s1 c() {
        try {
            return (s1) t1.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
