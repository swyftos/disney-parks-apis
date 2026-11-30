package com.google.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class s {
    private static final q<?> a = new r();
    private static final q<?> b = c();

    static q<?> a() {
        q<?> qVar = b;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static q<?> b() {
        return a;
    }

    private static q<?> c() {
        try {
            return (q) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
