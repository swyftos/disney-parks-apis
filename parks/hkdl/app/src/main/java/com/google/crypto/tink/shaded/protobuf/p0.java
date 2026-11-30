package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class p0 {
    private static final n0 a = c();
    private static final n0 b = new o0();

    static n0 a() {
        return a;
    }

    static n0 b() {
        return b;
    }

    private static n0 c() {
        if (c1.d) {
            return null;
        }
        try {
            return (n0) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
