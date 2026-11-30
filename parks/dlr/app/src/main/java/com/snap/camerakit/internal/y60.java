package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y60 implements zg1 {
    public final l22 a;
    public final y46 b;
    public final jc2 c;
    public final Consumer d;

    public y60(l22 l22Var, y46 y46Var, jc2 jc2Var, Consumer consumer) {
        this.a = l22Var;
        this.b = y46Var;
        this.c = jc2Var;
        this.d = consumer;
    }

    @Override // com.snap.camerakit.internal.zg1
    public final l45 a(bd4 bd4Var) {
        this.b.a = bd4Var;
        return this;
    }

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        wl wlVar = (wl) this.b.build();
        return new qw(this, (lx1) wlVar.b.get(), wlVar.a().r0().B0(), wlVar, (bd4) wlVar.d.get());
    }
}
