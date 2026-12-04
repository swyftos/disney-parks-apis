package com.contentsquare.android.sdk;

import android.graphics.Paint;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0278s4 {

    @NotNull
    public final K4 a;

    @NotNull
    public final ArrayList b;
    public int c;

    @NotNull
    public final Paint d;

    public C0278s4() {
        K4 k4 = new K4();
        Intrinsics.checkNotNullParameter(k4, "reusableBitmapProvider");
        this.a = k4;
        this.b = new ArrayList();
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        this.d = paint;
    }
}
