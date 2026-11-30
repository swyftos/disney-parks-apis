package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class b2 {
    private static final b2 c = new b2();
    private final ConcurrentMap<Class<?>, i2<?>> b = new ConcurrentHashMap();
    private final j2 a = new x0();

    private b2() {
    }

    public static b2 a() {
        return c;
    }

    public <T> void b(T t, f2 f2Var, z zVar) throws IOException {
        e(t).g(t, f2Var, zVar);
    }

    public i2<?> c(Class<?> cls, i2<?> i2Var) {
        m0.b(cls, "messageType");
        m0.b(i2Var, "schema");
        return this.b.putIfAbsent(cls, i2Var);
    }

    public <T> i2<T> d(Class<T> cls) {
        m0.b(cls, "messageType");
        i2<T> i2VarA = (i2) this.b.get(cls);
        if (i2VarA == null) {
            i2VarA = this.a.a(cls);
            i2<T> i2Var = (i2<T>) c(cls, i2VarA);
            if (i2Var != null) {
                return i2Var;
            }
        }
        return i2VarA;
    }

    public <T> i2<T> e(T t) {
        return d(t.getClass());
    }
}
