package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xq3 extends ec2 implements hc {
    public final /* synthetic */ com.snap.camerakit.h b;
    public final /* synthetic */ com.snap.camerakit.h.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq3(com.snap.camerakit.h hVar, com.snap.camerakit.h.a aVar) {
        super(0);
        this.b = hVar;
        this.c = aVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.connectInput(this.c));
    }
}
