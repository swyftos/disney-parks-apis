package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class y {
    static final Class<?> a = c();

    public static z a() {
        z zVarB = b("getEmptyRegistry");
        return zVarB != null ? zVarB : z.e;
    }

    private static final z b(String str) {
        Class<?> cls = a;
        if (cls == null) {
            return null;
        }
        try {
            return (z) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class<?> c() {
        try {
            int i = x.k;
            return x.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
