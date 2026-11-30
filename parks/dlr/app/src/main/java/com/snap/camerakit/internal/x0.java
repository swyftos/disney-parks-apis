package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x0 {
    public final pa3 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final boolean g;
    public final long h;
    public int i;
    public boolean j;

    public x0() {
        this(new pa3(), 50000, 50000, 2500, 5000, false);
    }

    public static void a(int i, int i2, String str, String str2) {
        t44.a(str + " cannot be less than " + str2, i >= i2);
    }

    public final void b(boolean z) {
        int i = this.f;
        if (i == -1) {
            i = 13107200;
        }
        this.i = i;
        this.j = false;
        if (z) {
            pa3 pa3Var = this.a;
            synchronized (pa3Var) {
                pa3Var.b(0);
            }
        }
    }

    public x0(pa3 pa3Var, int i, int i2, int i3, int i4, boolean z) {
        a(i3, 0, "bufferForPlaybackMs", "0");
        a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = pa3Var;
        this.b = up3.e(i);
        this.c = up3.e(i2);
        this.d = up3.e(i3);
        this.e = up3.e(i4);
        this.f = -1;
        this.i = 13107200;
        this.g = z;
        this.h = up3.e(0);
    }
}
