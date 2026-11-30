package xb0;

import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.w;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.shaded.protobuf.p;
import java.security.GeneralSecurityException;
import ob0.t;
import ob0.v;
import zb0.a0;
import zb0.b0;
import zb0.c0;
import zb0.d0;
import zb0.e0;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class m {
    private static final dc0.a a;
    private static final com.google.crypto.tink.internal.c<o0, wb0.n.d> b;
    private static final com.google.crypto.tink.internal.c<a0, wb0.n.c> c;
    private static final z<wb0.n, g0> d;
    private static final y<g0> e;
    private static final com.google.crypto.tink.internal.g<wb0.i, f0> f;
    private static final com.google.crypto.tink.internal.f<f0> g;

    static {
        dc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.HmacKey");
        a = aVarH;
        b = com.google.crypto.tink.internal.c.a().a(o0.RAW, wb0.n.d.e).a(o0.TINK, wb0.n.d.b).a(o0.LEGACY, wb0.n.d.d).a(o0.CRUNCHY, wb0.n.d.c).b();
        c = com.google.crypto.tink.internal.c.a().a(a0.SHA1, wb0.n.c.b).a(a0.SHA224, wb0.n.c.c).a(a0.SHA256, wb0.n.c.d).a(a0.SHA384, wb0.n.c.e).a(a0.SHA512, wb0.n.c.f).b();
        d = z.a(new z.b() { // from class: xb0.i
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return m.k((wb0.n) tVar);
            }
        }, wb0.n.class, g0.class);
        e = y.a(new y.b() { // from class: xb0.j
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return m.g((g0) j0Var);
            }
        }, aVarH, g0.class);
        f = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: xb0.k
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(ob0.g gVar, v vVar) {
                return m.j((wb0.i) gVar, vVar);
            }
        }, wb0.i.class, f0.class);
        g = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: xb0.l
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(j0 j0Var, v vVar) {
                return m.f((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    private static d0 e(wb0.n nVar) throws GeneralSecurityException {
        return d0.W().t(nVar.c()).s((a0) c.c(nVar.d())).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static wb0.i f(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            b0 b0VarY = b0.Y(f0Var.g(), p.b());
            if (b0VarY.W() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return wb0.i.c().e(wb0.n.b().c(b0VarY.U().size()).d(b0VarY.V().V()).b(c.b(b0VarY.V().U())).e(b.b(f0Var.e())).a()).d(dc0.b.a(b0VarY.U().t(), v.b(vVar))).c(f0Var.c()).a();
        } catch (com.google.crypto.tink.shaded.protobuf.b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static wb0.n g(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: " + g0Var.d().W());
        }
        try {
            c0 c0VarY = c0.Y(g0Var.d().X(), p.b());
            if (c0VarY.W() == 0) {
                return wb0.n.b().c(c0VarY.U()).d(c0VarY.V().V()).b(c.b(c0VarY.V().U())).e(b.b(g0Var.d().V())).a();
            }
            throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + c0VarY.W());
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
    public static f0 j(wb0.i iVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.HmacKey", b0.X().t(e(iVar.a())).s(com.google.crypto.tink.shaded.protobuf.h.f(iVar.e().d(v.b(vVar)))).build().toByteString(), e0.c.SYMMETRIC, (o0) b.c(iVar.a().g()), iVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 k(wb0.n nVar) throws GeneralSecurityException {
        return g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.HmacKey").u(c0.X().t(e(nVar)).s(nVar.e()).build().toByteString()).s((o0) b.c(nVar.g())).build());
    }
}
