package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b0 f18092c = new b0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f18093d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, f0<?>> f18095b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f18094a = new H();

    private b0() {
    }

    public static b0 a() {
        return f18092c;
    }

    public f0<?> b(Class<?> cls, f0<?> f0Var) {
        C2300y.b(cls, "messageType");
        C2300y.b(f0Var, "schema");
        return this.f18095b.putIfAbsent(cls, f0Var);
    }

    public <T> f0<T> c(Class<T> cls) {
        C2300y.b(cls, "messageType");
        f0<T> f0VarA = (f0) this.f18095b.get(cls);
        if (f0VarA == null) {
            f0VarA = this.f18094a.a(cls);
            f0<T> f0Var = (f0<T>) b(cls, f0VarA);
            if (f0Var != null) {
                return f0Var;
            }
        }
        return f0VarA;
    }

    public <T> f0<T> d(T t10) {
        return c(t10.getClass());
    }
}
