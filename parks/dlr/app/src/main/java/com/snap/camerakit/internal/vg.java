package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vg extends ec2 implements hc {
    public final /* synthetic */ com.snap.camerakit.c.a b;
    public final /* synthetic */ com.snap.camerakit.c.a.a c;
    public final /* synthetic */ com.snap.camerakit.c.a.b d;
    public final /* synthetic */ Consumer e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg(com.snap.camerakit.c.a aVar, com.snap.camerakit.c.a.a aVar2, com.snap.camerakit.c.a.b bVar, Consumer consumer) {
        super(0);
        this.b = aVar;
        this.c = aVar2;
        this.d = bVar;
        this.e = consumer;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.a(this.c, this.d, this.e));
    }
}
