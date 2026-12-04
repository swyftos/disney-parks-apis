package com.contentsquare.android.sdk;

import android.graphics.Rect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0294u0 extends Lambda implements Function1<Rect, String> {
    public final /* synthetic */ InterfaceC0153f8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0294u0(InterfaceC0153f8 interfaceC0153f8) {
        super(1);
        this.a = interfaceC0153f8;
    }

    public final Object invoke(Object obj) {
        Rect rect = (Rect) obj;
        Intrinsics.checkNotNullParameter(rect, "bounds");
        InterfaceC0153f8 interfaceC0153f8 = this.a;
        int i = rect.left;
        int i2 = rect.top;
        return interfaceC0153f8.a(i, i2, rect.right - i, rect.bottom - i2);
    }
}
