package wa0;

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
import ya0.e0;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class e {
    private static final cb0.a a;
    private static final z<va0.f, g0> b;
    private static final y<g0> c;
    private static final com.google.crypto.tink.internal.g<va0.a, f0> d;
    private static final com.google.crypto.tink.internal.f<f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o0.values().length];
            a = iArr;
            try {
                iArr[o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        cb0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesCmacKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: wa0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return e.k((va0.f) tVar);
            }
        }, va0.f.class, g0.class);
        c = y.a(new y.b() { // from class: wa0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return e.g((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: wa0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(na0.g gVar, v vVar) {
                return e.j((va0.a) gVar, vVar);
            }
        }, va0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: wa0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final na0.g a(j0 j0Var, v vVar) {
                return e.f((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    private static ya0.c e(va0.f fVar) {
        return ya0.c.T().r(fVar.c()).e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static va0.a f(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
        try {
            ya0.a aVarW = ya0.a.W(f0Var.g(), p.b());
            if (aVarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return va0.a.c().e(va0.f.b().b(aVarW.S().size()).c(aVarW.T().S()).d(m(f0Var.e())).a()).c(cb0.b.a(aVarW.S().s(), v.b(vVar))).d(f0Var.c()).a();
        } catch (b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static va0.f g(g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            try {
                ya0.b bVarV = ya0.b.V(g0Var.d().W(), p.b());
                return va0.f.b().b(bVarV.S()).c(bVarV.T().S()).d(m(g0Var.d().U())).a();
            } catch (b0 e2) {
                throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: " + g0Var.d().V());
    }

    public static void h() throws GeneralSecurityException {
        i(w.c());
    }

    public static void i(w wVar) throws GeneralSecurityException {
        wVar.m(b);
        wVar.l(c);
        wVar.k(d);
        wVar.j(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0 j(va0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesCmacKey", ya0.a.V().s(e(aVar.a())).r(com.google.crypto.tink.shaded.protobuf.h.g(aVar.d().d(v.b(vVar)))).e().toByteString(), e0.c.SYMMETRIC, l(aVar.a().f()), aVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 k(va0.f fVar) throws GeneralSecurityException {
        return g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.AesCmacKey").t(ya0.b.U().s(e(fVar)).r(fVar.d()).e().toByteString()).r(l(fVar.f())).e());
    }

    private static o0 l(va0.f.c cVar) throws GeneralSecurityException {
        if (va0.f.c.b.equals(cVar)) {
            return o0.TINK;
        }
        if (va0.f.c.c.equals(cVar)) {
            return o0.CRUNCHY;
        }
        if (va0.f.c.e.equals(cVar)) {
            return o0.RAW;
        }
        if (va0.f.c.d.equals(cVar)) {
            return o0.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static va0.f.c m(o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return va0.f.c.b;
        }
        if (i == 2) {
            return va0.f.c.c;
        }
        if (i == 3) {
            return va0.f.c.d;
        }
        if (i == 4) {
            return va0.f.c.e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
