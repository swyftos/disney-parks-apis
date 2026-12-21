package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0134b extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Function3<Integer, Integer, Long, Unit> a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ AbstractC0154d<View> e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0134b(Function3<? super Integer, ? super Integer, ? super Long, Unit> function3, int i, int i2, long j, AbstractC0154d<View> abstractC0154d, int i3, int i4) {
        super(0);
        this.a = function3;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = abstractC0154d;
        this.f = i3;
        this.g = i4;
    }

    public final Object invoke() {
        this.a.invoke(Integer.valueOf(this.b), Integer.valueOf(this.c), Long.valueOf(this.d));
        AbstractC0154d<View> abstractC0154d = this.e;
        abstractC0154d.b = this.f;
        abstractC0154d.c = this.g;
        abstractC0154d.d = 0L;
        return Unit.INSTANCE;
    }
}
