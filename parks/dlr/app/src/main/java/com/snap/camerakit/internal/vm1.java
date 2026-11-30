package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vm1 {
    public m63 b;
    public ct5 c;
    public fr4 d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final f54 a = new f54();
    public o21 j = new o21();

    public abstract long a(t70 t70Var);

    public void b(long j) {
        this.g = j;
    }

    public void c(boolean z) {
        if (z) {
            this.j = new o21();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    public abstract boolean d(t70 t70Var, long j, o21 o21Var);
}
