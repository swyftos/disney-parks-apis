package j4;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class l implements v<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f17156a = new l();

    private l() {
    }

    public static l b() {
        return f17156a;
    }

    @Override // j4.v
    @SuppressLint({"AutoBoxing"})
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer evaluate(float f6, @SuppressLint({"AutoBoxing"}) Integer num, @SuppressLint({"AutoBoxing"}) Integer num2) {
        int iIntValue = num.intValue();
        return Integer.valueOf((int) (iIntValue + (f6 * (num2.intValue() - iIntValue))));
    }
}
