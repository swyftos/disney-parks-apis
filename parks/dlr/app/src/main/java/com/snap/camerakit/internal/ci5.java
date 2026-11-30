package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ci5 extends ec2 implements hc {
    public final /* synthetic */ com.snap.camerakit.e b;
    public final /* synthetic */ com.snap.camerakit.e.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci5(com.snap.camerakit.e eVar, com.snap.camerakit.e.a aVar) {
        super(0);
        this.b = eVar;
        this.c = aVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.connectInput(this.c));
    }
}
