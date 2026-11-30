package pa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class b0 {
    private static final cb0.a a;
    private static final com.google.crypto.tink.internal.z<oa0.f0, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<oa0.b0, com.google.crypto.tink.internal.f0> d;
    private static final com.google.crypto.tink.internal.f<com.google.crypto.tink.internal.f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ya0.o0.values().length];
            a = iArr;
            try {
                iArr[ya0.o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ya0.o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ya0.o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ya0.o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        cb0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: pa0.x
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(na0.t tVar) {
                return b0.j((oa0.f0) tVar);
            }
        }, oa0.f0.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: pa0.y
            @Override // com.google.crypto.tink.internal.y.b
            public final na0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return b0.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: pa0.z
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(na0.g gVar, na0.v vVar) {
                return b0.i((oa0.b0) gVar, vVar);
            }
        }, oa0.b0.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: pa0.a0
            @Override // com.google.crypto.tink.internal.f.b
            public final na0.g a(com.google.crypto.tink.internal.j0 j0Var, na0.v vVar) {
                return b0.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.b0 e(com.google.crypto.tink.internal.f0 f0Var, na0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            ya0.x xVarU = ya0.x.U(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (xVarU.S() == 0) {
                return oa0.b0.c(l(f0Var.e()), cb0.b.a(xVarU.R().s(), na0.v.b(vVar)), f0Var.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.f0 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            try {
                ya0.y.R(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
                return oa0.f0.b(l(g0Var.d().U()));
            } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
                throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: " + g0Var.d().V());
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.w.c());
    }

    public static void h(com.google.crypto.tink.internal.w wVar) throws GeneralSecurityException {
        wVar.m(b);
        wVar.l(c);
        wVar.k(d);
        wVar.j(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.f0 i(oa0.b0 b0Var, na0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ya0.x.T().r(com.google.crypto.tink.shaded.protobuf.h.g(b0Var.e().d(na0.v.b(vVar)))).e().toByteString(), ya0.e0.c.SYMMETRIC, k(b0Var.a().c()), b0Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(oa0.f0 f0Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key").t(ya0.y.Q().toByteString()).r(k(f0Var.c())).e());
    }

    private static ya0.o0 k(oa0.f0.a aVar) throws GeneralSecurityException {
        if (oa0.f0.a.b.equals(aVar)) {
            return ya0.o0.TINK;
        }
        if (oa0.f0.a.c.equals(aVar)) {
            return ya0.o0.CRUNCHY;
        }
        if (oa0.f0.a.d.equals(aVar)) {
            return ya0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    private static oa0.f0.a l(ya0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return oa0.f0.a.b;
        }
        if (i == 2 || i == 3) {
            return oa0.f0.a.c;
        }
        if (i == 4) {
            return oa0.f0.a.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
