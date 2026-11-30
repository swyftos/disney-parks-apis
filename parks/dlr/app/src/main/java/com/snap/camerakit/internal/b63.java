package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b63 extends ec2 implements hc {
    public final /* synthetic */ com.snap.camerakit.a b;
    public final /* synthetic */ com.snap.camerakit.a.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b63(com.snap.camerakit.a aVar, com.snap.camerakit.a.a aVar2) {
        super(0);
        this.b = aVar;
        this.c = aVar2;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.connectInput(this.c));
    }
}
