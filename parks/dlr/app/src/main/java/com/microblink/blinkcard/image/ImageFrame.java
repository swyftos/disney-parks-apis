package com.microblink.blinkcard.image;

import android.graphics.RectF;
import dg0.i6;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class ImageFrame implements i6 {
    public final InputImage a;
    public long b;
    public final long c;
    public final boolean d;

    private static native long nativeConstruct(long j, long j2, boolean z);

    private static native void nativeDestruct(long j);

    @Override // dg0.i6
    public final long a() {
        return this.b;
    }

    @Override // dg0.i6
    public final void b() {
        nativeDestruct(this.b);
    }

    @Override // dg0.i6
    public final void c() {
        throw new UnsupportedOperationException("Image frame should not be used in object pool.");
    }

    @Override // dg0.i6
    public final long d() {
        return this.c;
    }

    @Override // dg0.i6
    public final double e() {
        return -1.0d;
    }

    @Override // dg0.i6
    public final void f(RectF rectF) {
        throw new UnsupportedOperationException("ImageFrame's ROI is obtained from image object!");
    }

    @Override // dg0.i6
    public final void g(mf0.a aVar) {
        throw new UnsupportedOperationException("Orientation should be set to image object before creating Image frame");
    }

    @Override // dg0.i6
    public final boolean h(long j) {
        long jNativeConstruct = nativeConstruct(this.a.a, j, this.d);
        this.b = jNativeConstruct;
        return jNativeConstruct != 0;
    }
}
