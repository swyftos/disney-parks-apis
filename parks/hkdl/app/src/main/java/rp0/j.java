package rp0;

import java.security.Key;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class j {
    private lp0.c c;
    private lp0.c d;
    private lp0.c e;
    private boolean f;
    private a g;
    private e h;
    private boolean i;
    private String j;
    private boolean k;
    private boolean o;
    private boolean p;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean w;
    private hp0.a x;
    private hp0.a y;
    private up0.b a = new m(null);
    private up0.a b = new m(null);
    private l l = new l();
    private List<b> m = new ArrayList();
    private boolean n = true;
    private boolean q = false;
    private boolean u = false;
    private boolean v = false;

    public i a() {
        ArrayList arrayList = new ArrayList();
        if (!this.u) {
            if (!this.v) {
                if (!this.f) {
                    if (this.g == null) {
                        this.g = new a(Collections.EMPTY_SET, false);
                    }
                    arrayList.add(this.g);
                }
                if (this.h == null) {
                    this.h = new e(null, false);
                }
                arrayList.add(this.h);
                arrayList.add(this.l);
                arrayList.add(this.j == null ? new n(this.i) : new n(this.j));
                arrayList.add(new f(this.k));
            }
            arrayList.addAll(this.m);
        }
        i iVar = new i();
        iVar.u(arrayList);
        iVar.v(this.a);
        iVar.e(this.b);
        iVar.j(this.c);
        iVar.f(this.d);
        iVar.g(this.e);
        iVar.r(this.n);
        iVar.p(this.o);
        iVar.q(this.p);
        iVar.m(this.w);
        iVar.s(this.q);
        iVar.t(this.s);
        iVar.o(this.r);
        iVar.n(this.t);
        iVar.k(null);
        iVar.h(null);
        iVar.l(this.x);
        iVar.i(this.y);
        return iVar;
    }

    public j b(int i) {
        this.l.b(i);
        return this;
    }

    public j c(lp0.c cVar) {
        this.c = cVar;
        return this;
    }

    public j d(Key key) {
        return e(new m(key));
    }

    public j e(up0.b bVar) {
        this.a = bVar;
        return this;
    }
}
