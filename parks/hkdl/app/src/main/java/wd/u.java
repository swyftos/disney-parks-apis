package wd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class u implements c, xd.a.b {
    private final String a;
    private final boolean b;
    private final List<xd.a.b> c = new ArrayList();
    private final de.t.a d;
    private final xd.a<?, Float> e;
    private final xd.a<?, Float> f;
    private final xd.a<?, Float> g;

    public u(ee.b bVar, de.t tVar) {
        this.a = tVar.c();
        this.b = tVar.g();
        this.d = tVar.f();
        xd.d dVarJ = tVar.e().j();
        this.e = dVarJ;
        xd.d dVarJ2 = tVar.b().j();
        this.f = dVarJ2;
        xd.d dVarJ3 = tVar.d().j();
        this.g = dVarJ3;
        bVar.j(dVarJ);
        bVar.j(dVarJ2);
        bVar.j(dVarJ3);
        dVarJ.a(this);
        dVarJ2.a(this);
        dVarJ3.a(this);
    }

    void c(xd.a.b bVar) {
        this.c.add(bVar);
    }

    @Override // xd.a.b
    public void d() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).d();
        }
    }

    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
    }

    public xd.a<?, Float> f() {
        return this.f;
    }

    public xd.a<?, Float> h() {
        return this.g;
    }

    public xd.a<?, Float> j() {
        return this.e;
    }

    de.t.a k() {
        return this.d;
    }

    public boolean l() {
        return this.b;
    }
}
