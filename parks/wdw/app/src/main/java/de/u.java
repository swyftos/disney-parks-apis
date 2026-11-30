package de;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class u implements c, ee.a.b {
    private final String a;
    private final boolean b;
    private final List<ee.a.b> c = new ArrayList();
    private final ke.t.a d;
    private final ee.a<?, Float> e;
    private final ee.a<?, Float> f;
    private final ee.a<?, Float> g;

    public u(le.b bVar, ke.t tVar) {
        this.a = tVar.c();
        this.b = tVar.g();
        this.d = tVar.f();
        ee.d dVarA = tVar.e().a();
        this.e = dVarA;
        ee.d dVarA2 = tVar.b().a();
        this.f = dVarA2;
        ee.d dVarA3 = tVar.d().a();
        this.g = dVarA3;
        bVar.j(dVarA);
        bVar.j(dVarA2);
        bVar.j(dVarA3);
        dVarA.a(this);
        dVarA2.a(this);
        dVarA3.a(this);
    }

    void c(ee.a.b bVar) {
        this.c.add(bVar);
    }

    public ee.a<?, Float> f() {
        return this.f;
    }

    @Override // ee.a.b
    public void g() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).g();
        }
    }

    @Override // de.c
    public void h(List<c> list, List<c> list2) {
    }

    public ee.a<?, Float> i() {
        return this.g;
    }

    public ee.a<?, Float> j() {
        return this.e;
    }

    ke.t.a k() {
        return this.d;
    }

    public boolean l() {
        return this.b;
    }
}
