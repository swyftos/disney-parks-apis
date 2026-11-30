package com.google.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class x0 {
    private static final v0 a = c();
    private static final v0 b = new w0();

    static v0 a() {
        return a;
    }

    static v0 b() {
        return b;
    }

    private static v0 c() {
        try {
            return (v0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
