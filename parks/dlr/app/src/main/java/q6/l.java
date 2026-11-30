package q6;

import android.net.Uri;
import com.google.common.collect.d3;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class l implements w {
    private final Object a = new Object();
    private e6.r.f b;
    private u c;
    private j6.f.a d;
    private String e;
    private f7.k f;

    private u b(e6.r.f fVar) {
        j6.f.a aVarF = this.d;
        if (aVarF == null) {
            aVarF = new j6.l.b().f(this.e);
        }
        Uri uri = fVar.c;
        g0 g0Var = new g0(uri == null ? null : uri.toString(), fVar.h, aVarF);
        d3 d3VarJ = fVar.e.k().j();
        while (d3VarJ.hasNext()) {
            Map.Entry entry = (Map.Entry) d3VarJ.next();
            g0Var.c((String) entry.getKey(), (String) entry.getValue());
        }
        h.b bVarE = new h.b().f(fVar.a, f0.d).c(fVar.f).d(fVar.g).e(com.google.common.primitives.g.p(fVar.j));
        f7.k kVar = this.f;
        if (kVar != null) {
            bVarE.b(kVar);
        }
        h hVarA = bVarE.a(g0Var);
        hVarA.E(0, fVar.c());
        return hVarA;
    }

    @Override // q6.w
    public u a(e6.r rVar) {
        u uVar;
        com.google.common.base.s.s(rVar.b);
        e6.r.f fVar = rVar.b.c;
        if (fVar == null) {
            return u.a;
        }
        synchronized (this.a) {
            try {
                if (!fVar.equals(this.b)) {
                    this.b = fVar;
                    this.c = b(fVar);
                }
                uVar = (u) com.google.common.base.s.s(this.c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return uVar;
    }
}
