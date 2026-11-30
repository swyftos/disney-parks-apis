package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class c1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c1 f7692c = new c1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f7693d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, g1<?>> f7695b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h1 f7694a = new j0();

    private c1() {
    }

    public static c1 a() {
        return f7692c;
    }

    public g1<?> b(Class<?> cls, g1<?> g1Var) {
        z.b(cls, "messageType");
        z.b(g1Var, "schema");
        return this.f7695b.putIfAbsent(cls, g1Var);
    }

    public <T> g1<T> c(Class<T> cls) {
        z.b(cls, "messageType");
        g1<T> g1VarA = (g1) this.f7695b.get(cls);
        if (g1VarA == null) {
            g1VarA = this.f7694a.a(cls);
            g1<T> g1Var = (g1<T>) b(cls, g1VarA);
            if (g1Var != null) {
                return g1Var;
            }
        }
        return g1VarA;
    }

    public <T> g1<T> d(T t6) {
        return c(t6.getClass());
    }
}
