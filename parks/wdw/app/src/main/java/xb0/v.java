package xb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class v {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.z<wb0.a0, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<wb0.w, com.google.crypto.tink.internal.f0> d;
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
                a[gc0.o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gc0.o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[gc0.o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        kc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: xb0.r
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(vb0.t tVar) {
                return v.j((wb0.a0) tVar);
            }
        }, wb0.a0.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: xb0.s
            @Override // com.google.crypto.tink.internal.y.b
            public final vb0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return v.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: xb0.t
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(vb0.g gVar, vb0.v vVar) {
                return v.i((wb0.w) gVar, vVar);
            }
        }, wb0.w.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: xb0.u
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(com.google.crypto.tink.internal.j0 j0Var, vb0.v vVar) {
                return v.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static wb0.w e(com.google.crypto.tink.internal.f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
        }
        try {
            gc0.t tVarU = gc0.t.U(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (tVarU.S() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return wb0.w.c().e(wb0.a0.b().b(tVarU.R().size()).c(l(f0Var.e())).a()).d(kc0.b.a(tVarU.R().t(), vb0.v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static wb0.a0 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            gc0.u uVarU = gc0.u.U(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (uVarU.S() == 0) {
                return wb0.a0.b().b(uVarU.R()).c(l(g0Var.d().U())).a();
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
    public static com.google.crypto.tink.internal.f0 i(wb0.w wVar, vb0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((gc0.t) gc0.t.T().r(com.google.crypto.tink.shaded.protobuf.h.g(wVar.e().d(vb0.v.b(vVar)))).e()).toByteString(), gc0.e0.c.SYMMETRIC, k(wVar.a().d()), wVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(wb0.a0 a0Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.AesGcmSivKey").t(((gc0.u) gc0.u.T().r(a0Var.c()).e()).toByteString()).r(k(a0Var.d())).e());
    }

    private static gc0.o0 k(wb0.a0.c cVar) throws GeneralSecurityException {
        if (wb0.a0.c.b.equals(cVar)) {
            return gc0.o0.TINK;
        }
        if (wb0.a0.c.c.equals(cVar)) {
            return gc0.o0.CRUNCHY;
        }
        if (wb0.a0.c.d.equals(cVar)) {
            return gc0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static wb0.a0.c l(gc0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return wb0.a0.c.b;
        }
        if (i == 2 || i == 3) {
            return wb0.a0.c.c;
        }
        if (i == 4) {
            return wb0.a0.c.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
