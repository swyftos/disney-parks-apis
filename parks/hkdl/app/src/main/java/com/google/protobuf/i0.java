package com.google.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class i0 implements g1 {
    private static final p0 b = new a();
    private final p0 a;

    class a implements p0 {
        a() {
        }

        @Override // com.google.protobuf.p0
        public o0 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.p0
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    private static class b implements p0 {
        private p0[] a;

        b(p0... p0VarArr) {
            this.a = p0VarArr;
        }

        @Override // com.google.protobuf.p0
        public o0 a(Class<?> cls) {
            for (p0 p0Var : this.a) {
                if (p0Var.b(cls)) {
                    return p0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.p0
        public boolean b(Class<?> cls) {
            for (p0 p0Var : this.a) {
                if (p0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public i0() {
        this(b());
    }

    private static p0 b() {
        return new b(x.c(), c());
    }

    private static p0 c() {
        try {
            return (p0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return b;
        }
    }

    private static boolean d(o0 o0Var) {
        return o0Var.c() == a1.PROTO2;
    }

    private static <T> f1<T> e(Class<T> cls, o0 o0Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return d(o0Var) ? t0.S(cls, o0Var, x0.b(), g0.b(), h1.M(), s.b(), n0.b()) : t0.S(cls, o0Var, x0.b(), g0.b(), h1.M(), null, n0.b());
        }
        return d(o0Var) ? t0.S(cls, o0Var, x0.a(), g0.a(), h1.H(), s.a(), n0.a()) : t0.S(cls, o0Var, x0.a(), g0.a(), h1.I(), null, n0.a());
    }

    @Override // com.google.protobuf.g1
    public <T> f1<T> a(Class<T> cls) {
        h1.J(cls);
        o0 o0VarA = this.a.a(cls);
        if (o0VarA.a()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? u0.j(h1.M(), s.b(), o0VarA.b()) : u0.j(h1.H(), s.a(), o0VarA.b());
        }
        return e(cls, o0VarA);
    }

    private i0(p0 p0Var) {
        this.a = (p0) z.b(p0Var, "messageInfoFactory");
    }
}
