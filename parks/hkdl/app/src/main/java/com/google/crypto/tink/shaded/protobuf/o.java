package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class o {
    static final Class<?> a = c();

    public static p a() {
        p pVarB = b("getEmptyRegistry");
        return pVarB != null ? pVarB : p.c;
    }

    private static final p b(String str) {
        Class<?> cls = a;
        if (cls == null) {
            return null;
        }
        try {
            return (p) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class<?> c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
