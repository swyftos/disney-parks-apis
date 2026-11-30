package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bf0 implements mo2 {
    public final /* synthetic */ Consumer a;
    public final /* synthetic */ ek0.b.a b;

    public bf0(ek0.b.a aVar, Consumer consumer) {
        this.a = consumer;
        this.b = aVar;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        u92 u92Var;
        ur0 ur0Var = (ur0) obj;
        vc0.j(ur0Var, "optionalController");
        ek0.b.a.a aVar = (ek0.b.a.a) ur0Var.e();
        if (aVar != null) {
            this.a.accept(new ek0.b.c.c.a(this.b, aVar));
            u92Var = u92.a;
        } else {
            u92Var = null;
        }
        if (u92Var == null) {
            this.a.accept(new ek0.b.c.c.b(this.b));
        }
    }
}
