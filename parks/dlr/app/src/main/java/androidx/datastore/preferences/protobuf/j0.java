package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class j0 implements h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q0 f7689b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f7690a;

    class a implements q0 {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public p0 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7691a;

        static {
            int[] iArr = new int[b1.values().length];
            f7691a = iArr;
            try {
                iArr[b1.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private static class c implements q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q0[] f7692a;

        c(q0... q0VarArr) {
            this.f7692a = q0VarArr;
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public p0 a(Class<?> cls) {
            for (q0 q0Var : this.f7692a) {
                if (q0Var.b(cls)) {
                    return q0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.q0
        public boolean b(Class<?> cls) {
            for (q0 q0Var : this.f7692a) {
                if (q0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public j0() {
        this(c());
    }

    private static boolean b(p0 p0Var) {
        return b.f7691a[p0Var.c().ordinal()] != 1;
    }

    private static q0 c() {
        return new c(w.c(), d());
    }

    private static q0 d() {
        if (c1.f7611d) {
            return f7689b;
        }
        try {
            return (q0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f7689b;
        }
    }

    private static <T> g1<T> e(Class<T> cls, p0 p0Var) {
        if (f(cls)) {
            return u0.L(cls, p0Var, y0.b(), h0.b(), i1.L(), b(p0Var) ? r.b() : null, o0.b());
        }
        w0 w0VarA = y0.a();
        p<?> pVarA = null;
        f0 f0VarA = h0.a();
        n1<?, ?> n1VarK = i1.K();
        if (b(p0Var)) {
            pVarA = r.a();
        }
        return u0.L(cls, p0Var, w0VarA, f0VarA, n1VarK, pVarA, o0.a());
    }

    private static boolean f(Class<?> cls) {
        return c1.f7611d || x.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.h1
    public <T> g1<T> a(Class<T> cls) {
        i1.H(cls);
        p0 p0VarA = this.f7690a.a(cls);
        if (p0VarA.a()) {
            return f(cls) ? v0.i(i1.L(), r.b(), p0VarA.b()) : v0.i(i1.K(), r.a(), p0VarA.b());
        }
        return e(cls, p0VarA);
    }

    private j0(q0 q0Var) {
        this.f7690a = (q0) z.b(q0Var, "messageInfoFactory");
    }
}
