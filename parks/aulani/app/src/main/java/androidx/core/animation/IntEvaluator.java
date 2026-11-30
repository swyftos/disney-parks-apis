package androidx.core.animation;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class IntEvaluator implements TypeEvaluator<Integer> {
    private static final IntEvaluator sInstance = new IntEvaluator();

    public static IntEvaluator getInstance() {
        return sInstance;
    }

    private IntEvaluator() {
    }

    @Override // androidx.core.animation.TypeEvaluator
    public Integer evaluate(float f, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        return Integer.valueOf((int) (iIntValue + (f * (num2.intValue() - iIntValue))));
    }
}
