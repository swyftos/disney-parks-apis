package pa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class j {
    private static final cb0.a a;
    private static final com.google.crypto.tink.internal.z<oa0.q, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<oa0.m, com.google.crypto.tink.internal.f0> d;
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
        cb0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesEaxKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: pa0.f
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(na0.t tVar) {
                return j.k((oa0.q) tVar);
            }
        }, oa0.q.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: pa0.g
            @Override // com.google.crypto.tink.internal.y.b
            public final na0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return j.g((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: pa0.h
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(na0.g gVar, na0.v vVar) {
                return j.j((oa0.m) gVar, vVar);
            }
        }, oa0.m.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: pa0.i
            @Override // com.google.crypto.tink.internal.f.b
            public final na0.g a(com.google.crypto.tink.internal.j0 j0Var, na0.v vVar) {
                return j.f((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    private static ya0.n e(oa0.q qVar) throws GeneralSecurityException {
        if (qVar.e() == 16) {
            return ya0.n.T().r(qVar.c()).e();
        }
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(qVar.e())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.m f(com.google.crypto.tink.internal.f0 f0Var, na0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
        }
        try {
            ya0.l lVarW = ya0.l.W(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (lVarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return oa0.m.c().e(oa0.q.b().c(lVarW.S().size()).b(lVarW.T().S()).d(16).e(m(f0Var.e())).a()).d(cb0.b.a(lVarW.S().s(), na0.v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.q g(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            try {
                ya0.m mVarV = ya0.m.V(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
                return oa0.q.b().c(mVarV.S()).b(mVarV.T().S()).d(16).e(m(g0Var.d().U())).a();
            } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
                throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: " + g0Var.d().V());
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
    public static com.google.crypto.tink.internal.f0 j(oa0.m mVar, na0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesEaxKey", ya0.l.V().s(e(mVar.a())).r(com.google.crypto.tink.shaded.protobuf.h.g(mVar.e().d(na0.v.b(vVar)))).e().toByteString(), ya0.e0.c.SYMMETRIC, l(mVar.a().f()), mVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 k(oa0.q qVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.AesEaxKey").t(ya0.m.U().s(e(qVar)).r(qVar.d()).e().toByteString()).r(l(qVar.f())).e());
    }

    private static ya0.o0 l(oa0.q.c cVar) throws GeneralSecurityException {
        if (oa0.q.c.b.equals(cVar)) {
            return ya0.o0.TINK;
        }
        if (oa0.q.c.c.equals(cVar)) {
            return ya0.o0.CRUNCHY;
        }
        if (oa0.q.c.d.equals(cVar)) {
            return ya0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static oa0.q.c m(ya0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return oa0.q.c.b;
        }
        if (i == 2 || i == 3) {
            return oa0.q.c.c;
        }
        if (i == 4) {
            return oa0.q.c.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
