package androidx.core.animation;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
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
