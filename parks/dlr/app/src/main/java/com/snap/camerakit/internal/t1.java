package com.snap.camerakit.internal;

import android.graphics.Rect;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t1 extends ec2 implements j25 {
    public static final t1 b = new t1();

    public t1() {
        super(4);
    }

    @Override // com.snap.camerakit.internal.j25
    public final Object e(Object obj, Integer num, Integer num2, Integer num3) {
        return new Rect(((Number) obj).intValue(), num.intValue(), num2.intValue(), num3.intValue());
    }
}
