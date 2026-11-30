package com.snap.camerakit.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ga4 implements lg5 {
    public final fv3 a;
    public final hx b;
    public final fv3 c;
    public final Object d;

    public ga4(gb2 gb2Var, nu3 nu3Var) {
        rb0 rb0Var = rb0.b;
        iw0 iw0Var = iw0.b;
        z51 z51Var = z51.b;
        zf1 zf1Var = zf1.b;
        vc0.j(gb2Var, "lensCore");
        this.a = iw0Var;
        this.b = z51Var;
        this.c = zf1Var;
        this.d = w24.a(zy4.PUBLICATION, new pz3(gb2Var, this, rb0Var, nu3Var));
    }

    public final Bitmap a(Bitmap bitmap, o00 o00Var, vz2 vz2Var) {
        Matrix matrix;
        int i = o00Var.e;
        int i2 = o00Var.f;
        int i3 = vz2Var.a;
        if (i3 == i && vz2Var.b == i2) {
            matrix = null;
        } else {
            matrix = (Matrix) this.c.a(Float.valueOf(i3 / i), Float.valueOf(vz2Var.b / i2));
        }
        Matrix matrix2 = matrix;
        int i4 = o00Var.a;
        int i5 = o00Var.b;
        int i6 = o00Var.e;
        int i7 = o00Var.f;
        vc0.j(bitmap, "source");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i4, i5, i6, i7, matrix2, true);
        vc0.i(bitmapCreateBitmap, "createBitmap(source, x, …, height, matrix, filter)");
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.lg5
    public final b03 a() {
        return (b03) this.d.getValue();
    }
}
