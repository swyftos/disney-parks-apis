package com.contentsquare.android.sdk;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class V7 extends Lambda implements Function2<View, G2, Unit> {
    public final /* synthetic */ List<G2> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V7(ArrayList arrayList) {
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
