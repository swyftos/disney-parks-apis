package androidx.camera.core;

import android.util.Rational;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class MeteringPoint {
    private float mNormalizedX;
    private float mNormalizedY;
    private float mSize;
    private Rational mSurfaceAspectRatio;

    MeteringPoint(float f6, float f7, float f8, Rational rational) {
        this.mNormalizedX = f6;
        this.mNormalizedY = f7;
        this.mSize = f8;
        this.mSurfaceAspectRatio = rational;
    }

    public float getSize() {
        return this.mSize;
    }

    public Rational getSurfaceAspectRatio() {
        return this.mSurfaceAspectRatio;
    }

    public float getX() {
        return this.mNormalizedX;
    }

    public float getY() {
        return this.mNormalizedY;
    }
}
