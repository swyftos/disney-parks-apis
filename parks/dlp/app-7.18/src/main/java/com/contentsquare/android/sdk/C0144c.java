package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0144c extends Lambda implements Function1<View, Unit> {
    public final /* synthetic */ AbstractC0154d<View> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0144c(AbstractC0154d<View> abstractC0154d) {
        super(1);
        this.a = abstractC0154d;
    }

    public final Object invoke(Object obj) {
        Intrinsics.checkNotNullParameter((View) obj, "$this$forView");
        AbstractC0154d<View> abstractC0154d = this.a;
        Function3<? super Integer, ? super Integer, ? super Long, Unit> function3 = abstractC0154d.f;
        if (function3 == null) {
            return null;
        }
        if (abstractC0154d.d == 0) {
            abstractC0154d.d = System.currentTimeMillis();
        }
        int iA = abstractC0154d.a();
        int iB = abstractC0154d.b();
        int i = iA - abstractC0154d.b;
        int i2 = iB - abstractC0154d.c;
        if (i != 0 || i2 != 0) {
            abstractC0154d.a.run(new C0134b(function3, i, i2, System.currentTimeMillis() - abstractC0154d.d, abstractC0154d, iA, iB));
        }
        return Unit.INSTANCE;
    }
}
