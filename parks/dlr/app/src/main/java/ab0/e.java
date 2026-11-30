package ab0;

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
import na0.t;
import na0.v;
import ya0.a0;
import ya0.d0;
import ya0.e0;
import ya0.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private static final cb0.a a;
    private static final z<za0.e, g0> b;
    private static final y<g0> c;
    private static final com.google.crypto.tink.internal.g<za0.a, f0> d;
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
        cb0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: ab0.a
            public final j0 a(t tVar) {
                return e.j((za0.e) tVar);
            }
        }, za0.e.class, g0.class);
        c = y.a(new y.b() { // from class: ab0.b
            public final t a(j0 j0Var) {
                return e.f((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: ab0.c
            public final j0 a(na0.g gVar, v vVar) {
                return e.i((za0.a) gVar, vVar);
            }
        }, za0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: ab0.d
            public final na0.g a(j0 j0Var, v vVar) {
                return e.e((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static za0.a e(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters");
        }
        try {
            ya0.f fVarW = ya0.f.W(f0Var.g(), p.b());
            if (fVarW.U() == 0) {
                return za0.a.c(l(fVarW.T(), fVarW.S().size()), cb0.b.a(fVarW.S().s(), v.b(vVar)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacStreamingKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static za0.e f(g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            try {
                ya0.g gVarV = ya0.g.V(g0Var.d().W(), p.b());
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
    public static f0 i(za0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey", ya0.f.V().r(com.google.crypto.tink.shaded.protobuf.h.g(aVar.d().d(v.b(vVar)))).s(n(aVar.a())).build().toByteString(), e0.c.SYMMETRIC, o0.RAW, aVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 j(za0.e eVar) throws GeneralSecurityException {
        return g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey").t(ya0.g.U().r(eVar.h()).s(n(eVar)).build().toByteString()).r(o0.RAW).build());
    }

    private static za0.e.c k(a0 a0Var) throws GeneralSecurityException {
        int i = a.a[a0Var.ordinal()];
        if (i == 1) {
            return za0.e.c.b;
        }
        if (i == 2) {
            return za0.e.c.c;
        }
        if (i == 3) {
            return za0.e.c.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static za0.e l(ya0.h hVar, int i) throws GeneralSecurityException {
        return za0.e.b().g(i).c(hVar.W()).b(hVar.U()).d(k(hVar.X())).e(k(hVar.Y().T())).f(Integer.valueOf(hVar.Y().U())).a();
    }

    private static a0 m(za0.e.c cVar) throws GeneralSecurityException {
        if (za0.e.c.b.equals(cVar)) {
            return a0.SHA1;
        }
        if (za0.e.c.c.equals(cVar)) {
            return a0.SHA256;
        }
        if (za0.e.c.d.equals(cVar)) {
            return a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static ya0.h n(za0.e eVar) throws GeneralSecurityException {
        return ya0.h.Z().r(eVar.c()).s(eVar.d()).t(m(eVar.e())).u(d0.V().r(m(eVar.f())).s(eVar.g())).build();
    }
}
