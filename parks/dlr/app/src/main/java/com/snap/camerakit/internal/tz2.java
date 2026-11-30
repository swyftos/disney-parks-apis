package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tz2 extends ec2 implements hc {
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz2(sc2 sc2Var) {
        super(0);
        this.b = sc2Var;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return Long.valueOf(((Number) this.b.getValue()).longValue());
    }
}
