package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class or3 extends vo4 {
    public final Runnable a;

    public or3(Runnable runnable) {
        this.a = runnable;
    }

    @Override // com.snap.camerakit.internal.vo4
    public final gc0 a(ms1 ms1Var, tm2 tm2Var) {
        gc0 gc0VarC = ms1Var.c(new j24(this.a, tm2Var));
        vc0.i(gc0VarC, "actualWorker.schedule(On…tion, actionCompletable))");
        return gc0VarC;
    }
}
