package com.urbanairship.android.layout.gestures;

import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
final class BottomRegion extends TrapezoidalRegion {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomRegion(RectF rectF) {
        super(rectF);
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Path path = new Path();
        path.moveTo(rectF.left, rectF.bottom);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.right - getWidth(), rectF.bottom - getHeight());
        path.lineTo(rectF.left + getWidth(), rectF.bottom - getHeight());
        path.close();
        setPath(path, toRegion(path));
    }
}
