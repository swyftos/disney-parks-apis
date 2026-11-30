package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gw2 implements mo2 {
    public final /* synthetic */ ao0 a;
    public final /* synthetic */ Consumer b;

    public gw2(ao0 ao0Var, Consumer consumer) {
        this.a = ao0Var;
        this.b = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        ue3 ue3Var = (ue3) obj;
        vc0.j(ue3Var, "result");
        if (!(ue3Var instanceof ka2 ? true : ue3Var instanceof jk2)) {
            this.b.accept(Boolean.FALSE);
            return;
        }
        this.a.o.a();
        this.a.k.b().accept(new hr(0, 0, "DefaultLensProcessor", 11));
        this.b.accept(Boolean.TRUE);
    }
}
