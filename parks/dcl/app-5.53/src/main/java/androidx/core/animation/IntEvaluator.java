package androidx.core.animation;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class IntEvaluator implements TypeEvaluator<Integer> {
    private static final IntEvaluator sInstance = new IntEvaluator();

    public static IntEvaluator getInstance() {
        return sInstance;
    }

    private IntEvaluator() {
    }

    @Override // androidx.core.animation.TypeEvaluator
    @SuppressLint({"AutoBoxing"})
    public Integer evaluate(float f, @SuppressLint({"AutoBoxing"}) Integer num, @SuppressLint({"AutoBoxing"}) Integer num2) {
        int iIntValue = num.intValue();
        return Integer.valueOf((int) (iIntValue + (f * (num2.intValue() - iIntValue))));
    }
}
