package com.snap.camerakit.internal;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ba6 implements pq2 {
    public final /* synthetic */ em0 a;

    public ba6(em0 em0Var) {
        this.a = em0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        return (((Map) y56Var.a).isEmpty() || !((ur0) y56Var.b).d()) ? bd4.Y(500L, TimeUnit.MILLISECONDS, this.a.e.g) : bd4.j0(0L);
    }
}
