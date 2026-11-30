package xb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class e {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.z<wb0.l, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<wb0.g, com.google.crypto.tink.internal.f0> d;
    private static final com.google.crypto.tink.internal.f<com.google.crypto.tink.internal.f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[gc0.a0.values().length];
            b = iArr;
            try {
                iArr[gc0.a0.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[gc0.a0.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[gc0.a0.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[gc0.a0.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[gc0.a0.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[gc0.o0.values().length];
            a = iArr2;
            try {
                iArr2[gc0.o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[gc0.o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[gc0.o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[gc0.o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        kc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: xb0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(vb0.t tVar) {
                return e.k((wb0.l) tVar);
            }
        }, wb0.l.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: xb0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final vb0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return e.g((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: xb0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(vb0.g gVar, vb0.v vVar) {
                return e.j((wb0.g) gVar, vVar);
            }
        }, wb0.g.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: xb0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(com.google.crypto.tink.internal.j0 j0Var, vb0.v vVar) {
                return e.f((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    private static gc0.d0 e(wb0.l lVar) throws GeneralSecurityException {
        return (gc0.d0) gc0.d0.V().s(lVar.g()).r(m(lVar.d())).e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static wb0.g f(com.google.crypto.tink.internal.f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
        try {
            gc0.d dVarW = gc0.d.W(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (dVarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (dVarW.S().V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (dVarW.T().V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            return wb0.g.c().f(wb0.l.b().b(dVarW.S().T().size()).d(dVarW.T().T().size()).e(dVarW.S().U().S()).f(dVarW.T().U().U()).c(l(dVarW.T().U().T())).g(o(f0Var.e())).a()).c(kc0.b.a(dVarW.S().T().t(), vb0.v.b(vVar))).d(kc0.b.a(dVarW.T().T().t(), vb0.v.b(vVar))).e(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static wb0.l g(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            gc0.e eVarV = gc0.e.V(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (eVarV.T().V() == 0) {
                return wb0.l.b().b(eVarV.S().T()).d(eVarV.T().T()).e(eVarV.S().U().S()).f(eVarV.T().U().U()).c(l(eVarV.T().U().T())).g(o(g0Var.d().U())).a();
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
    public static com.google.crypto.tink.internal.f0 j(wb0.g gVar, vb0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((gc0.d) gc0.d.V().r((gc0.i) gc0.i.W().s((gc0.k) gc0.k.T().r(gVar.a().f()).e()).r(com.google.crypto.tink.shaded.protobuf.h.g(gVar.d().d(vb0.v.b(vVar)))).e()).s((gc0.b0) gc0.b0.W().s(e(gVar.a())).r(com.google.crypto.tink.shaded.protobuf.h.g(gVar.e().d(vb0.v.b(vVar)))).e()).e()).toByteString(), gc0.e0.c.SYMMETRIC, n(gVar.a().h()), gVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 k(wb0.l lVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey").t(((gc0.e) gc0.e.U().r((gc0.j) gc0.j.V().s((gc0.k) gc0.k.T().r(lVar.f()).e()).r(lVar.c()).e()).s((gc0.c0) gc0.c0.W().s(e(lVar)).r(lVar.e()).e()).e()).toByteString()).r(n(lVar.h())).e());
    }

    private static wb0.l.c l(gc0.a0 a0Var) throws GeneralSecurityException {
        int i = a.b[a0Var.ordinal()];
        if (i == 1) {
            return wb0.l.c.b;
        }
        if (i == 2) {
            return wb0.l.c.c;
        }
        if (i == 3) {
            return wb0.l.c.d;
        }
        if (i == 4) {
            return wb0.l.c.e;
        }
        if (i == 5) {
            return wb0.l.c.f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static gc0.a0 m(wb0.l.c cVar) throws GeneralSecurityException {
        if (wb0.l.c.b.equals(cVar)) {
            return gc0.a0.SHA1;
        }
        if (wb0.l.c.c.equals(cVar)) {
            return gc0.a0.SHA224;
        }
        if (wb0.l.c.d.equals(cVar)) {
            return gc0.a0.SHA256;
        }
        if (wb0.l.c.e.equals(cVar)) {
            return gc0.a0.SHA384;
        }
        if (wb0.l.c.f.equals(cVar)) {
            return gc0.a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static gc0.o0 n(wb0.l.d dVar) throws GeneralSecurityException {
        if (wb0.l.d.b.equals(dVar)) {
            return gc0.o0.TINK;
        }
        if (wb0.l.d.c.equals(dVar)) {
            return gc0.o0.CRUNCHY;
        }
        if (wb0.l.d.d.equals(dVar)) {
            return gc0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + dVar);
    }

    private static wb0.l.d o(gc0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return wb0.l.d.b;
        }
        if (i == 2 || i == 3) {
            return wb0.l.d.c;
        }
        if (i == 4) {
            return wb0.l.d.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
