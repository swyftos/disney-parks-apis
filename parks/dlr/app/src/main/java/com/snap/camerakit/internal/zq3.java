package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zq3 implements Runnable {
    public final /* synthetic */ e85 a;

    public zq3(e85 e85Var) {
        this.a = e85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e85 e85Var;
        boolean z;
        synchronized (this.a) {
            try {
                e85Var = this.a;
                fy4 fy4Var = e85Var.d;
                fy4 fy4Var2 = fy4.DISCONNECTED;
                if (fy4Var != fy4Var2) {
                    e85Var.d = fy4Var2;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            e85Var.c.a.b(lg2.o.e("Keepalive failed. The connection is likely gone"));
        }
    }
}
