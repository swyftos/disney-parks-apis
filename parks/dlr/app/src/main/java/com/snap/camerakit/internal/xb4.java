package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xb4 extends ec2 implements hc {
    public final /* synthetic */ com.snap.camerakit.d b;
    public final /* synthetic */ com.snap.camerakit.d.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb4(com.snap.camerakit.d dVar, com.snap.camerakit.d.a aVar) {
        super(0);
        this.b = dVar;
        this.c = aVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.connectInput(this.c));
    }
}
