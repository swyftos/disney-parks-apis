package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cj3 implements r9 {
    public final n40 a;

    public cj3(n40 n40Var) {
        this.a = n40Var;
    }

    @Override // com.snap.camerakit.internal.r9
    public final Iterator iterator() {
        return new b83(this);
    }
}
