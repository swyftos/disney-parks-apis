package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ne2 implements Runnable {
    public final x42 a;

    public ne2(x42 x42Var) {
        this.a = x42Var;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        x42 x42VarA = this.a.a();
        try {
            a();
        } finally {
            this.a.b(x42VarA);
        }
    }
}
