package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lp2 extends ec2 implements hc {
    public final /* synthetic */ long b;
    public final /* synthetic */ hc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp2(long j, hc hcVar) {
        super(0);
        this.b = j;
        this.c = hcVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return Long.valueOf((long) (Math.min(1.0f, Math.max(0.001f, ((Number) this.c.a()).floatValue())) * this.b));
    }
}
