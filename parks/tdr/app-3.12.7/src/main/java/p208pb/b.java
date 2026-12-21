package p208pb;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: LookupTableInterpolator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f50258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f50259b;

    public b(float[] fArr) {
        this.f50258a = fArr;
        this.f50259b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f50258a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f50259b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float[] fArr2 = this.f50258a;
        float f13 = fArr2[iMin];
        return f13 + (f12 * (fArr2[iMin + 1] - f13));
    }
}
