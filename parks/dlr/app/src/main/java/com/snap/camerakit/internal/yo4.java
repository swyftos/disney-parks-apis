package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yo4 extends ec2 implements hc {
    public final /* synthetic */ u26 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(u26 u26Var) {
        super(0);
        this.b = u26Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ((nj1) ((wg0) this.b).j.get()).b ? LensesComponent.Preferences.Noop.INSTANCE : new th5((zh0) ((wg0) this.b).J0.get(), ki1.a((nj1) ((wg0) this.b).j.get(), new gc0[0]));
    }
}
