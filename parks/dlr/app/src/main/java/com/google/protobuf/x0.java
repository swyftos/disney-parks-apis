package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class x0 implements j2 {
    private static final j1 b = new a();
    private final j1 a;

    class a implements j1 {
        a() {
        }

        @Override // com.google.protobuf.j1
        public i1 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.j1
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a2.values().length];
            a = iArr;
            try {
                iArr[a2.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private static class c implements j1 {
        private j1[] a;

        c(j1... j1VarArr) {
            this.a = j1VarArr;
        }

        @Override // com.google.protobuf.j1
        public i1 a(Class<?> cls) {
            for (j1 j1Var : this.a) {
                if (j1Var.b(cls)) {
                    return j1Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.j1
        public boolean b(Class<?> cls) {
            for (j1 j1Var : this.a) {
                if (j1Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public x0() {
        this(c());
    }

    private static boolean b(i1 i1Var) {
        return b.a[i1Var.c().ordinal()] != 1;
    }

    private static j1 c() {
        return new c(j0.c(), d());
    }

    private static j1 d() {
        try {
            int i = o.d;
            return (j1) o.class.getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return b;
        }
    }

    private static <T> i2<T> e(Class<T> cls, i1 i1Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return b(i1Var) ? p1.Q(cls, i1Var, v1.b(), v0.b(), k2.N(), d0.b(), g1.b()) : p1.Q(cls, i1Var, v1.b(), v0.b(), k2.N(), null, g1.b());
        }
        return b(i1Var) ? p1.Q(cls, i1Var, v1.a(), v0.a(), k2.M(), d0.a(), g1.a()) : p1.Q(cls, i1Var, v1.a(), v0.a(), k2.M(), null, g1.a());
    }

    @Override // com.google.protobuf.j2
    public <T> i2<T> a(Class<T> cls) {
        k2.I(cls);
        i1 i1VarA = this.a.a(cls);
        if (i1VarA.a()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? q1.j(k2.N(), d0.b(), i1VarA.b()) : q1.j(k2.M(), d0.a(), i1VarA.b());
        }
        return e(cls, i1VarA);
    }

    private x0(j1 j1Var) {
        this.a = (j1) m0.b(j1Var, "messageInfoFactory");
    }
}
