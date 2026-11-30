package pa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class v {
    private static final cb0.a a;
    private static final com.google.crypto.tink.internal.z<oa0.a0, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<oa0.w, com.google.crypto.tink.internal.f0> d;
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
        cb0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: pa0.r
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(na0.t tVar) {
                return v.j((oa0.a0) tVar);
            }
        }, oa0.a0.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: pa0.s
            @Override // com.google.crypto.tink.internal.y.b
            public final na0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return v.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: pa0.t
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(na0.g gVar, na0.v vVar) {
                return v.i((oa0.w) gVar, vVar);
            }
        }, oa0.w.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: pa0.u
            @Override // com.google.crypto.tink.internal.f.b
            public final na0.g a(com.google.crypto.tink.internal.j0 j0Var, na0.v vVar) {
                return v.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.w e(com.google.crypto.tink.internal.f0 f0Var, na0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
        }
        try {
            ya0.t tVarU = ya0.t.U(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (tVarU.S() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return oa0.w.c().e(oa0.a0.b().b(tVarU.R().size()).c(l(f0Var.e())).a()).d(cb0.b.a(tVarU.R().s(), na0.v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static oa0.a0 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            ya0.u uVarU = ya0.u.U(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (uVarU.S() == 0) {
                return oa0.a0.b().b(uVarU.R()).c(l(g0Var.d().U())).a();
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e2);
        }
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
    public static com.google.crypto.tink.internal.f0 i(oa0.w wVar, na0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ya0.t.T().r(com.google.crypto.tink.shaded.protobuf.h.g(wVar.e().d(na0.v.b(vVar)))).e().toByteString(), ya0.e0.c.SYMMETRIC, k(wVar.a().d()), wVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(oa0.a0 a0Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.AesGcmSivKey").t(ya0.u.T().r(a0Var.c()).e().toByteString()).r(k(a0Var.d())).e());
    }

    private static ya0.o0 k(oa0.a0.c cVar) throws GeneralSecurityException {
        if (oa0.a0.c.b.equals(cVar)) {
            return ya0.o0.TINK;
        }
        if (oa0.a0.c.c.equals(cVar)) {
            return ya0.o0.CRUNCHY;
        }
        if (oa0.a0.c.d.equals(cVar)) {
            return ya0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static oa0.a0.c l(ya0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return oa0.a0.c.b;
        }
        if (i == 2 || i == 3) {
            return oa0.a0.c.c;
        }
        if (i == 4) {
            return oa0.a0.c.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
