package com.google.android.gms.common.moduleinstall.internal;

import X4.C0767k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0798q;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zav extends IStatusCallback.Stub {
    final /* synthetic */ C0767k f;

    zav(k kVar, C0767k c0767k) {
        this.f = c0767k;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void j3(Status status) {
        C0798q.c(status, Boolean.TRUE, this.f);
    }
}
