package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pn2 extends t32 {
    @Override // com.snap.camerakit.internal.t32
    public final boolean a(vx2 vx2Var) {
        synchronized (vx2Var) {
            try {
                if (vx2Var.c != 0) {
                    return false;
                }
                vx2Var.c = -1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.t32
    public final void b(vx2 vx2Var) {
        synchronized (vx2Var) {
            vx2Var.c = 0;
        }
    }
}
