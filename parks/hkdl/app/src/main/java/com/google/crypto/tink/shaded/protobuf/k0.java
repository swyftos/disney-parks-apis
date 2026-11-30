package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class k0 implements h1 {
    private static final r0 b = new a();
    private final r0 a;

    class a implements r0 {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r0
        public q0 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r0
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b1.values().length];
            a = iArr;
            try {
                iArr[b1.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private static class c implements r0 {
        private r0[] a;

        c(r0... r0VarArr) {
            this.a = r0VarArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r0
        public q0 a(Class<?> cls) {
            for (r0 r0Var : this.a) {
                if (r0Var.b(cls)) {
                    return r0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r0
        public boolean b(Class<?> cls) {
            for (r0 r0Var : this.a) {
                if (r0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public k0() {
        this(c());
    }

    private static boolean b(q0 q0Var) {
        return b.a[q0Var.c().ordinal()] != 1;
    }

    private static r0 c() {
        return new c(x.c(), d());
    }

    private static r0 d() {
        if (c1.d) {
            return b;
        }
        try {
            return (r0) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return b;
        }
    }

    private static <T> g1<T> e(Class<T> cls, q0 q0Var) {
        if (f(cls)) {
            return v0.P(cls, q0Var, z0.b(), i0.b(), i1.L(), b(q0Var) ? s.b() : null, p0.b());
        }
        x0 x0VarA = z0.a();
        q<?> qVarA = null;
        g0 g0VarA = i0.a();
        n1<?, ?> n1VarK = i1.K();
        if (b(q0Var)) {
            qVarA = s.a();
        }
        return v0.P(cls, q0Var, x0VarA, g0VarA, n1VarK, qVarA, p0.a());
    }

    private static boolean f(Class<?> cls) {
        return c1.d || y.class.isAssignableFrom(cls);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public <T> g1<T> a(Class<T> cls) {
        i1.H(cls);
        q0 q0VarA = this.a.a(cls);
        if (q0VarA.a()) {
            return f(cls) ? w0.j(i1.L(), s.b(), q0VarA.b()) : w0.j(i1.K(), s.a(), q0VarA.b());
        }
        return e(cls, q0VarA);
    }

    private k0(r0 r0Var) {
        this.a = (r0) a0.b(r0Var, "messageInfoFactory");
    }
}
