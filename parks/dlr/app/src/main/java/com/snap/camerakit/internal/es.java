package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class es implements pq2 {
    public final /* synthetic */ int a;

    public es(int i) {
        this.a = i;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        View viewFindViewById;
        View view = (View) obj;
        vc0.j(view, "parent");
        try {
            viewFindViewById = view.findViewById(this.a);
        } catch (Exception unused) {
            viewFindViewById = null;
        }
        g42 g42VarJ0 = viewFindViewById != null ? bd4.j0(viewFindViewById) : null;
        return g42VarJ0 == null ? lt5.a : g42VarJ0;
    }
}
