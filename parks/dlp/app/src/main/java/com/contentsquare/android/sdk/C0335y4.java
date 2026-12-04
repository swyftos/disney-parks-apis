package com.contentsquare.android.sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.y4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0335y4 extends Lambda implements Function1<C0308v4.a, Boolean> {
    public final /* synthetic */ C0308v4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0335y4(C0308v4 c0308v4) {
        super(1);
        this.a = c0308v4;
    }

    public final Object invoke(Object obj) {
        C0308v4.a aVar = (C0308v4.a) obj;
        Intrinsics.checkNotNullParameter(aVar, "itemView");
        return Boolean.valueOf(this.a.f.contains(Integer.valueOf(aVar.b)));
    }
}
