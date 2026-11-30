package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wg3 extends ec2 implements hc {
    public final /* synthetic */ zq5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg3(zq5 zq5Var) {
        super(0);
        this.b = zq5Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return (Consumer) this.b.b.get();
    }
}
