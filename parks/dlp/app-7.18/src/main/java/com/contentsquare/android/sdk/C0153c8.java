package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0153c8 extends Lambda implements Function2<View, G2, Unit> {
    public final /* synthetic */ AbstractC0161d6.e a;
    public final /* synthetic */ Ref.ObjectRef<G2> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0153c8(AbstractC0161d6.e eVar, Ref.ObjectRef<G2> objectRef) {
        super(2);
        this.a = eVar;
        this.b = objectRef;
    }

    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        G2 g2 = (G2) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(g2, "json");
        if (Intrinsics.areEqual(view.getParent(), this.a.f.a())) {
            this.b.element = g2;
        }
        return Unit.INSTANCE;
    }
}
