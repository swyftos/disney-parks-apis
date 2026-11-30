package qf0;

import android.graphics.Matrix;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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
