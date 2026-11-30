package xb0;

import java.security.GeneralSecurityException;
import java.util.Objects;
import wb0.l1;
import wb0.p1;

/* JADX INFO: loaded from: classes34.dex */
public final class r0 {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.z<p1, com.google.crypto.tink.internal.g0> b;
    private static final com.google.crypto.tink.internal.y<com.google.crypto.tink.internal.g0> c;
    private static final com.google.crypto.tink.internal.g<l1, com.google.crypto.tink.internal.f0> d;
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
                a[gc0.o0.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        kc0.a aVarH = com.google.crypto.tink.internal.m0.h("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.z.a(new com.google.crypto.tink.internal.z.b() { // from class: xb0.n0
            @Override // com.google.crypto.tink.internal.z.b
            public final com.google.crypto.tink.internal.j0 a(vb0.t tVar) {
                return r0.j((p1) tVar);
            }
        }, p1.class, com.google.crypto.tink.internal.g0.class);
        c = com.google.crypto.tink.internal.y.a(new com.google.crypto.tink.internal.y.b() { // from class: xb0.o0
            @Override // com.google.crypto.tink.internal.y.b
            public final vb0.t a(com.google.crypto.tink.internal.j0 j0Var) {
                return r0.f((com.google.crypto.tink.internal.g0) j0Var);
            }
        }, aVarH, com.google.crypto.tink.internal.g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: xb0.p0
            @Override // com.google.crypto.tink.internal.g.b
            public final com.google.crypto.tink.internal.j0 a(vb0.g gVar, vb0.v vVar) {
                return r0.i((l1) gVar, vVar);
            }
        }, l1.class, com.google.crypto.tink.internal.f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: xb0.q0
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(com.google.crypto.tink.internal.j0 j0Var, vb0.v vVar) {
                return r0.e((com.google.crypto.tink.internal.f0) j0Var, vVar);
            }
        }, aVarH, com.google.crypto.tink.internal.f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static l1 e(com.google.crypto.tink.internal.f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
        }
        try {
            gc0.q0 q0VarW = gc0.q0.W(f0Var.g(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (q0VarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (q0VarW.S().size() == 32) {
                return l1.c(p1.b(l(f0Var.e()), q0VarW.T().S()), kc0.b.a(q0VarW.S().t(), vb0.v.b(vVar)), f0Var.c());
            }
            throw new GeneralSecurityException("Only 32 byte key size is accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 unused) {
            throw new GeneralSecurityException("Parsing XAesGcmKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static p1 f(com.google.crypto.tink.internal.g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            gc0.r0 r0VarU = gc0.r0.U(g0Var.d().W(), com.google.crypto.tink.shaded.protobuf.p.b());
            if (r0VarU.S() == 0) {
                return p1.b(l(g0Var.d().U()), r0VarU.R().S());
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e2);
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
    public static com.google.crypto.tink.internal.f0 i(l1 l1Var, vb0.v vVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((gc0.q0) gc0.q0.V().r(com.google.crypto.tink.shaded.protobuf.h.g(l1Var.e().d(vb0.v.b(vVar)))).s((gc0.s0) gc0.s0.T().r(l1Var.a().c()).e()).e()).toByteString(), gc0.e0.c.SYMMETRIC, k(l1Var.a().d()), l1Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.g0 j(p1 p1Var) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.XAesGcmKey").t(((gc0.r0) gc0.r0.T().r((gc0.s0) gc0.s0.T().r(p1Var.c()).e()).e()).toByteString()).r(k(p1Var.d())).e());
    }

    private static gc0.o0 k(p1.a aVar) throws GeneralSecurityException {
        if (Objects.equals(aVar, p1.a.b)) {
            return gc0.o0.TINK;
        }
        if (Objects.equals(aVar, p1.a.c)) {
            return gc0.o0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    private static p1.a l(gc0.o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return p1.a.b;
        }
        if (i == 2) {
            return p1.a.c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
