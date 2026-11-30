package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ob6 implements ImageProcessor.Input.Frame {
    public float b;
    public float c;
    public final float[] a = new float[16];
    public long d = -1;

    public final float a() {
        return this.c;
    }

    public final float[] b() {
        return this.a;
    }

    public final void c() {
        lr.a.a(this);
    }

    public final float d() {
        return this.b;
    }

    public final long getTimestamp() {
        return this.d;
    }
}
