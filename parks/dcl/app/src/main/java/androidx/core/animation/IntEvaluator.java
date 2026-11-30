package androidx.core.animation;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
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
