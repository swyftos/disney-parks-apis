package qb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class j {
    private static final dc0.a a;
    private static final com.google.crypto.tink.internal.z<pb0.q, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<pb0.m, com.google.crypto.tink.internal.f0> d;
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
                a[zb0.o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[zb0.o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[zb0.o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        dc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesEaxKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: qb0.f
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(ob0.t tVar) {
                return j.k((pb0.q) tVar);
            }
        }, pb0.q.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: qb0.g
            @Override // com.google.crypto.tink.internal.y.b
            public final ob0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return j.g((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: qb0.h
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(ob0.g gVar, ob0.v vVar) {
                return j.j((pb0.m) gVar, vVar);
            }
        }, pb0.m.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: qb0.i
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(com.google.crypto.tink.internal.j0 j0Var, ob0.v vVar) {
                return j.f((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    private static zb0.n e(pb0.q qVar) throws GeneralSecurityException {
        if (qVar.e() == 16) {
            return zb0.n.U().s(qVar.c()).build();
        }
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(qVar.e())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.m f(com.google.crypto.tink.internal.f0 f0Var, ob0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
        }
        try {
            zb0.l lVarX = zb0.l.X(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (lVarX.V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return pb0.m.c().e(pb0.q.b().c(lVarX.T().size()).b(lVarX.U().T()).d(16).e(m(f0Var.e())).a()).d(dc0.b.a(lVarX.T().t(), ob0.v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.q g(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            try {
                zb0.m mVarW = zb0.m.W(g0Var.d().X(), com.google.crypto.tink.shaded.protobuf.p.b());
                return pb0.q.b().c(mVarW.T()).b(mVarW.U().T()).d(16).e(m(g0Var.d().V())).a();
            } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
                throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: " + g0Var.d().W());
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
    public static com.google.crypto.tink.internal.f0 j(pb0.m mVar, ob0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesEaxKey", zb0.l.W().t(e(mVar.a())).s(com.google.crypto.tink.shaded.protobuf.h.f(mVar.e().d(ob0.v.b(vVar)))).build().toByteString(), zb0.e0.c.SYMMETRIC, l(mVar.a().f()), mVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 k(pb0.q qVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesEaxKey").u(zb0.m.V().t(e(qVar)).s(qVar.d()).build().toByteString()).s(l(qVar.f())).build());
    }

    private static zb0.o0 l(pb0.q.c cVar) throws GeneralSecurityException {
        if (pb0.q.c.b.equals(cVar)) {
            return zb0.o0.TINK;
        }
        if (pb0.q.c.c.equals(cVar)) {
            return zb0.o0.CRUNCHY;
        }
        if (pb0.q.c.d.equals(cVar)) {
            return zb0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static pb0.q.c m(zb0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return pb0.q.c.b;
        }
        if (i == 2 || i == 3) {
            return pb0.q.c.c;
        }
        if (i == 4) {
            return pb0.q.c.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
