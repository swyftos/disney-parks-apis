package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xd0 implements pq2 {
    public static final xd0 a = new xd0();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        hg5 hg5Var = (hg5) obj;
        vc0.j(hg5Var, "lifecycle");
        if (hg5Var instanceof hp3) {
            return bd4.j0(Boolean.TRUE);
        }
        return hg5Var instanceof hw4 ? bd4.j0(Boolean.FALSE) : dg4.a;
    }
}
