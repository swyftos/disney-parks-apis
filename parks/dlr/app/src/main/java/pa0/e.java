package pa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class e {
    private static final cb0.a a;
    private static final com.google.crypto.tink.internal.z<oa0.l, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<oa0.g, com.google.crypto.tink.internal.f0> d;
    private static final com.google.crypto.tink.internal.f<com.google.crypto.tink.internal.f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ya0.a0.values().length];
            b = iArr;
            try {
                iArr[ya0.a0.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[ya0.a0.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[ya0.a0.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[ya0.a0.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[ya0.a0.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[ya0.o0.values().length];
            a = iArr2;
            try {
                iArr2[ya0.o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ya0.o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ya0.o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ya0.o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        cb0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: pa0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(na0.t tVar) {
                return e.k((oa0.l) tVar);
            }
        }, oa0.l.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: pa0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final na0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return e.g((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: pa0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(na0.g gVar, na0.v vVar) {
                return e.j((oa0.g) gVar, vVar);
            }
        }, oa0.g.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: pa0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final na0.g a(com.google.crypto.tink.internal.j0 j0Var, na0.v vVar) {
                return e.f((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    private static ya0.d0 e(oa0.l lVar) throws GeneralSecurityException {
        return ya0.d0.V().s(lVar.g()).r(m(lVar.d())).e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.g f(com.google.crypto.tink.internal.f0 f0Var, na0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
        try {
            ya0.d dVarW = ya0.d.W(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (dVarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (dVarW.S().V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (dVarW.T().V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            return oa0.g.c().f(oa0.l.b().b(dVarW.S().T().size()).d(dVarW.T().T().size()).e(dVarW.S().U().S()).f(dVarW.T().U().U()).c(l(dVarW.T().U().T())).g(o(f0Var.e())).a()).c(cb0.b.a(dVarW.S().T().s(), na0.v.b(vVar))).d(cb0.b.a(dVarW.T().T().s(), na0.v.b(vVar))).e(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.l g(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            ya0.e eVarV = ya0.e.V(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (eVarV.T().V() == 0) {
                return oa0.l.b().b(eVarV.S().T()).d(eVarV.T().T()).e(eVarV.S().U().S()).f(eVarV.T().U().U()).c(l(eVarV.T().U().T())).g(o(g0Var.d().U())).a();
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e2);
        }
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
    public static com.google.crypto.tink.internal.f0 j(oa0.g gVar, na0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ya0.d.V().r(ya0.i.W().s(ya0.k.T().r(gVar.a().f()).e()).r(com.google.crypto.tink.shaded.protobuf.h.g(gVar.d().d(na0.v.b(vVar)))).e()).s(ya0.b0.W().s(e(gVar.a())).r(com.google.crypto.tink.shaded.protobuf.h.g(gVar.e().d(na0.v.b(vVar)))).e()).e().toByteString(), ya0.e0.c.SYMMETRIC, n(gVar.a().h()), gVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 k(oa0.l lVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey").t(ya0.e.U().r(ya0.j.V().s(ya0.k.T().r(lVar.f()).e()).r(lVar.c()).e()).s(ya0.c0.W().s(e(lVar)).r(lVar.e()).e()).e().toByteString()).r(n(lVar.h())).e());
    }

    private static oa0.l.c l(ya0.a0 a0Var) throws GeneralSecurityException {
        int i = a.b[a0Var.ordinal()];
        if (i == 1) {
            return oa0.l.c.b;
        }
        if (i == 2) {
            return oa0.l.c.c;
        }
        if (i == 3) {
            return oa0.l.c.d;
        }
        if (i == 4) {
            return oa0.l.c.e;
        }
        if (i == 5) {
            return oa0.l.c.f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static ya0.a0 m(oa0.l.c cVar) throws GeneralSecurityException {
        if (oa0.l.c.b.equals(cVar)) {
            return ya0.a0.SHA1;
        }
        if (oa0.l.c.c.equals(cVar)) {
            return ya0.a0.SHA224;
        }
        if (oa0.l.c.d.equals(cVar)) {
            return ya0.a0.SHA256;
        }
        if (oa0.l.c.e.equals(cVar)) {
            return ya0.a0.SHA384;
        }
        if (oa0.l.c.f.equals(cVar)) {
            return ya0.a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static ya0.o0 n(oa0.l.d dVar) throws GeneralSecurityException {
        if (oa0.l.d.b.equals(dVar)) {
            return ya0.o0.TINK;
        }
        if (oa0.l.d.c.equals(dVar)) {
            return ya0.o0.CRUNCHY;
        }
        if (oa0.l.d.d.equals(dVar)) {
            return ya0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + dVar);
    }

    private static oa0.l.d o(ya0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return oa0.l.d.b;
        }
        if (i == 2 || i == 3) {
            return oa0.l.d.c;
        }
        if (i == 4) {
            return oa0.l.d.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
