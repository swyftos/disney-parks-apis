package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wm4 extends ec2 implements hc {
    public final /* synthetic */ Class b;
    public final /* synthetic */ y95 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm4(Class cls, y95 y95Var) {
        super(0);
        this.b = cls;
        this.c = y95Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return "[" + this.b + "] does not fit expected key type: [" + this.c.b().a + ']';
    }
}
