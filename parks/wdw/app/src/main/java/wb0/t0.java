package wb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
final class t0 {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.z<o0, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<n0, com.google.crypto.tink.internal.f0> d;
    private static final com.google.crypto.tink.internal.f<com.google.crypto.tink.internal.f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gc0.o0.values().length];
            a = iArr;
            try {
                iArr[gc0.o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gc0.o0.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        kc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: wb0.p0
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(vb0.t tVar) {
                return t0.j((o0) tVar);
            }
        }, o0.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: wb0.q0
            @Override // com.google.crypto.tink.internal.y.b
            public final vb0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return t0.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: wb0.r0
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(vb0.g gVar, vb0.v vVar) {
                return t0.i((n0) gVar, vVar);
            }
        }, n0.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: wb0.s0
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(com.google.crypto.tink.internal.j0 j0Var, vb0.v vVar) {
                return t0.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static n0 e(com.google.crypto.tink.internal.f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
        }
        try {
            gc0.k0 k0VarU = gc0.k0.U(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (k0VarU.S() == 0) {
                return n0.c(o0.b(k0VarU.R().S(), l(f0Var.e())), f0Var.c());
            }
            throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got " + k0VarU);
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o0 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            try {
                return o0.b(gc0.l0.U(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b()).S(), l(g0Var.d().U()));
            } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
                throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: " + g0Var.d().V());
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
    public static com.google.crypto.tink.internal.f0 i(n0 n0Var, vb0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((gc0.k0) gc0.k0.T().r((gc0.l0) gc0.l0.T().r(n0Var.a().c()).e()).e()).toByteString(), gc0.e0.c.REMOTE, k(n0Var.a().d()), n0Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(o0 o0Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.KmsAeadKey").t(((gc0.l0) gc0.l0.T().r(o0Var.c()).e()).toByteString()).r(k(o0Var.d())).e());
    }

    private static gc0.o0 k(o0.a aVar) throws GeneralSecurityException {
        if (o0.a.b.equals(aVar)) {
            return gc0.o0.TINK;
        }
        if (o0.a.c.equals(aVar)) {
            return gc0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    private static o0.a l(gc0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return o0.a.b;
        }
        if (i == 2) {
            return o0.a.c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
