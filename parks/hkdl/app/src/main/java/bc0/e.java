package bc0;

import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.w;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.shaded.protobuf.b0;
import com.google.crypto.tink.shaded.protobuf.p;
import java.security.GeneralSecurityException;
import ob0.t;
import ob0.v;
import zb0.a0;
import zb0.d0;
import zb0.e0;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private static final dc0.a a;
    private static final z<ac0.e, g0> b;
    private static final y<g0> c;
    private static final com.google.crypto.tink.internal.g<ac0.a, f0> d;
    private static final com.google.crypto.tink.internal.f<f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a0.values().length];
            a = iArr;
            try {
                iArr[a0.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a0.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[a0.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        dc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: bc0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return e.j((ac0.e) tVar);
            }
        }, ac0.e.class, g0.class);
        c = y.a(new y.b() { // from class: bc0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return e.f((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: bc0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(ob0.g gVar, v vVar) {
                return e.i((ac0.a) gVar, vVar);
            }
        }, ac0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: bc0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(j0 j0Var, v vVar) {
                return e.e((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ac0.a e(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters");
        }
        try {
            zb0.f fVarX = zb0.f.X(f0Var.g(), p.b());
            if (fVarX.V() == 0) {
                return ac0.a.c(l(fVarX.U(), fVarX.T().size()), dc0.b.a(fVarX.T().t(), v.b(vVar)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacStreamingKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ac0.e f(g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            try {
                zb0.g gVarW = zb0.g.W(g0Var.d().X(), p.b());
                return l(gVarW.U(), gVarW.T());
            } catch (b0 e2) {
                throw new GeneralSecurityException("Parsing AesCtrHmacStreamingParameters failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters: " + g0Var.d().W());
    }

    public static void g() throws GeneralSecurityException {
        h(w.c());
    }

    public static void h(w wVar) throws GeneralSecurityException {
        wVar.m(b);
        wVar.l(c);
        wVar.k(d);
        wVar.j(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0 i(ac0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey", zb0.f.W().s(com.google.crypto.tink.shaded.protobuf.h.f(aVar.d().d(v.b(vVar)))).t(n(aVar.a())).build().toByteString(), e0.c.SYMMETRIC, o0.RAW, aVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 j(ac0.e eVar) throws GeneralSecurityException {
        return g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey").u(zb0.g.V().s(eVar.h()).t(n(eVar)).build().toByteString()).s(o0.RAW).build());
    }

    private static ac0.e.c k(a0 a0Var) throws GeneralSecurityException {
        int i = a.a[a0Var.ordinal()];
        if (i == 1) {
            return ac0.e.c.b;
        }
        if (i == 2) {
            return ac0.e.c.c;
        }
        if (i == 3) {
            return ac0.e.c.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static ac0.e l(zb0.h hVar, int i) throws GeneralSecurityException {
        return ac0.e.b().g(i).c(hVar.X()).b(hVar.V()).d(k(hVar.Y())).e(k(hVar.Z().U())).f(Integer.valueOf(hVar.Z().V())).a();
    }

    private static a0 m(ac0.e.c cVar) throws GeneralSecurityException {
        if (ac0.e.c.b.equals(cVar)) {
            return a0.SHA1;
        }
        if (ac0.e.c.c.equals(cVar)) {
            return a0.SHA256;
        }
        if (ac0.e.c.d.equals(cVar)) {
            return a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static zb0.h n(ac0.e eVar) throws GeneralSecurityException {
        return zb0.h.a0().s(eVar.c()).t(eVar.d()).u(m(eVar.e())).v(d0.W().s(m(eVar.f())).t(eVar.g())).build();
    }
}
