package ic0;

import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.w;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.shaded.protobuf.b0;
import com.google.crypto.tink.shaded.protobuf.p;
import gc0.a0;
import gc0.d0;
import gc0.e0;
import gc0.o0;
import java.security.GeneralSecurityException;
import vb0.t;
import vb0.v;

/* JADX INFO: loaded from: classes35.dex */
public final class e {
    private static final kc0.a a;
    private static final z<hc0.e, g0> b;
    private static final y<g0> c;
    private static final com.google.crypto.tink.internal.g<hc0.a, f0> d;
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
        kc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: ic0.a
            public final j0 a(t tVar) {
                return e.j((hc0.e) tVar);
            }
        }, hc0.e.class, g0.class);
        c = y.a(new y.b() { // from class: ic0.b
            public final t a(j0 j0Var) {
                return e.f((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: ic0.c
            public final j0 a(vb0.g gVar, v vVar) {
                return e.i((hc0.a) gVar, vVar);
            }
        }, hc0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: ic0.d
            public final vb0.g a(j0 j0Var, v vVar) {
                return e.e((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static hc0.a e(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters");
        }
        try {
            gc0.f fVarW = gc0.f.W(f0Var.g(), p.b());
            if (fVarW.U() == 0) {
                return hc0.a.c(l(fVarW.T(), fVarW.S().size()), kc0.b.a(fVarW.S().t(), v.b(vVar)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacStreamingKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static hc0.e f(g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            try {
                gc0.g gVarV = gc0.g.V(g0Var.d().W(), p.b());
                return l(gVarV.T(), gVarV.S());
            } catch (b0 e2) {
                throw new GeneralSecurityException("Parsing AesCtrHmacStreamingParameters failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters: " + g0Var.d().V());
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
    public static f0 i(hc0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey", gc0.f.V().r(com.google.crypto.tink.shaded.protobuf.h.g(aVar.d().d(v.b(vVar)))).s(n(aVar.a())).build().toByteString(), e0.c.SYMMETRIC, o0.RAW, aVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 j(hc0.e eVar) throws GeneralSecurityException {
        return g0.c(gc0.g0.X().s("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey").t(gc0.g.U().r(eVar.h()).s(n(eVar)).build().toByteString()).r(o0.RAW).build());
    }

    private static hc0.e.c k(a0 a0Var) throws GeneralSecurityException {
        int i = a.a[a0Var.ordinal()];
        if (i == 1) {
            return hc0.e.c.b;
        }
        if (i == 2) {
            return hc0.e.c.c;
        }
        if (i == 3) {
            return hc0.e.c.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static hc0.e l(gc0.h hVar, int i) throws GeneralSecurityException {
        return hc0.e.b().g(i).c(hVar.W()).b(hVar.U()).d(k(hVar.X())).e(k(hVar.Y().T())).f(Integer.valueOf(hVar.Y().U())).a();
    }

    private static a0 m(hc0.e.c cVar) throws GeneralSecurityException {
        if (hc0.e.c.b.equals(cVar)) {
            return a0.SHA1;
        }
        if (hc0.e.c.c.equals(cVar)) {
            return a0.SHA256;
        }
        if (hc0.e.c.d.equals(cVar)) {
            return a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static gc0.h n(hc0.e eVar) throws GeneralSecurityException {
        return gc0.h.Z().r(eVar.c()).s(eVar.d()).t(m(eVar.e())).u(d0.V().r(m(eVar.f())).s(eVar.g())).build();
    }
}
