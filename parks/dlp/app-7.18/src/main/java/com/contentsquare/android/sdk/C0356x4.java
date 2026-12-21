package com.contentsquare.android.sdk;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0356x4 extends Lambda implements Function1<View, C0338v4.a> {
    public final /* synthetic */ C0338v4 a;
    public final /* synthetic */ RecyclerView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0356x4(C0338v4 c0338v4, RecyclerView recyclerView) {
        super(1);
        this.a = c0338v4;
        this.b = recyclerView;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        view.getLocationOnScreen(this.a.h);
        int childAdapterPosition = this.b.getChildAdapterPosition(view);
        int[] iArr = this.a.h;
        int i = iArr[0];
        return new C0338v4.a(view, childAdapterPosition, new Rect(i, iArr[1], view.getWidth() + i, view.getHeight() + this.a.h[1]));
    }
}
