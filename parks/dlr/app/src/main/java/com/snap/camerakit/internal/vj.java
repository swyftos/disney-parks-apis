package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vj implements Iterable, y12 {
    public final /* synthetic */ pz5 a;

    public vj(pz5 pz5Var) {
        this.a = pz5Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new jp5(this.a);
    }
}
