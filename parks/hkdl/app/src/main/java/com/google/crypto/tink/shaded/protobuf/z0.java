package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class z0 {
    private static final x0 a = c();
    private static final x0 b = new y0();

    static x0 a() {
        return a;
    }

    static x0 b() {
        return b;
    }

    private static x0 c() {
        if (c1.d) {
            return null;
        }
        try {
            return (x0) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
