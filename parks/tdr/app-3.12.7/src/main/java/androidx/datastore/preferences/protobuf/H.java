package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class H implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final O f18043b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f18044a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    class a implements O {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.O
        public N a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.O
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18045a;

        static {
            int[] iArr = new int[a0.values().length];
            f18045a = iArr;
            try {
                iArr[a0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class c implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private O[] f18046a;

        c(O... oArr) {
            this.f18046a = oArr;
        }

        @Override // androidx.datastore.preferences.protobuf.O
        public N a(Class<?> cls) {
            for (O o10 : this.f18046a) {
                if (o10.b(cls)) {
                    return o10.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.O
        public boolean b(Class<?> cls) {
            for (O o10 : this.f18046a) {
                if (o10.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public H() {
        this(c());
    }

    private static boolean b(N n10) {
        return b.f18045a[n10.c().ordinal()] != 1;
    }

    private static O c() {
        return new c(C2297v.c(), d());
    }

    private static O d() {
        if (b0.f18093d) {
            return f18043b;
        }
        try {
            return (O) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f18043b;
        }
    }

    private static <T> f0<T> e(Class<T> cls, N n10) {
        if (f(cls)) {
            return T.O(cls, n10, X.b(), F.b(), h0.L(), b(n10) ? C2293q.b() : null, M.b());
        }
        V vA = X.a();
        AbstractC2291o<?> abstractC2291oA = null;
        D dA = F.a();
        l0<?, ?> l0VarK = h0.K();
        if (b(n10)) {
            abstractC2291oA = C2293q.a();
        }
        return T.O(cls, n10, vA, dA, l0VarK, abstractC2291oA, M.a());
    }

    private static boolean f(Class<?> cls) {
        return b0.f18093d || AbstractC2298w.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public <T> f0<T> a(Class<T> cls) {
        h0.H(cls);
        N nA = this.f18044a.a(cls);
        if (nA.a()) {
            return f(cls) ? U.l(h0.L(), C2293q.b(), nA.b()) : U.l(h0.K(), C2293q.a(), nA.b());
        }
        return e(cls, nA);
    }

    private H(O o10) {
        this.f18044a = (O) C2300y.b(o10, "messageInfoFactory");
    }
}
