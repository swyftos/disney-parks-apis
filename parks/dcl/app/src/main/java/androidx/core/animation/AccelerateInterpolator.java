package androidx.core.animation;

/* JADX INFO: loaded from: classes.dex */
public class AccelerateInterpolator implements Interpolator {
    private final float mFactor = 1.0f;
    private final double mDoubleFactor = 2.0d;

    @Override // androidx.core.animation.Interpolator
    public float getInterpolation(float f) {
        return this.mFactor == 1.0f ? f * f : (float) Math.pow(f, this.mDoubleFactor);
    }
}
