package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class i0 {
    private static final g0 a = c();
    private static final g0 b = new h0();

    static g0 a() {
        return a;
    }

    static g0 b() {
        return b;
    }

    private static g0 c() {
        if (c1.d) {
            return null;
        }
        try {
            return (g0) Class.forName("com.google.crypto.tink.shaded.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
