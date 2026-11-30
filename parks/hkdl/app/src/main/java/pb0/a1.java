package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a1 {
    private static final dc0.a a;
    private static final com.google.crypto.tink.internal.z<v0, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<u0, com.google.crypto.tink.internal.f0> d;
    private static final com.google.crypto.tink.internal.f<com.google.crypto.tink.internal.f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zb0.o0.values().length];
            a = iArr;
            try {
                iArr[zb0.o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[zb0.o0.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        dc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: pb0.w0
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(ob0.t tVar) {
                return a1.k((v0) tVar);
            }
        }, v0.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: pb0.x0
            @Override // com.google.crypto.tink.internal.y.b
            public final ob0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return a1.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: pb0.y0
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(ob0.g gVar, ob0.v vVar) {
                return a1.j((u0) gVar, vVar);
            }
        }, u0.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: pb0.z0
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(com.google.crypto.tink.internal.j0 j0Var, ob0.v vVar) {
                return a1.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u0 e(com.google.crypto.tink.internal.f0 f0Var, ob0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
        }
        try {
            zb0.m0 m0VarV = zb0.m0.V(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (m0VarV.T() == 0) {
                return u0.c(g(m0VarV.S(), f0Var.e()), f0Var.c());
            }
            throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + m0VarV);
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v0 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            try {
                return g(zb0.n0.X(g0Var.d().X(), com.google.crypto.tink.shaded.protobuf.p.b()), g0Var.d().V());
            } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
                throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: " + g0Var.d().W());
    }

    private static v0 g(zb0.n0 n0Var, zb0.o0 o0Var) throws GeneralSecurityException {
        v0.c cVar;
        ob0.t tVarA = ob0.x.a(zb0.g0.Y().t(n0Var.U().W()).u(n0Var.U().X()).s(zb0.o0.RAW).build().h());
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
        return v0.b().f(n(o0Var)).e(n0Var.V()).c((d) tVarA).d(cVar).a();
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
    public static com.google.crypto.tink.internal.f0 j(u0 u0Var, ob0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zb0.m0.U().s(l(u0Var.a())).build().toByteString(), zb0.e0.c.REMOTE, m(u0Var.a().e()), u0Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 k(v0 v0Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey").u(l(v0Var).toByteString()).s(m(v0Var.e())).build());
    }

    private static zb0.n0 l(v0 v0Var) throws GeneralSecurityException {
        try {
            return zb0.n0.W().t(v0Var.d()).s(zb0.g0.a0(ob0.x.b(v0Var.c()), com.google.crypto.tink.shaded.protobuf.p.b())).build();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
        }
    }

    private static zb0.o0 m(v0.d dVar) throws GeneralSecurityException {
        if (v0.d.b.equals(dVar)) {
            return zb0.o0.TINK;
        }
        if (v0.d.c.equals(dVar)) {
            return zb0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + dVar);
    }

    private static v0.d n(zb0.o0 o0Var) throws GeneralSecurityException {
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
