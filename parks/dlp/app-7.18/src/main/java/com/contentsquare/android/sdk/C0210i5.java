package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0210i5 extends Lambda implements Function1<G2, Unit> {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0230k5 b;
    public final /* synthetic */ Bitmap c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0210i5(int i, C0230k5 c0230k5, Bitmap bitmap) {
        super(1);
        this.a = i;
        this.b = c0230k5;
        this.c = bitmap;
    }

    public final Object invoke(Object obj) throws JSONException {
        G2 g2 = (G2) obj;
        Intrinsics.checkNotNullParameter(g2, "jsonView");
        int i = g2.f.getInt("y");
        if (i > this.a) {
            g2.f.remove("bmp");
        } else if (g2.f.getInt("height") + i > this.a) {
            int i2 = g2.f.getInt("x");
            Rect rect = new Rect(i2, i, g2.f.getInt("width") + i2, this.a);
            g2.f.put("height", rect.height());
            g2.f.put("bmp", C0230k5.a(this.b, rect, this.c));
        }
        return Unit.INSTANCE;
    }
}
