package com.snap.camerakit.internal;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rb0 extends ec2 implements hi4 {
    public static final rb0 b = new rb0();

    public rb0() {
        super(3);
    }

    @Override // com.snap.camerakit.internal.hi4
    public final Object b(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        Bitmap.Config config = (Bitmap.Config) obj3;
        vc0.j(config, "config");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, config);
        vc0.i(bitmapCreateBitmap, "createBitmap(width, height, config)");
        return bitmapCreateBitmap;
    }
}
