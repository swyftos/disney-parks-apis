package xb0;

import java.security.GeneralSecurityException;
import wb0.q1;
import wb0.u1;

/* JADX INFO: loaded from: classes34.dex */
public final class x0 {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.z<u1, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<q1, com.google.crypto.tink.internal.f0> d;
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
        kc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: xb0.t0
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(vb0.t tVar) {
                return x0.j((u1) tVar);
            }
        }, u1.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: xb0.u0
            @Override // com.google.crypto.tink.internal.y.b
            public final vb0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return x0.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: xb0.v0
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(vb0.g gVar, vb0.v vVar) {
                return x0.i((q1) gVar, vVar);
            }
        }, q1.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: xb0.w0
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(com.google.crypto.tink.internal.j0 j0Var, vb0.v vVar) {
                return x0.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static q1 e(com.google.crypto.tink.internal.f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            gc0.t0 t0VarU = gc0.t0.U(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (t0VarU.S() == 0) {
                return q1.c(l(f0Var.e()), kc0.b.a(t0VarU.R().t(), vb0.v.b(vVar)), f0Var.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u1 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            if (gc0.u0.S(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b()).R() == 0) {
                return u1.b(l(g0Var.d().U()));
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e2);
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
    public static com.google.crypto.tink.internal.f0 i(q1 q1Var, vb0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((gc0.t0) gc0.t0.T().r(com.google.crypto.tink.shaded.protobuf.h.g(q1Var.e().d(vb0.v.b(vVar)))).e()).toByteString(), gc0.e0.c.SYMMETRIC, k(q1Var.a().c()), q1Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(u1 u1Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key").t(gc0.u0.Q().toByteString()).r(k(u1Var.c())).e());
    }

    private static gc0.o0 k(u1.a aVar) throws GeneralSecurityException {
        if (u1.a.b.equals(aVar)) {
            return gc0.o0.TINK;
        }
        if (u1.a.c.equals(aVar)) {
            return gc0.o0.CRUNCHY;
        }
        if (u1.a.d.equals(aVar)) {
            return gc0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    private static u1.a l(gc0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return u1.a.b;
        }
        if (i == 2 || i == 3) {
            return u1.a.c;
        }
        if (i == 4) {
            return u1.a.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
