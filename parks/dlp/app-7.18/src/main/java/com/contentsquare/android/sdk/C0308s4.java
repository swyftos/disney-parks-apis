package com.contentsquare.android.sdk;

import android.graphics.Paint;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0308s4 {

    @NotNull
    public final K4 a;

    @NotNull
    public final ArrayList b;
    public int c;

    @NotNull
    public final Paint d;

    public C0308s4() {
        K4 k4 = new K4();
        Intrinsics.checkNotNullParameter(k4, "reusableBitmapProvider");
        this.a = k4;
        this.b = new ArrayList();
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        this.d = paint;
    }
}
