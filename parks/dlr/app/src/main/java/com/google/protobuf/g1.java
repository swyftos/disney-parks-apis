package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class g1 {
    private static final d1 a = c();
    private static final d1 b = new f1();

    static d1 a() {
        return a;
    }

    static d1 b() {
        return b;
    }

    private static d1 c() {
        try {
            return (d1) e1.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
