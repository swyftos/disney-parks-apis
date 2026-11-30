package qb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private static final dc0.a a;
    private static final com.google.crypto.tink.internal.z<pb0.l, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<pb0.g, com.google.crypto.tink.internal.f0> d;
    private static final com.google.crypto.tink.internal.f<com.google.crypto.tink.internal.f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[zb0.a0.values().length];
            b = iArr;
            try {
                iArr[zb0.a0.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[zb0.a0.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[zb0.a0.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[zb0.a0.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[zb0.a0.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[zb0.o0.values().length];
            a = iArr2;
            try {
                iArr2[zb0.o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[zb0.o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[zb0.o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[zb0.o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        dc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: qb0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(ob0.t tVar) {
                return e.k((pb0.l) tVar);
            }
        }, pb0.l.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: qb0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final ob0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return e.g((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: qb0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(ob0.g gVar, ob0.v vVar) {
                return e.j((pb0.g) gVar, vVar);
            }
        }, pb0.g.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: qb0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(com.google.crypto.tink.internal.j0 j0Var, ob0.v vVar) {
                return e.f((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    private static zb0.d0 e(pb0.l lVar) throws GeneralSecurityException {
        return zb0.d0.W().t(lVar.g()).s(m(lVar.d())).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.g f(com.google.crypto.tink.internal.f0 f0Var, ob0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
        try {
            zb0.d dVarX = zb0.d.X(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (dVarX.V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (dVarX.T().W() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (dVarX.U().W() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            return pb0.g.c().f(pb0.l.b().b(dVarX.T().U().size()).d(dVarX.U().U().size()).e(dVarX.T().V().T()).f(dVarX.U().V().V()).c(l(dVarX.U().V().U())).g(o(f0Var.e())).a()).c(dc0.b.a(dVarX.T().U().t(), ob0.v.b(vVar))).d(dc0.b.a(dVarX.U().U().t(), ob0.v.b(vVar))).e(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.l g(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: " + g0Var.d().W());
        }
        try {
            zb0.e eVarW = zb0.e.W(g0Var.d().X(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (eVarW.U().W() == 0) {
                return pb0.l.b().b(eVarW.T().U()).d(eVarW.U().U()).e(eVarW.T().V().T()).f(eVarW.U().V().V()).c(l(eVarW.U().V().U())).g(o(g0Var.d().V())).a();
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
    public static com.google.crypto.tink.internal.f0 j(pb0.g gVar, ob0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zb0.d.W().s(zb0.i.X().t(zb0.k.U().s(gVar.a().f()).build()).s(com.google.crypto.tink.shaded.protobuf.h.f(gVar.d().d(ob0.v.b(vVar)))).build()).t(zb0.b0.X().t(e(gVar.a())).s(com.google.crypto.tink.shaded.protobuf.h.f(gVar.e().d(ob0.v.b(vVar)))).build()).build().toByteString(), zb0.e0.c.SYMMETRIC, n(gVar.a().h()), gVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 k(pb0.l lVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey").u(zb0.e.V().s(zb0.j.W().t(zb0.k.U().s(lVar.f()).build()).s(lVar.c()).build()).t(zb0.c0.X().t(e(lVar)).s(lVar.e()).build()).build().toByteString()).s(n(lVar.h())).build());
    }

    private static pb0.l.c l(zb0.a0 a0Var) throws GeneralSecurityException {
        int i = a.b[a0Var.ordinal()];
        if (i == 1) {
            return pb0.l.c.b;
        }
        if (i == 2) {
            return pb0.l.c.c;
        }
        if (i == 3) {
            return pb0.l.c.d;
        }
        if (i == 4) {
            return pb0.l.c.e;
        }
        if (i == 5) {
            return pb0.l.c.f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static zb0.a0 m(pb0.l.c cVar) throws GeneralSecurityException {
        if (pb0.l.c.b.equals(cVar)) {
            return zb0.a0.SHA1;
        }
        if (pb0.l.c.c.equals(cVar)) {
            return zb0.a0.SHA224;
        }
        if (pb0.l.c.d.equals(cVar)) {
            return zb0.a0.SHA256;
        }
        if (pb0.l.c.e.equals(cVar)) {
            return zb0.a0.SHA384;
        }
        if (pb0.l.c.f.equals(cVar)) {
            return zb0.a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static zb0.o0 n(pb0.l.d dVar) throws GeneralSecurityException {
        if (pb0.l.d.b.equals(dVar)) {
            return zb0.o0.TINK;
        }
        if (pb0.l.d.c.equals(dVar)) {
            return zb0.o0.CRUNCHY;
        }
        if (pb0.l.d.d.equals(dVar)) {
            return zb0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + dVar);
    }

    private static pb0.l.d o(zb0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return pb0.l.d.b;
        }
        if (i == 2 || i == 3) {
            return pb0.l.d.c;
        }
        if (i == 4) {
            return pb0.l.d.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
