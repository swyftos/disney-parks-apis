package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w10 implements pq2 {
    public final /* synthetic */ em0 a;
    public final /* synthetic */ com.snap.camerakit.c.a b;
    public final /* synthetic */ com.snap.camerakit.c.a.b c;
    public final /* synthetic */ Consumer d;
    public final /* synthetic */ com.snap.camerakit.c.a.c e;

    public w10(em0 em0Var, com.snap.camerakit.c.a aVar, com.snap.camerakit.c.a.b bVar, Consumer consumer, com.snap.camerakit.c.a.c cVar) {
        this.a = em0Var;
        this.b = aVar;
        this.c = bVar;
        this.d = consumer;
        this.e = cVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ur0 ur0Var = (ur0) obj;
        vc0.j(ur0Var, "optionalPrompt");
        com.snap.camerakit.c.a.a aVar = (com.snap.camerakit.c.a.a) ur0Var.e();
        return (aVar != null ? k93.a(new vg(this.b, aVar, this.c, this.d), null) : lt5.a.q(new ir(this.d, this.e))).R(this.a.e.k);
    }
}
