package com.contentsquare.android.sdk;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class U7 extends Lambda implements Function2<View, G2, Unit> {
    public final /* synthetic */ List<G2> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U7(ArrayList arrayList) {
        super(2);
        this.a = arrayList;
    }

    public final Object invoke(Object obj, Object obj2) {
        G2 g2 = (G2) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(g2, "json");
        if (g2.h == G2.a.ANDROID_COMPOSE_VIEW) {
            this.a.add(g2);
        }
        return Unit.INSTANCE;
    }
}
