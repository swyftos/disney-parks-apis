package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class te2 extends ec2 implements hc {
    public final /* synthetic */ Integer b;
    public final /* synthetic */ Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te2(Integer num, Context context) {
        super(0);
        this.b = num;
        this.c = context;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Integer num = this.b;
        return new r.a(num != null ? new androidx.appcompat.view.d(this.c, num.intValue()) : this.c);
    }
}
