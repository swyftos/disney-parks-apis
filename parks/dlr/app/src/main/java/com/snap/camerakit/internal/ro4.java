package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ro4 implements pq2 {
    public static final ro4 a = new ro4();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        hg5 hg5Var = (hg5) obj;
        vc0.j(hg5Var, "lifecycle");
        if (!(hg5Var instanceof hw4)) {
            return lt5.a;
        }
        hw4 hw4Var = (hw4) hg5Var;
        return bd4.j0(new ug(hw4Var.b(), hw4Var.c()));
    }
}
