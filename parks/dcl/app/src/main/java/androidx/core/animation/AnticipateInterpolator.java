package androidx.core.animation;

/* JADX INFO: loaded from: classes.dex */
public class AnticipateInterpolator implements Interpolator {
    private final float mTension = 2.0f;

    @Override // androidx.core.animation.Interpolator
    public float getInterpolation(float f) {
        float f2 = this.mTension;
        return f * f * (((1.0f + f2) * f) - f2);
    }
}
