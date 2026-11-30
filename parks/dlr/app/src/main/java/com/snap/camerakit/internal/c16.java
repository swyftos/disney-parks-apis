package com.snap.camerakit.internal;

import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c16 implements pq2 {
    public final /* synthetic */ va6 a;

    public c16(va6 va6Var) {
        this.a = va6Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        vc0.j(viewGroup, "viewParent");
        e34 e34VarB = this.a.b(viewGroup);
        this.a.getClass();
        return e34VarB;
    }
}
