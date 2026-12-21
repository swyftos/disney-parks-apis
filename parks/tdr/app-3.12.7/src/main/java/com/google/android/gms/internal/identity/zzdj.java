package com.google.android.gms.internal.identity;

import W4.C2003k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2587q;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzdj extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Object f26967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ C2003k f26968g;

    zzdj(Object obj, C2003k c2003k) {
        this.f26967f = obj;
        this.f26968g = c2003k;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void i3(Status status) {
        C2587q.b(status, this.f26967f, this.f26968g);
    }
}
