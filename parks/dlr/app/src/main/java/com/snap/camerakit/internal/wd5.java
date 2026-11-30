package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wd5 implements pq2 {
    public final /* synthetic */ uk4 a;
    public final /* synthetic */ boolean b;

    public wd5(uk4 uk4Var, boolean z) {
        this.a = uk4Var;
        this.b = z;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "touchSupportedTurnOn");
        return !set.isEmpty() ? new ry5(new hz(this.a, set, this.b)) : mo5.a;
    }
}
