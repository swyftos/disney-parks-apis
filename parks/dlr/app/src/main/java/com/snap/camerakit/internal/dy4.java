package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dy4 extends ec2 implements hc {
    public final /* synthetic */ com.snap.camerakit.f b;
    public final /* synthetic */ com.snap.camerakit.f.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy4(com.snap.camerakit.f fVar, com.snap.camerakit.f.a aVar) {
        super(0);
        this.b = fVar;
        this.c = aVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.connectInput(this.c));
    }
}
