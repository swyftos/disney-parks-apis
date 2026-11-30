package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class b1 {
    private static final b1 c = new b1();
    private final ConcurrentMap<Class<?>, f1<?>> b = new ConcurrentHashMap();
    private final g1 a = new i0();

    private b1() {
    }

    public static b1 a() {
        return c;
    }

    public f1<?> b(Class<?> cls, f1<?> f1Var) {
        z.b(cls, "messageType");
        z.b(f1Var, "schema");
        return this.b.putIfAbsent(cls, f1Var);
    }

    public <T> f1<T> c(Class<T> cls) {
        z.b(cls, "messageType");
        f1<T> f1VarA = (f1) this.b.get(cls);
        if (f1VarA == null) {
            f1VarA = this.a.a(cls);
            f1<T> f1Var = (f1<T>) b(cls, f1VarA);
            if (f1Var != null) {
                return f1Var;
            }
        }
        return f1VarA;
    }

    public <T> f1<T> d(T t) {
        return c(t.getClass());
    }
}
