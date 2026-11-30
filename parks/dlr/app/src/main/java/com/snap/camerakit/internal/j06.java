package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j06 implements pq2 {
    public final /* synthetic */ a5 a;

    public j06(a5 a5Var) {
        this.a = a5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        hw4 hw4Var = (hw4) obj;
        vc0.j(hw4Var, "event");
        return hw4Var instanceof mm4 ? bd4.j0(0L) : bd4.Y(200L, TimeUnit.MILLISECONDS, this.a.g);
    }
}
