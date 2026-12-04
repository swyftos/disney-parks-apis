package com.urbanairship.android.layout.gestures;

import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
final class RightRegion extends TrapezoidalRegion {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightRegion(RectF rectF) {
        super(rectF);
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Path path = new Path();
        path.moveTo(rectF.right, rectF.top);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.right - getWidth(), rectF.bottom - getHeight());
        path.lineTo(rectF.right - getWidth(), rectF.top + getHeight());
        path.close();
        setPath(path, toRegion(path));
    }
}
