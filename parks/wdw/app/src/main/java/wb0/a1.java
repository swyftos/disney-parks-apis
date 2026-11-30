package wb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class a1 {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.z<v0, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<u0, com.google.crypto.tink.internal.f0> d;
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
        kc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: wb0.w0
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(vb0.t tVar) {
                return a1.k((v0) tVar);
            }
        }, v0.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: wb0.x0
            @Override // com.google.crypto.tink.internal.y.b
            public final vb0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return a1.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: wb0.y0
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(vb0.g gVar, vb0.v vVar) {
                return a1.j((u0) gVar, vVar);
            }
        }, u0.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: wb0.z0
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(com.google.crypto.tink.internal.j0 j0Var, vb0.v vVar) {
                return a1.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static u0 e(com.google.crypto.tink.internal.f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
        }
        try {
            gc0.m0 m0VarU = gc0.m0.U(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (m0VarU.S() == 0) {
                return u0.c(g(m0VarU.R(), f0Var.e()), f0Var.c());
            }
            throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + m0VarU);
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static v0 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            try {
                return g(gc0.n0.W(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b()), g0Var.d().U());
            } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
                throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: " + g0Var.d().V());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    private static v0 g(gc0.n0 n0Var, gc0.o0 o0Var) throws GeneralSecurityException, com.google.crypto.tink.shaded.protobuf.b0 {
        v0.c cVar;
        vb0.t tVarA = vb0.x.a(((gc0.g0) gc0.g0.X().s(n0Var.T().V()).t(n0Var.T().W()).r(gc0.o0.RAW).e()).g());
        if (tVarA instanceof v) {
            cVar = v0.c.b;
        } else if (tVarA instanceof f0) {
            cVar = v0.c.d;
        } else if (tVarA instanceof u1) {
            cVar = v0.c.c;
        } else if (tVarA instanceof l) {
            cVar = v0.c.e;
        } else if (tVarA instanceof q) {
            cVar = v0.c.f;
        } else {
            if (!(tVarA instanceof a0)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing " + tVarA);
            }
            cVar = v0.c.g;
        }
        return v0.b().f(n(o0Var)).e(n0Var.U()).c((d) tVarA).d(cVar).a();
    }

    public static void h() throws GeneralSecurityException {
        i(com.google.crypto.tink.internal.w.c());
    }

    public static void i(com.google.crypto.tink.internal.w wVar) throws GeneralSecurityException {
        wVar.m(b);
        wVar.l(c);
        wVar.k(d);
        wVar.j(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.f0 j(u0 u0Var, vb0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((gc0.m0) gc0.m0.T().r(l(u0Var.a())).e()).toByteString(), gc0.e0.c.REMOTE, m(u0Var.a().e()), u0Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 k(v0 v0Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey").t(l(v0Var).toByteString()).r(m(v0Var.e())).e());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    private static gc0.n0 l(v0 v0Var) throws GeneralSecurityException {
        try {
            return (gc0.n0) gc0.n0.V().s(v0Var.d()).r(gc0.g0.Z(vb0.x.b(v0Var.c()), com.google.crypto.tink.shaded.protobuf.p.b())).e();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
        }
    }

    private static gc0.o0 m(v0.d dVar) throws GeneralSecurityException {
        if (v0.d.b.equals(dVar)) {
            return gc0.o0.TINK;
        }
        if (v0.d.c.equals(dVar)) {
            return gc0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + dVar);
    }

    private static v0.d n(gc0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return v0.d.b;
        }
        if (i == 2) {
            return v0.d.c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
