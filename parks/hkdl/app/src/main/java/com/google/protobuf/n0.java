package com.google.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class n0 {
    private static final l0 a = c();
    private static final l0 b = new m0();

    static l0 a() {
        return a;
    }

    static l0 b() {
        return b;
    }

    private static l0 c() {
        try {
            return (l0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
