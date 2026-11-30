package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hk4 implements mo2 {
    public final /* synthetic */ Set a;

    public hk4(Set set) {
        this.a = set;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        k1 k1Var = (k1) obj;
        vc0.j(k1Var, "it");
        Iterator it = bu5.a(this.a, k1Var).iterator();
        while (it.hasNext()) {
            ((gc0) it.next()).c();
        }
    }
}
