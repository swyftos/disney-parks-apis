package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ii implements mo2 {
    public final /* synthetic */ d85 a;
    public final /* synthetic */ ArrayList b;

    public ii(d85 d85Var, ArrayList arrayList) {
        this.a = d85Var;
        this.b = arrayList;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((gc0) obj, "it");
        fu0.a.e("EventAggregator", "Publishing [" + this.a.a + "] events: [" + this.b.size() + ']', new Object[0]);
    }
}
