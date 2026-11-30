package f4;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i implements v<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f12467a = new i();

    private i() {
    }

    public static i b() {
        return f12467a;
    }

    @Override // f4.v
    @SuppressLint({"AutoBoxing"})
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float evaluate(float f6, @SuppressLint({"AutoBoxing"}) Float f7, @SuppressLint({"AutoBoxing"}) Float f8) {
        float fFloatValue = f7.floatValue();
        return Float.valueOf(fFloatValue + (f6 * (f8.floatValue() - fFloatValue)));
    }
}
