package com.snap.camerakit.internal;

import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class px5 implements pq2 {
    public final /* synthetic */ ViewGroup a;

    public px5(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((bd4) obj, "it");
        ViewGroup viewGroup = this.a;
        vc0.k(viewGroup, "$this$attaches");
        return new e75(viewGroup, true);
    }
}
