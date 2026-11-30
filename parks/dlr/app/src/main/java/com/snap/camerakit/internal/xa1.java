package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xa1 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final t70 f;
    public final t70 g;
    public int h;
    public int i;

    public xa1(t70 t70Var, t70 t70Var2, boolean z) throws z11 {
        this.g = t70Var;
        this.f = t70Var2;
        this.e = z;
        t70Var2.l(12);
        this.a = t70Var2.s();
        t70Var.l(12);
        this.i = t70Var.s();
        d36.b("first_chunk must be 1", t70Var.a() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        this.d = this.e ? this.f.t() : this.f.q();
        if (this.b == this.h) {
            this.c = this.g.s();
            t70 t70Var = this.g;
            t70Var.l(t70Var.b + 4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? this.g.s() - 1 : -1;
        }
        return true;
    }
}
