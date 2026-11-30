package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uw implements yd1 {
    public final pm0 a;

    public uw(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Set set = (Set) this.a.a;
        vc0.j(set, "resourceResolvers");
        return set;
    }
}
