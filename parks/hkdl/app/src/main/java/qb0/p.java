package qb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class p {
    private static final dc0.a a;
    private static final com.google.crypto.tink.internal.z<pb0.v, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<pb0.r, com.google.crypto.tink.internal.f0> d;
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
        dc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesGcmKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: qb0.l
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(ob0.t tVar) {
                return p.j((pb0.v) tVar);
            }
        }, pb0.v.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: qb0.m
            @Override // com.google.crypto.tink.internal.y.b
            public final ob0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return p.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: qb0.n
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(ob0.g gVar, ob0.v vVar) {
                return p.i((pb0.r) gVar, vVar);
            }
        }, pb0.r.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: qb0.o
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(com.google.crypto.tink.internal.j0 j0Var, ob0.v vVar) {
                return p.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.r e(com.google.crypto.tink.internal.f0 f0Var, ob0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
        }
        try {
            zb0.r rVarV = zb0.r.V(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (rVarV.T() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return pb0.r.c().e(pb0.v.b().c(rVarV.S().size()).b(12).d(16).e(l(f0Var.e())).a()).d(dc0.b.a(rVarV.S().t(), ob0.v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.v f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: " + g0Var.d().W());
        }
        try {
            zb0.s sVarV = zb0.s.V(g0Var.d().X(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (sVarV.T() == 0) {
                return pb0.v.b().c(sVarV.S()).b(12).d(16).e(l(g0Var.d().V())).a();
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
    public static com.google.crypto.tink.internal.f0 i(pb0.r rVar, ob0.v vVar) throws GeneralSecurityException {
        m(rVar.a());
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesGcmKey", zb0.r.U().s(com.google.crypto.tink.shaded.protobuf.h.f(rVar.e().d(ob0.v.b(vVar)))).build().toByteString(), zb0.e0.c.SYMMETRIC, k(rVar.a().f()), rVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(pb0.v vVar) throws GeneralSecurityException {
        m(vVar);
        return com.google.crypto.tink.internal.g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesGcmKey").u(zb0.s.U().s(vVar.d()).build().toByteString()).s(k(vVar.f())).build());
    }

    private static zb0.o0 k(pb0.v.c cVar) throws GeneralSecurityException {
        if (pb0.v.c.b.equals(cVar)) {
            return zb0.o0.TINK;
        }
        if (pb0.v.c.c.equals(cVar)) {
            return zb0.o0.CRUNCHY;
        }
        if (pb0.v.c.d.equals(cVar)) {
            return zb0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static pb0.v.c l(zb0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return pb0.v.c.b;
        }
        if (i == 2 || i == 3) {
            return pb0.v.c.c;
        }
        if (i == 4) {
            return pb0.v.c.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }

    private static void m(pb0.v vVar) throws GeneralSecurityException {
        if (vVar.e() != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(vVar.e())));
        }
        if (vVar.c() != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(vVar.c())));
        }
    }
}
