package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t8 implements Runnable {
    public final xi a;
    public final /* synthetic */ jo0 b;

    public t8(jo0 jo0Var, xi xiVar) {
        this.b = jo0Var;
        this.a = xiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xi xiVar = this.a;
        lu luVar = xiVar.b;
        gc0 gc0VarL = this.b.l(xiVar);
        luVar.getClass();
        d04.a((AtomicReference) luVar, gc0VarL);
    }
}
