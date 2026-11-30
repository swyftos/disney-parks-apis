package com.snap.camerakit.internal;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class il extends wo4 {
    public final pq2 c;
    public final int d;

    public il(ae2 ae2Var, pq2 pq2Var) {
        super(ae2Var);
        this.c = pq2Var;
        this.d = IntCompanionObject.MAX_VALUE;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        this.b.u(new wa(ku3Var, this.c, this.d));
    }
}
