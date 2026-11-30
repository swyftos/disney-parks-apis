package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fv1 extends u63 {
    public static final ox3 p = new ox3();
    public final rp3 h;
    public final String i;
    public final hc1 j;
    public final String k;
    public final kl1 l;
    public final db1 m;
    public final am1 n;
    public boolean o;

    public fv1(rp3 rp3Var, jg1 jg1Var, qg3 qg3Var, qk3 qk3Var, bs4 bs4Var, Object obj, int i, int i2, String str, String str2, hc1 hc1Var, fz5 fz5Var, v41 v41Var) {
        super(new vw(), hc1Var, fz5Var, jg1Var, v41Var, false);
        this.m = new db1(this);
        this.o = false;
        this.j = hc1Var;
        this.h = rp3Var;
        this.k = str;
        this.i = str2;
        this.n = qk3Var.u;
        String str3 = rp3Var.b;
        this.l = new kl1(this, i, hc1Var, obj, qg3Var, bs4Var, qk3Var, i2, v41Var);
    }

    public static void l(fv1 fv1Var, int i) {
        fv1Var.getClass();
        kl1 kl1Var = fv1Var.l;
        synchronized (kl1Var.b) {
            kl1Var.e += i;
        }
    }
}
