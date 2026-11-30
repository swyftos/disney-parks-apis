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
import zb0.e0;
import zb0.o;
import zb0.o0;
import zb0.q;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class j {
    private static final dc0.a a;
    private static final z<ac0.j, g0> b;
    private static final y<g0> c;
    private static final com.google.crypto.tink.internal.g<ac0.f, f0> d;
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
        dc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: bc0.f
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return j.j((ac0.j) tVar);
            }
        }, ac0.j.class, g0.class);
        c = y.a(new y.b() { // from class: bc0.g
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return j.f((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: bc0.h
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(ob0.g gVar, v vVar) {
                return j.i((ac0.f) gVar, vVar);
            }
        }, ac0.f.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: bc0.i
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(j0 j0Var, v vVar) {
                return j.e((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ac0.f e(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters");
        }
        try {
            o oVarX = o.X(f0Var.g(), p.b());
            if (oVarX.V() == 0) {
                return ac0.f.c(l(oVarX.U(), oVarX.T().size()), dc0.b.a(oVarX.T().t(), v.b(vVar)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmHkdfStreamingKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ac0.j f(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters: " + g0Var.d().W());
        }
        try {
            zb0.p pVarX = zb0.p.X(g0Var.d().X(), p.b());
            if (pVarX.V() == 0) {
                return l(pVarX.U(), pVarX.T());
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
    public static f0 i(ac0.f fVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey", o.W().s(com.google.crypto.tink.shaded.protobuf.h.f(fVar.d().d(v.b(vVar)))).t(n(fVar.a())).build().toByteString(), e0.c.SYMMETRIC, o0.RAW, fVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 j(ac0.j jVar) throws GeneralSecurityException {
        return g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey").u(zb0.p.W().s(jVar.f()).t(n(jVar)).build().toByteString()).s(o0.RAW).build());
    }

    private static ac0.j.c k(a0 a0Var) throws GeneralSecurityException {
        int i = a.a[a0Var.ordinal()];
        if (i == 1) {
            return ac0.j.c.b;
        }
        if (i == 2) {
            return ac0.j.c.c;
        }
        if (i == 3) {
            return ac0.j.c.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + a0Var.getNumber());
    }

    private static ac0.j l(q qVar, int i) throws GeneralSecurityException {
        return ac0.j.b().e(i).c(qVar.W()).b(qVar.U()).d(k(qVar.X())).a();
    }

    private static a0 m(ac0.j.c cVar) throws GeneralSecurityException {
        if (ac0.j.c.b.equals(cVar)) {
            return a0.SHA1;
        }
        if (ac0.j.c.c.equals(cVar)) {
            return a0.SHA256;
        }
        if (ac0.j.c.d.equals(cVar)) {
            return a0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    private static q n(ac0.j jVar) throws GeneralSecurityException {
        return q.Y().s(jVar.c()).t(jVar.d()).u(m(jVar.e())).build();
    }
}
