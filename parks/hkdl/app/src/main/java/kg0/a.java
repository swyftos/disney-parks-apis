package kg0;

import android.graphics.Matrix;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class a {
    protected final Matrix a;

    protected a(float[] fArr) {
        Matrix matrix = new Matrix();
        this.a = matrix;
        matrix.setValues(fArr);
    }

    public final Matrix a() {
        return this.a;
    }
}
