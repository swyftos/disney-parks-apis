package com.google.android.gms.internal.identity;

import X4.C0767k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0798q;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzdj extends IStatusCallback.Stub {
    final /* synthetic */ Object f;
    final /* synthetic */ C0767k g;

    zzdj(Object obj, C0767k c0767k) {
        this.f = obj;
        this.g = c0767k;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void j3(Status status) {
        C0798q.b(status, this.f, this.g);
    }
}
