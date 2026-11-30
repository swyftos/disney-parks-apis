package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n06 implements pq2 {
    public final /* synthetic */ l61 a;
    public final /* synthetic */ a51 b;

    public n06(a51 a51Var, l61 l61Var) {
        this.a = l61Var;
        this.b = a51Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ks0 ks0Var = (ks0) obj;
        vc0.j(ks0Var, "it");
        return new y56(ks0Var, Long.valueOf(this.a.i.a(TimeUnit.MILLISECONDS) - this.b.a));
    }
}
