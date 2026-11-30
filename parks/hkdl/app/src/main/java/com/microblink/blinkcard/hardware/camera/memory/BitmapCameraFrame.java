package com.microblink.blinkcard.hardware.camera.memory;

import android.graphics.Bitmap;
import android.graphics.RectF;
import gg0.a;
import xg0.h6;
import xg0.l2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class BitmapCameraFrame implements h6 {
    public Bitmap a;
    public long b;
    public RectF c;
    public final long d;
    public final boolean e;
    public a f = a.ORIENTATION_LANDSCAPE_RIGHT;

    public BitmapCameraFrame(Bitmap bitmap, long j, boolean z) {
        if (bitmap == null) {
            throw new NullPointerException("Cannot use null bitmap!");
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            this.a = bitmap;
        } else {
            Bitmap bitmapCopy = bitmap.copy(config2, false);
            this.a = bitmapCopy;
            if (bitmapCopy == null) {
                throw new UnsupportedOperationException("Provided bitmap is not in ARGB_8888 config, and automatic conversion into the ARGB_8888 is not supported by the device!");
            }
        }
        this.d = j;
        this.e = z;
    }

    private static native long initializeNativeBitmapFrame(long j, Bitmap bitmap, int i, float f, float f2, float f3, float f4, boolean z);

    private static native void terminateNativeBitmapFrame(long j);

    private static native void updateNativeBitmapFrame(long j, Bitmap bitmap, int i, float f, float f2, float f3, float f4, boolean z);

    @Override // xg0.h6
    public final long a() {
        return this.b;
    }

    @Override // xg0.h6
    public final void b() {
        terminateNativeBitmapFrame(this.b);
        this.b = 0L;
        this.a = null;
    }

    @Override // xg0.h6
    public final void c() {
    }

    @Override // xg0.h6
    public final long d() {
        return this.d;
    }

    @Override // xg0.h6
    public final double e() {
        return -1.0d;
    }

    @Override // xg0.h6
    public final void f(a aVar) {
        this.f = aVar;
    }

    @Override // xg0.h6
    public final void g(RectF rectF) {
        this.c = rectF;
        l2.c(rectF);
    }

    @Override // xg0.h6
    public final boolean h(long j) {
        long j2 = this.b;
        if (j2 != 0) {
            Bitmap bitmap = this.a;
            int iIntValue = this.f.intValue();
            RectF rectF = this.c;
            updateNativeBitmapFrame(j2, bitmap, iIntValue, rectF.left, rectF.top, rectF.width(), this.c.height(), this.e);
        } else {
            Bitmap bitmap2 = this.a;
            int iIntValue2 = this.f.intValue();
            RectF rectF2 = this.c;
            this.b = initializeNativeBitmapFrame(j, bitmap2, iIntValue2, rectF2.left, rectF2.top, rectF2.width(), this.c.height(), this.e);
        }
        return this.b != 0;
    }
}
