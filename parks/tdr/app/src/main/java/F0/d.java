package F0;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: LookupTableInterpolator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f877b;

    protected d(float[] fArr) {
        this.f876a = fArr;
        this.f877b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f5) {
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f876a;
        int iMin = Math.min((int) ((fArr.length - 1) * f5), fArr.length - 2);
        float f6 = this.f877b;
        float f7 = (f5 - (iMin * f6)) / f6;
        float[] fArr2 = this.f876a;
        float f8 = fArr2[iMin];
        return f8 + (f7 * (fArr2[iMin + 1] - f8));
    }
}
