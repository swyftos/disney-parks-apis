package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0114c extends Lambda implements Function1<View, Unit> {
    public final /* synthetic */ AbstractC0124d<View> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0114c(AbstractC0124d<View> abstractC0124d) {
        super(1);
        this.a = abstractC0124d;
    }

    public final Object invoke(Object obj) {
        Intrinsics.checkNotNullParameter((View) obj, "$this$forView");
        AbstractC0124d<View> abstractC0124d = this.a;
        Function3<? super Integer, ? super Integer, ? super Long, Unit> function3 = abstractC0124d.f;
        if (function3 == null) {
            return null;
        }
        if (abstractC0124d.d == 0) {
            abstractC0124d.d = System.currentTimeMillis();
        }
        int iA = abstractC0124d.a();
        int iB = abstractC0124d.b();
        int i = iA - abstractC0124d.b;
        int i2 = iB - abstractC0124d.c;
        if (i != 0 || i2 != 0) {
            abstractC0124d.a.run(new C0104b(function3, i, i2, System.currentTimeMillis() - abstractC0124d.d, abstractC0124d, iA, iB));
        }
        return Unit.INSTANCE;
    }
}
