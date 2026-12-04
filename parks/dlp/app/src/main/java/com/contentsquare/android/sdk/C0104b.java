package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0104b extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Function3<Integer, Integer, Long, Unit> a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ AbstractC0124d<View> e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0104b(Function3<? super Integer, ? super Integer, ? super Long, Unit> function3, int i, int i2, long j, AbstractC0124d<View> abstractC0124d, int i3, int i4) {
        super(0);
        this.a = function3;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = abstractC0124d;
        this.f = i3;
        this.g = i4;
    }

    public final Object invoke() {
        this.a.invoke(Integer.valueOf(this.b), Integer.valueOf(this.c), Long.valueOf(this.d));
        AbstractC0124d<View> abstractC0124d = this.e;
        abstractC0124d.b = this.f;
        abstractC0124d.c = this.g;
        abstractC0124d.d = 0L;
        return Unit.INSTANCE;
    }
}
