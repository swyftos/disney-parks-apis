package l6;

import android.net.Uri;
import com.google.common.collect.b2;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l implements w {
    private final Object a = new Object();
    private x5.r.f b;
    private u c;
    private c6.g.a d;
    private String e;
    private androidx.media3.exoplayer.upstream.k f;

    private u a(x5.r.f fVar) {
        c6.n.b bVarG = this.d;
        if (bVarG == null) {
            bVarG = new c6.n.b().g(this.e);
        }
        Uri uri = fVar.c;
        g0 g0Var = new g0(uri == null ? null : uri.toString(), fVar.h, bVarG);
        b2 b2VarH = fVar.e.k().h();
        while (b2VarH.hasNext()) {
            Map.Entry entry = (Map.Entry) b2VarH.next();
            g0Var.a((String) entry.getKey(), (String) entry.getValue());
        }
        h.b bVarF = new h.b().g(fVar.a, f0.d).d(fVar.f).e(fVar.g).f(com.google.common.primitives.g.p(fVar.j));
        androidx.media3.exoplayer.upstream.k kVar = this.f;
        if (kVar != null) {
            bVarF.c(kVar);
        }
        h hVarA = bVarF.a(g0Var);
        hVarA.F(0, fVar.c());
        return hVarA;
    }

    @Override // l6.w
    public u get(x5.r rVar) {
        u uVar;
        com.google.common.base.p.s(rVar.b);
        x5.r.f fVar = rVar.b.c;
        if (fVar == null) {
            return u.a;
        }
        synchronized (this.a) {
            try {
                if (!fVar.equals(this.b)) {
                    this.b = fVar;
                    this.c = a(fVar);
                }
                uVar = (u) com.google.common.base.p.s(this.c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return uVar;
    }
}
