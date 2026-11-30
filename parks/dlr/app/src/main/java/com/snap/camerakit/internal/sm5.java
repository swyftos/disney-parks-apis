package com.snap.camerakit.internal;

import android.content.Context;
import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sm5 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;
    public final yd1 g;
    public final yd1 h;
    public final yd1 i;
    public final yd1 j;
    public final yd1 k;

    public sm5(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, yd1 yd1Var5, yd1 yd1Var6, yd1 yd1Var7, yd1 yd1Var8, yd1 yd1Var9) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
        this.d = yd1Var2;
        this.e = yd1Var3;
        this.f = yd1Var4;
        this.g = yd1Var5;
        this.h = yd1Var6;
        this.i = yd1Var7;
        this.j = yd1Var8;
        this.k = yd1Var9;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return tc.d((wh0) this.a.a, (Context) this.b.a, (ct) this.c.get(), (ct) this.d.get(), (ct) this.e.get(), (ct) this.f.get(), (rd0) this.g.get(), (bd4) this.h.get(), (bd4) this.i.get(), (nj1) this.j.get(), (Extension.Registry) this.k.get());
    }
}
