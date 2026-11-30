package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uq3 implements Runnable {
    public final /* synthetic */ p71 a;
    public final /* synthetic */ zh5 b;
    public final /* synthetic */ z75 c;

    public uq3(z75 z75Var, p71 p71Var, zh5 zh5Var) {
        this.c = z75Var;
        this.a = p71Var;
        this.b = zh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.a) {
            try {
                p71 p71Var = this.a;
                if (p71Var.c) {
                    return;
                }
                p71Var.c = true;
                this.c.b.b.execute(new gg3(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
