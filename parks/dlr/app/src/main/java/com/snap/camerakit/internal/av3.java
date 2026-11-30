package com.snap.camerakit.internal;

import java.io.IOException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class av3 {
    public final int b;
    public int c;
    public int d;
    public final fl3 e;
    public final /* synthetic */ bs4 g;
    public final ox3 a = new ox3();
    public boolean f = false;

    public av3(bs4 bs4Var, int i, int i2, fl3 fl3Var) {
        this.g = bs4Var;
        this.b = i;
        this.c = i2;
        this.e = fl3Var;
    }

    public final int a(int i) {
        if (i <= 0 || IntCompanionObject.MAX_VALUE - i >= this.c) {
            int i2 = this.c + i;
            this.c = i2;
            return i2;
        }
        throw new IllegalArgumentException("Window size overflow for stream: " + this.b);
    }

    public final void b(int i, ox3 ox3Var, boolean z) {
        do {
            int iMin = Math.min(i, this.g.b.g());
            int i2 = -iMin;
            this.g.d.a(i2);
            a(i2);
            try {
                boolean z2 = false;
                this.g.b.M0(ox3Var.b == ((long) iMin) && z, this.b, ox3Var, iMin);
                ax2 ax2Var = (ax2) this.e;
                synchronized (ax2Var.b) {
                    gt0.f("onStreamAllocated was not called, but it seems the stream is active", ax2Var.f);
                    int i3 = ax2Var.e;
                    int i4 = ax2Var.h;
                    boolean z3 = i3 < i4;
                    int i5 = i3 - iMin;
                    ax2Var.e = i5;
                    boolean z4 = i5 < i4;
                    if (!z3 && z4) {
                        z2 = true;
                    }
                }
                if (z2) {
                    ax2Var.g();
                }
                i -= iMin;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } while (i > 0);
    }

    public final void c(int i, ci4 ci4Var) {
        int iMin = Math.min(i, Math.min(this.c, this.g.d.c));
        int i2 = 0;
        while (true) {
            ox3 ox3Var = this.a;
            long j = ox3Var.b;
            if (j <= 0 || iMin <= 0) {
                return;
            }
            if (iMin >= j) {
                int i3 = (int) j;
                i2 += i3;
                b(i3, ox3Var, this.f);
            } else {
                i2 += iMin;
                b(iMin, ox3Var, false);
            }
            ci4Var.a++;
            iMin = Math.min(i - i2, Math.min(this.c, this.g.d.c));
        }
    }
}
