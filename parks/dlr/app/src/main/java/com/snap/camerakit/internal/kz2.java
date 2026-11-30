package com.snap.camerakit.internal;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kz2 extends wj3 {
    public final ae2 a;
    public final LinkedHashSet b;

    public kz2(ae2 ae2Var, LinkedHashSet linkedHashSet) {
        this.a = ae2Var;
        this.b = linkedHashSet;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        this.a.b(new cp2(p1Var, this.b));
    }
}
