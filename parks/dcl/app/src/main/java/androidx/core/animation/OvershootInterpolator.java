package androidx.core.animation;

/* JADX INFO: loaded from: classes.dex */
public class OvershootInterpolator implements Interpolator {
    private final float mTension = 2.0f;

    @Override // androidx.core.animation.Interpolator
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        float f3 = this.mTension;
        return (f2 * f2 * (((f3 + 1.0f) * f2) + f3)) + 1.0f;
    }
}
