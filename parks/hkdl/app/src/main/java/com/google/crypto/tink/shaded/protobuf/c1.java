package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class c1 {
    private static final c1 c = new c1();
    static boolean d = false;
    private final ConcurrentMap<Class<?>, g1<?>> b = new ConcurrentHashMap();
    private final h1 a = new k0();

    private c1() {
    }

    public static c1 a() {
        return c;
    }

    public g1<?> b(Class<?> cls, g1<?> g1Var) {
        a0.b(cls, "messageType");
        a0.b(g1Var, "schema");
        return this.b.putIfAbsent(cls, g1Var);
    }

    public <T> g1<T> c(Class<T> cls) {
        a0.b(cls, "messageType");
        g1<T> g1VarA = (g1) this.b.get(cls);
        if (g1VarA == null) {
            g1VarA = this.a.a(cls);
            g1<T> g1Var = (g1<T>) b(cls, g1VarA);
            if (g1Var != null) {
                return g1Var;
            }
        }
        return g1VarA;
    }

    public <T> g1<T> d(T t) {
        return c(t.getClass());
    }
}
