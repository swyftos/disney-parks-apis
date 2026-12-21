package com.contentsquare.android.sdk;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final /* synthetic */ class C0309s5 extends AdaptedFunctionReference implements Function1<View, Unit> {
    public C0309s5(ArrayList arrayList) {
        super(1, arrayList, List.class, "add", "add(Ljava/lang/Object;)Z", 8);
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "p0");
        ((List) ((AdaptedFunctionReference) this).receiver).add(view);
        return Unit.INSTANCE;
    }
}
