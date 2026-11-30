package com.snap.camerakit.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iw0 extends ec2 implements fv3 {
    public static final iw0 b = new iw0();

    public iw0() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        Matrix matrix = (Matrix) obj2;
        vc0.j(bitmap, "source");
        vc0.j(matrix, "matrix");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        vc0.i(bitmapCreateBitmap, "createBitmap(source, 0, …ce.height, matrix, false)");
        return bitmapCreateBitmap;
    }
}
