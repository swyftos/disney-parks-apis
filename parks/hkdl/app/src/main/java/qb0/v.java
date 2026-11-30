package qb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class v {
    private static final dc0.a a;
    private static final com.google.crypto.tink.internal.z<pb0.a0, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<pb0.w, com.google.crypto.tink.internal.f0> d;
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
        dc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: qb0.r
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(ob0.t tVar) {
                return v.j((pb0.a0) tVar);
            }
        }, pb0.a0.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: qb0.s
            @Override // com.google.crypto.tink.internal.y.b
            public final ob0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return v.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: qb0.t
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(ob0.g gVar, ob0.v vVar) {
                return v.i((pb0.w) gVar, vVar);
            }
        }, pb0.w.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: qb0.u
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(com.google.crypto.tink.internal.j0 j0Var, ob0.v vVar) {
                return v.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.w e(com.google.crypto.tink.internal.f0 f0Var, ob0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
        }
        try {
            zb0.t tVarV = zb0.t.V(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (tVarV.T() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return pb0.w.c().e(pb0.a0.b().b(tVarV.S().size()).c(l(f0Var.e())).a()).d(dc0.b.a(tVarV.S().t(), ob0.v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static pb0.a0 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: " + g0Var.d().W());
        }
        try {
            zb0.u uVarV = zb0.u.V(g0Var.d().X(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (uVarV.T() == 0) {
                return pb0.a0.b().b(uVarV.S()).c(l(g0Var.d().V())).a();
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
    public static com.google.crypto.tink.internal.f0 i(pb0.w wVar, ob0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zb0.t.U().s(com.google.crypto.tink.shaded.protobuf.h.f(wVar.e().d(ob0.v.b(vVar)))).build().toByteString(), zb0.e0.c.SYMMETRIC, k(wVar.a().d()), wVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(pb0.a0 a0Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesGcmSivKey").u(zb0.u.U().s(a0Var.c()).build().toByteString()).s(k(a0Var.d())).build());
    }

    private static zb0.o0 k(pb0.a0.c cVar) throws GeneralSecurityException {
        if (pb0.a0.c.b.equals(cVar)) {
            return zb0.o0.TINK;
        }
        if (pb0.a0.c.c.equals(cVar)) {
            return zb0.o0.CRUNCHY;
        }
        if (pb0.a0.c.d.equals(cVar)) {
            return zb0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static pb0.a0.c l(zb0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return pb0.a0.c.b;
        }
        if (i == 2 || i == 3) {
            return pb0.a0.c.c;
        }
        if (i == 4) {
            return pb0.a0.c.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
