package X4;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: MatrixEvaluator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f13151a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f13152b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f13153c = new Matrix();

    public Matrix a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f13151a);
        matrix2.getValues(this.f13152b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f13152b;
            float f11 = fArr[i10];
            float f12 = this.f13151a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f13153c.setValues(this.f13152b);
        return this.f13153c;
    }
}
