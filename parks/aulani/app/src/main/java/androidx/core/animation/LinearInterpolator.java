package androidx.core.animation;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class LinearInterpolator implements Interpolator {
    @Override // androidx.core.animation.Interpolator
    public float getInterpolation(float f) {
        return f;
    }

    public LinearInterpolator() {
    }

    public LinearInterpolator(Context context, AttributeSet attributeSet) {
    }
}
