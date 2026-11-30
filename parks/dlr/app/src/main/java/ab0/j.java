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
import ya0.e0;
import ya0.o;
import ya0.o0;
import ya0.q;

/* JADX INFO: loaded from: classes7.dex */
public final class j {
    private static final cb0.a a;
    private static final z<za0.j, g0> b;
    private static final y<g0> c;
    private static final com.google.crypto.tink.internal.g<za0.f, f0> d;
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
        cb0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: ab0.f
            public final j0 a(t tVar) {
                return j.j((za0.j) tVar);
            }
        }, za0.j.class, g0.class);
        c = y.a(new y.b() { // from class: ab0.g
            public final t a(j0 j0Var) {
                return j.f((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: ab0.h
            public final j0 a(na0.g gVar, v vVar) {
                return j.i((za0.f) gVar, vVar);
            }
        }, za0.f.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: ab0.i
            public final na0.g a(j0 j0Var, v vVar) {
                return j.e((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static za0.f e(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters");
        }
        try {
            o oVarW = o.W(f0Var.g(), p.b());
            if (oVarW.U() == 0) {
                return za0.f.c(l(oVarW.T(), oVarW.S().size()), cb0.b.a(oVarW.S().s(), v.b(vVar)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmHkdfStreamingKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static za0.j f(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters: " + g0Var.d().V());
        }
        try {
            ya0.p pVarW = ya0.p.W(g0Var.d().W(), p.b());
            if (pVarW.U() == 0) {
                return l(pVarW.T(), pVarW.S());
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (b0 e2) {
            throw new GeneralSecurityException("Parsing AesGcmHkdfStreamingParameters failed: ", e2);
        }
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
    public static f0 i(za0.f fVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey", o.V().r(com.google.crypto.tink.shaded.protobuf.h.g(fVar.d().d(v.b(vVar)))).s(n(fVar.a())).build().toByteString(), e0.c.SYMMETRIC, o0.RAW, fVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 j(za0.j jVar) throws GeneralSecurityException {
        return g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey").t(ya0.p.V().r(jVar.f()).s(n(jVar)).build().toByteString()).r(o0.RAW).build());
    }

    private static za0.j.c k(a0 a0Var) throws GeneralSecurityException {
        int i = a.a[a0Var.ordinal()];
        if (i == 1) {
            return za0.j.c.b;
        }
        if (i == 2) {
            return za0.j.c.c;
        }
        if (i == 3) {
            return za0.j.c.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static za0.j l(q qVar, int i) throws GeneralSecurityException {
        return za0.j.b().e(i).c(qVar.V()).b(qVar.T()).d(k(qVar.W())).a();
    }

    private static a0 m(za0.j.c cVar) throws GeneralSecurityException {
        if (za0.j.c.b.equals(cVar)) {
            return a0.SHA1;
        }
        if (za0.j.c.c.equals(cVar)) {
            return a0.SHA256;
        }
        if (za0.j.c.d.equals(cVar)) {
            return a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static q n(za0.j jVar) throws GeneralSecurityException {
        return q.X().r(jVar.c()).s(jVar.d()).t(m(jVar.e())).build();
    }
}
