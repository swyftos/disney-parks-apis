package wa0;

import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.w;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.shaded.protobuf.p;
import java.security.GeneralSecurityException;
import na0.t;
import na0.v;
import ya0.a0;
import ya0.b0;
import ya0.c0;
import ya0.d0;
import ya0.e0;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class m {
    private static final cb0.a a;
    private static final com.google.crypto.tink.internal.c<o0, va0.n.d> b;
    private static final com.google.crypto.tink.internal.c<a0, va0.n.c> c;
    private static final z<va0.n, g0> d;
    private static final y<g0> e;
    private static final com.google.crypto.tink.internal.g<va0.i, f0> f;
    private static final com.google.crypto.tink.internal.f<f0> g;

    static {
        cb0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.HmacKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.c.a().a(o0.RAW, va0.n.d.e).a(o0.TINK, va0.n.d.b).a(o0.LEGACY, va0.n.d.d).a(o0.CRUNCHY, va0.n.d.c).b();
        c = com.google.crypto.tink.internal.c.a().a(a0.SHA1, va0.n.c.b).a(a0.SHA224, va0.n.c.c).a(a0.SHA256, va0.n.c.d).a(a0.SHA384, va0.n.c.e).a(a0.SHA512, va0.n.c.f).b();
        d = z.a(new z.b() { // from class: wa0.i
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return m.k((va0.n) tVar);
            }
        }, va0.n.class, g0.class);
        e = y.a(new y.b() { // from class: wa0.j
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return m.g((g0) j0Var);
            }
        }, aVarH, g0.class);
        f = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: wa0.k
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(na0.g gVar, v vVar) {
                return m.j((va0.i) gVar, vVar);
            }
        }, va0.i.class, f0.class);
        g = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: wa0.l
            @Override // com.google.crypto.tink.internal.f.b
            public final na0.g a(j0 j0Var, v vVar) {
                return m.f((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    private static d0 e(va0.n nVar) throws GeneralSecurityException {
        return d0.V().s(nVar.c()).r(c.c(nVar.d())).e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static va0.i f(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            b0 b0VarX = b0.X(f0Var.g(), p.b());
            if (b0VarX.V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return va0.i.c().e(va0.n.b().c(b0VarX.T().size()).d(b0VarX.U().U()).b(c.b(b0VarX.U().T())).e(b.b(f0Var.e())).a()).d(cb0.b.a(b0VarX.T().s(), v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static va0.n g(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            c0 c0VarX = c0.X(g0Var.d().W(), p.b());
            if (c0VarX.V() == 0) {
                return va0.n.b().c(c0VarX.T()).d(c0VarX.U().U()).b(c.b(c0VarX.U().T())).e(b.b(g0Var.d().U())).a();
            }
            throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + c0VarX.V());
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e2);
        }
    }

    public static void h() throws GeneralSecurityException {
        i(w.c());
    }

    public static void i(w wVar) throws GeneralSecurityException {
        wVar.m(d);
        wVar.l(e);
        wVar.k(f);
        wVar.j(g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0 j(va0.i iVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.HmacKey", b0.W().s(e(iVar.a())).r(com.google.crypto.tink.shaded.protobuf.h.g(iVar.e().d(v.b(vVar)))).e().toByteString(), e0.c.SYMMETRIC, b.c(iVar.a().g()), iVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 k(va0.n nVar) throws GeneralSecurityException {
        return g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.HmacKey").t(c0.W().s(e(nVar)).r(nVar.e()).e().toByteString()).r(b.c(nVar.g())).e());
    }
}
