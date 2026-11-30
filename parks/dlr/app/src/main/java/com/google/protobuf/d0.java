package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class d0 {
    private static final a0<?> a = new c0();
    private static final a0<?> b = c();

    static a0<?> a() {
        a0<?> a0Var = b;
        if (a0Var != null) {
            return a0Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static a0<?> b() {
        return a;
    }

    private static a0<?> c() {
        try {
            int i = b0.b;
            return (a0) b0.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
