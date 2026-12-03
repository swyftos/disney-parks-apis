package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class H implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final O f8691b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f8692a;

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
        static final /* synthetic */ int[] f8693a;

        static {
            int[] iArr = new int[a0.values().length];
            f8693a = iArr;
            try {
                iArr[a0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class c implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private O[] f8694a;

        c(O... oArr) {
            this.f8694a = oArr;
        }

        @Override // androidx.datastore.preferences.protobuf.O
        public N a(Class<?> cls) {
            for (O o5 : this.f8694a) {
                if (o5.b(cls)) {
                    return o5.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.O
        public boolean b(Class<?> cls) {
            for (O o5 : this.f8694a) {
                if (o5.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public H() {
        this(c());
    }

    private static boolean b(N n5) {
        return b.f8693a[n5.c().ordinal()] != 1;
    }

    private static O c() {
        return new c(C0824v.c(), d());
    }

    private static O d() {
        if (b0.f8741d) {
            return f8691b;
        }
        try {
            return (O) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f8691b;
        }
    }

    private static <T> f0<T> e(Class<T> cls, N n5) {
        if (f(cls)) {
            return T.O(cls, n5, X.b(), F.b(), h0.L(), b(n5) ? C0820q.b() : null, M.b());
        }
        V vA = X.a();
        AbstractC0818o<?> abstractC0818oA = null;
        D dA = F.a();
        l0<?, ?> l0VarK = h0.K();
        if (b(n5)) {
            abstractC0818oA = C0820q.a();
        }
        return T.O(cls, n5, vA, dA, l0VarK, abstractC0818oA, M.a());
    }

    private static boolean f(Class<?> cls) {
        return b0.f8741d || AbstractC0825w.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public <T> f0<T> a(Class<T> cls) {
        h0.H(cls);
        N nA = this.f8692a.a(cls);
        if (nA.a()) {
            return f(cls) ? U.l(h0.L(), C0820q.b(), nA.b()) : U.l(h0.K(), C0820q.a(), nA.b());
        }
        return e(cls, nA);
    }

    private H(O o5) {
        this.f8692a = (O) C0827y.b(o5, "messageInfoFactory");
    }
}
