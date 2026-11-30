package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s60 {
    public boolean a;
    public u44 b;
    public jq0 c;
    public gz0 d;
    public sg3 e;
    public z04 f;
    public fc2 g;
    public ec2 h;
    public ab i;
    public t3 j;
    public q32 k;
    public Boolean l;
    public Boolean m;
    public ap1 n;
    public Boolean o;
    public bd4 p;
    public Boolean q;
    public Boolean r;
    public Boolean s;
    public Boolean t;
    public bd4 u;
    public bd4 v;
    public Boolean w;
    public c54 x;
    public Consumer y;

    public final s60 a(Consumer consumer) {
        this.y = consumer;
        return this;
    }

    public final s60 b(u00 u00Var) {
        u00Var.getClass();
        this.g = u00Var;
        return this;
    }

    public final s60 c(yl1 yl1Var) {
        this.d = yl1Var;
        return this;
    }

    public final s60 d(ap1 ap1Var) {
        ap1Var.getClass();
        this.n = ap1Var;
        return this;
    }

    public final s60 e(q32 q32Var) {
        q32Var.getClass();
        this.k = q32Var;
        return this;
    }

    public final s60 f(g42 g42Var) {
        this.p = g42Var;
        return this;
    }

    public final s60 g(sg3 sg3Var) {
        sg3Var.getClass();
        this.e = sg3Var;
        return this;
    }

    public final s60 h(z04 z04Var) {
        z04Var.getClass();
        this.f = z04Var;
        return this;
    }

    public final s60 i(c54 c54Var) {
        this.x = c54Var;
        return this;
    }

    public final s60 j(bd4 bd4Var) {
        bd4Var.getClass();
        this.v = bd4Var;
        return this;
    }

    public final s60 k(Set set) {
        this.h = new rt3(set);
        return this;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    public final gl1 l() {
        this.q = Boolean.valueOf(this.a);
        vi0.b(gz0.class, this.d);
        vi0.b(sg3.class, this.e);
        vi0.b(z04.class, this.f);
        vi0.b(fc2.class, this.g);
        vi0.b(hc.class, this.h);
        vi0.b(ab.class, this.i);
        vi0.b(t3.class, this.j);
        vi0.b(q32.class, this.k);
        vi0.b(Boolean.class, this.l);
        vi0.b(Boolean.class, this.m);
        vi0.b(ap1.class, this.n);
        vi0.b(Boolean.class, this.o);
        vi0.b(bd4.class, this.p);
        vi0.b(Boolean.class, this.q);
        vi0.b(Boolean.class, this.r);
        vi0.b(Boolean.class, this.s);
        vi0.b(Boolean.class, this.t);
        vi0.b(bd4.class, this.u);
        vi0.b(bd4.class, this.v);
        vi0.b(Boolean.class, this.w);
        return new gl1(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y);
    }

    public final s60 m() {
        this.a = true;
        return this;
    }

    public final s60 n(bd4 bd4Var) {
        bd4Var.getClass();
        this.u = bd4Var;
        return this;
    }
}
