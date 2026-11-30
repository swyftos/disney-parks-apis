package xb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class p {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.z<wb0.v, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<wb0.r, com.google.crypto.tink.internal.f0> d;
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
        kc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesGcmKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: xb0.l
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(vb0.t tVar) {
                return p.j((wb0.v) tVar);
            }
        }, wb0.v.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: xb0.m
            @Override // com.google.crypto.tink.internal.y.b
            public final vb0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return p.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: xb0.n
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(vb0.g gVar, vb0.v vVar) {
                return p.i((wb0.r) gVar, vVar);
            }
        }, wb0.r.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: xb0.o
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(com.google.crypto.tink.internal.j0 j0Var, vb0.v vVar) {
                return p.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static wb0.r e(com.google.crypto.tink.internal.f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
        }
        try {
            gc0.r rVarU = gc0.r.U(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (rVarU.S() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return wb0.r.c().e(wb0.v.b().c(rVarU.R().size()).b(12).d(16).e(l(f0Var.e())).a()).d(kc0.b.a(rVarU.R().t(), vb0.v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static wb0.v f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            gc0.s sVarU = gc0.s.U(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (sVarU.S() == 0) {
                return wb0.v.b().c(sVarU.R()).b(12).d(16).e(l(g0Var.d().U())).a();
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e2);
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
    public static com.google.crypto.tink.internal.f0 i(wb0.r rVar, vb0.v vVar) throws GeneralSecurityException {
        m(rVar.a());
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesGcmKey", ((gc0.r) gc0.r.T().r(com.google.crypto.tink.shaded.protobuf.h.g(rVar.e().d(vb0.v.b(vVar)))).e()).toByteString(), gc0.e0.c.SYMMETRIC, k(rVar.a().f()), rVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(wb0.v vVar) throws GeneralSecurityException {
        m(vVar);
        return com.google.crypto.tink.internal.g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.AesGcmKey").t(((gc0.s) gc0.s.T().r(vVar.d()).e()).toByteString()).r(k(vVar.f())).e());
    }

    private static gc0.o0 k(wb0.v.c cVar) throws GeneralSecurityException {
        if (wb0.v.c.b.equals(cVar)) {
            return gc0.o0.TINK;
        }
        if (wb0.v.c.c.equals(cVar)) {
            return gc0.o0.CRUNCHY;
        }
        if (wb0.v.c.d.equals(cVar)) {
            return gc0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static wb0.v.c l(gc0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return wb0.v.c.b;
        }
        if (i == 2 || i == 3) {
            return wb0.v.c.c;
        }
        if (i == 4) {
            return wb0.v.c.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }

    private static void m(wb0.v vVar) throws GeneralSecurityException {
        if (vVar.e() != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(vVar.e())));
        }
        if (vVar.c() != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(vVar.c())));
        }
    }
}
