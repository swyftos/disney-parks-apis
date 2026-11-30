package androidx.core.animation;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
public final class FloatEvaluator implements TypeEvaluator<Float> {
    private static final FloatEvaluator sInstance = new FloatEvaluator();

    public static FloatEvaluator getInstance() {
        return sInstance;
    }

    private FloatEvaluator() {
    }

    @Override // androidx.core.animation.TypeEvaluator
    @SuppressLint({"AutoBoxing"})
    public Float evaluate(float f, @SuppressLint({"AutoBoxing"}) Float f2, @SuppressLint({"AutoBoxing"}) Float f3) {
        float fFloatValue = f2.floatValue();
        return Float.valueOf(fFloatValue + (f * (f3.floatValue() - fFloatValue)));
    }
}
