package androidx.core.animation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class AccelerateInterpolator implements Interpolator {
    private final float mFactor = 1.0f;
    private final double mDoubleFactor = 2.0d;

    @Override // androidx.core.animation.Interpolator
    public float getInterpolation(float f) {
        return this.mFactor == 1.0f ? f * f : (float) Math.pow(f, this.mDoubleFactor);
    }
}
