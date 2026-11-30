package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hi0 {
    public final o31 a;
    public bt3 b;
    public final e3 c;
    public boolean d = false;

    public hi0(o31 o31Var, bt3 bt3Var, e3 e3Var) {
        this.a = o31Var;
        this.b = bt3Var;
        this.c = e3Var;
    }

    public static void a(hi0 hi0Var, bt3 bt3Var) {
        hi0Var.b = bt3Var;
        if (bt3Var == bt3.READY || bt3Var == bt3.TRANSIENT_FAILURE) {
            hi0Var.d = true;
        } else if (bt3Var == bt3.IDLE) {
            hi0Var.d = false;
        }
    }
}
