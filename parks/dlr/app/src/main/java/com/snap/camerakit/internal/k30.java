package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k30 implements mo2 {
    public final /* synthetic */ d85 a;

    public k30(d85 d85Var) {
        this.a = d85Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((gc0) obj, "it");
        fu0.a.e("EventAggregator", ej1.a(new StringBuilder("Subscribed to publish ["), this.a.a, "] events"), new Object[0]);
    }
}
