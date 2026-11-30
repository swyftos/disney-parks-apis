package com.snap.camerakit.internal;

import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d84 implements Callable {
    public final /* synthetic */ sv0 a;
    public final /* synthetic */ st1 b;

    public d84(sv0 sv0Var, st1 st1Var) {
        this.a = sv0Var;
        this.b = st1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Set set;
        a75 a75Var = this.a.e;
        String str = this.b.a.a;
        synchronized (a75Var) {
            vc0.j(str, "key");
            set = (Set) a75Var.a.remove(str);
        }
        return set == null ? d30.a : set;
    }
}
