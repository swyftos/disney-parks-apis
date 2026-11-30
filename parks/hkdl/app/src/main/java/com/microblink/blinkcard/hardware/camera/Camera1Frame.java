package com.microblink.blinkcard.hardware.camera;

import android.graphics.RectF;
import xg0.b1;
import xg0.e2;
import xg0.g6;
import xg0.m2;
import zg0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class Camera1Frame extends m2 {
    public e2 j;
    public double k;
    public g6 l;

    public Camera1Frame(int i, int i2, int i3, e2 e2Var, g6 g6Var) {
        super(i, i2, i3);
        this.k = -1.0d;
        this.l = g6Var;
        this.j = e2Var;
    }

    private static native long initializeNativeCamera1Frame(long j, int i, int i2, byte[] bArr, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4);

    private static native double nativeGetCamera1FrameQuality(long j);

    private static native void terminateNativeCamera1Frame(long j);

    private static native void updateNativeCamera1Frame(long j, int i, int i2, byte[] bArr, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4);

    @Override // xg0.h6
    public final void b() {
        e2 e2Var = this.j;
        if (e2Var != null) {
            b1 b1Var = e2Var.a;
            synchronized (b1Var) {
                try {
                    e.k(this, "Finalizing frame ID: {}", Long.valueOf(this.i));
                    g6 g6Var = this.l;
                    if (g6Var != null) {
                        g6Var.z(this);
                    }
                    this.f = null;
                    this.h = null;
                    int i = b1Var.d;
                    if (i < b1Var.a) {
                        int i2 = i + 1;
                        b1Var.d = i2;
                        b1Var.c[i2] = this;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // xg0.m2, xg0.h6
    public final void c() {
        this.f = null;
        this.h = null;
        this.k = -1.0d;
    }

    @Override // xg0.h6
    public final double e() {
        if (this.k < 0.0d) {
            long j = this.g;
            if (j == 0) {
                throw new IllegalStateException("Prior calling getFrameQuality make sure you have initialized native part of frame");
            }
            this.k = nativeGetCamera1FrameQuality(j);
        }
        return this.k;
    }

    @Override // xg0.h6
    public final boolean h(long j) {
        long j2 = this.g;
        if (j2 != 0) {
            int i = this.b;
            int i2 = this.c;
            byte[] bArr = this.a;
            boolean z = this.d;
            boolean z2 = this.e;
            int iIntValue = this.h.intValue();
            RectF rectF = this.f;
            updateNativeCamera1Frame(j2, i, i2, bArr, z, z2, iIntValue, rectF.left, rectF.top, rectF.width(), this.f.height());
            return true;
        }
        int i3 = this.b;
        int i4 = this.c;
        byte[] bArr2 = this.a;
        boolean z3 = this.d;
        boolean z4 = this.e;
        int iIntValue2 = this.h.intValue();
        RectF rectF2 = this.f;
        long jInitializeNativeCamera1Frame = initializeNativeCamera1Frame(j, i3, i4, bArr2, z3, z4, iIntValue2, rectF2.left, rectF2.top, rectF2.width(), this.f.height());
        this.g = jInitializeNativeCamera1Frame;
        return jInitializeNativeCamera1Frame != 0;
    }

    public final void i() {
        e.k(this, "Disposing frame ID: {}", Long.valueOf(this.i));
        this.a = null;
        this.f = null;
        this.h = null;
        terminateNativeCamera1Frame(this.g);
        this.g = 0L;
        this.l = null;
        this.j = null;
    }
}
