package com.snap.camerakit.internal;

import android.content.Context;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tc1 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final pm0 c;
    public final pm0 d;
    public final yd1 e;
    public final yd1 f;
    public final yd1 g;
    public final yd1 h;
    public final pm0 i;
    public final yd1 j;
    public final yd1 k;
    public final yd1 l;
    public final yd1 m;
    public final yd1 n;
    public final yd1 o;
    public final yd1 p;
    public final yd1 q;

    public tc1(pm0 pm0Var, yd1 yd1Var, pm0 pm0Var2, pm0 pm0Var3, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, yd1 yd1Var5, pm0 pm0Var4, yd1 yd1Var6, yd1 yd1Var7, yd1 yd1Var8, yd1 yd1Var9, yd1 yd1Var10, yd1 yd1Var11, yd1 yd1Var12, yd1 yd1Var13) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = pm0Var2;
        this.d = pm0Var3;
        this.e = yd1Var2;
        this.f = yd1Var3;
        this.g = yd1Var4;
        this.h = yd1Var5;
        this.i = pm0Var4;
        this.j = yd1Var6;
        this.k = yd1Var7;
        this.l = yd1Var8;
        this.m = yd1Var9;
        this.n = yd1Var10;
        this.o = yd1Var11;
        this.p = yd1Var12;
        this.q = yd1Var13;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return tc.e((Context) this.a.a, (hc) this.b.get(), (m53) this.c.a, (i42) this.d.a, (a7) this.e.get(), (String) this.f.get(), (Consumer) this.g.get(), (nj1) this.h.get(), (Set) this.i.a, (cs1) this.j.get(), (cs1) this.k.get(), (SSLSocketFactory) this.l.get(), this.m, (x45) this.n.get(), (Extension.Registry) this.o.get(), (ff3) this.p.get(), (yq5) this.q.get());
    }
}
