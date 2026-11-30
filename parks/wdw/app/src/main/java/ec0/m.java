package ec0;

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
import gc0.c0;
import gc0.d0;
import gc0.e0;
import gc0.o0;
import java.security.GeneralSecurityException;
import vb0.t;
import vb0.v;

/* JADX INFO: loaded from: classes34.dex */
public final class m {
    private static final kc0.a a;
    private static final com.google.crypto.tink.internal.c<o0, dc0.n.d> b;
    private static final com.google.crypto.tink.internal.c<a0, dc0.n.c> c;
    private static final z<dc0.n, g0> d;
    private static final y<g0> e;
    private static final com.google.crypto.tink.internal.g<dc0.i, f0> f;
    private static final com.google.crypto.tink.internal.f<f0> g;

    static {
        kc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.HmacKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.c.a().a(o0.RAW, dc0.n.d.e).a(o0.TINK, dc0.n.d.b).a(o0.LEGACY, dc0.n.d.d).a(o0.CRUNCHY, dc0.n.d.c).b();
        c = com.google.crypto.tink.internal.c.a().a(a0.SHA1, dc0.n.c.b).a(a0.SHA224, dc0.n.c.c).a(a0.SHA256, dc0.n.c.d).a(a0.SHA384, dc0.n.c.e).a(a0.SHA512, dc0.n.c.f).b();
        d = z.a(new z.b() { // from class: ec0.i
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return m.k((dc0.n) tVar);
            }
        }, dc0.n.class, g0.class);
        e = y.a(new y.b() { // from class: ec0.j
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return m.g((g0) j0Var);
            }
        }, aVarH, g0.class);
        f = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: ec0.k
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(vb0.g gVar, v vVar) {
                return m.j((dc0.i) gVar, vVar);
            }
        }, dc0.i.class, f0.class);
        g = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: ec0.l
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(j0 j0Var, v vVar) {
                return m.f((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    private static d0 e(dc0.n nVar) throws GeneralSecurityException {
        return (d0) d0.V().s(nVar.c()).r((a0) c.c(nVar.d())).e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static dc0.i f(f0 f0Var, v vVar) throws GeneralSecurityException, b0 {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            gc0.b0 b0VarX = gc0.b0.X(f0Var.g(), p.b());
            if (b0VarX.V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return dc0.i.c().e(dc0.n.b().c(b0VarX.T().size()).d(b0VarX.U().U()).b(c.b(b0VarX.U().T())).e(b.b(f0Var.e())).a()).d(kc0.b.a(b0VarX.T().t(), v.b(vVar))).c(f0Var.c()).a();
        } catch (b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static dc0.n g(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: " + g0Var.d().V());
        }
        try {
            c0 c0VarX = c0.X(g0Var.d().W(), p.b());
            if (c0VarX.V() == 0) {
                return dc0.n.b().c(c0VarX.T()).d(c0VarX.U().U()).b(c.b(c0VarX.U().T())).e(b.b(g0Var.d().U())).a();
            }
            throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + c0VarX.V());
        } catch (b0 e2) {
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
    public static f0 j(dc0.i iVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.HmacKey", ((gc0.b0) gc0.b0.W().s(e(iVar.a())).r(com.google.crypto.tink.shaded.protobuf.h.g(iVar.e().d(v.b(vVar)))).e()).toByteString(), e0.c.SYMMETRIC, (o0) b.c(iVar.a().g()), iVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 k(dc0.n nVar) throws GeneralSecurityException {
        return g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.HmacKey").t(((c0) c0.W().s(e(nVar)).r(nVar.e()).e()).toByteString()).r((o0) b.c(nVar.g())).e());
    }
}
