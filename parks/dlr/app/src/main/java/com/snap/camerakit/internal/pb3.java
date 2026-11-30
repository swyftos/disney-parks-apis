package com.snap.camerakit.internal;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pb3 implements pq2 {
    public final /* synthetic */ fk1 a;

    public pb3(fk1 fk1Var) {
        this.a = fk1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        vc0.j(viewGroup, "parentViewGroup");
        return !(viewGroup instanceof FrameLayout) ? bd4.j0(Boolean.FALSE) : this.a.q0(r13.a);
    }
}
