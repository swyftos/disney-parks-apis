package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jb4 {
    public final tn4 a;
    public final y25 b;
    public bt3 c = bt3.CONNECTING;
    public xi4 d;
    public final /* synthetic */ io4 e;

    public jb4(io4 io4Var, tn4 tn4Var, c13 c13Var, b13 b13Var) {
        this.e = io4Var;
        this.a = tn4Var;
        this.d = b13Var;
        this.b = c13Var.b(new g14(this));
    }

    public final String toString() {
        return "Address = " + this.a + ", state = " + this.c + ", picker type: " + this.d.getClass() + ", lb: " + this.b;
    }
}
