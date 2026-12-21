package com.contentsquare.android.sdk;

import android.graphics.Rect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.z4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0374z4 extends Lambda implements Function1<C0338v4.a, Boolean> {
    public final /* synthetic */ Rect a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0374z4(Rect rect) {
        super(1);
        this.a = rect;
    }

    public final Object invoke(Object obj) {
        C0338v4.a aVar = (C0338v4.a) obj;
        Intrinsics.checkNotNullParameter(aVar, "itemView");
        return Boolean.valueOf(aVar.c.bottom <= this.a.bottom);
    }
}
