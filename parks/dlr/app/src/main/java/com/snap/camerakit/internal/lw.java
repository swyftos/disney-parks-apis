package com.snap.camerakit.internal;

import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lw implements Callable {
    public final /* synthetic */ lh4 a;
    public final /* synthetic */ i06 b;

    public lw(lh4 lh4Var, i06 i06Var) {
        this.a = lh4Var;
        this.b = i06Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Set set;
        a75 a75Var = this.a.c;
        String strA = this.b.a();
        synchronized (a75Var) {
            vc0.j(strA, "key");
            set = (Set) a75Var.a.remove(strA);
        }
        return set == null ? d30.a : set;
    }
}
