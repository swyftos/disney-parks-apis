package com.google.android.gms.common.moduleinstall.internal;

import W4.C2003k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2587q;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zav extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C2003k f26813f;

    zav(k kVar, C2003k c2003k) {
        this.f26813f = c2003k;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void i3(Status status) {
        C2587q.c(status, Boolean.TRUE, this.f26813f);
    }
}
