package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b0 f8740c = new b0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f8741d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, f0<?>> f8743b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f8742a = new H();

    private b0() {
    }

    public static b0 a() {
        return f8740c;
    }

    public f0<?> b(Class<?> cls, f0<?> f0Var) {
        C0827y.b(cls, "messageType");
        C0827y.b(f0Var, "schema");
        return this.f8743b.putIfAbsent(cls, f0Var);
    }

    public <T> f0<T> c(Class<T> cls) {
        C0827y.b(cls, "messageType");
        f0<T> f0VarA = (f0) this.f8743b.get(cls);
        if (f0VarA == null) {
            f0VarA = this.f8742a.a(cls);
            f0<T> f0Var = (f0<T>) b(cls, f0VarA);
            if (f0Var != null) {
                return f0Var;
            }
        }
        return f0VarA;
    }

    public <T> f0<T> d(T t5) {
        return c(t5.getClass());
    }
}
