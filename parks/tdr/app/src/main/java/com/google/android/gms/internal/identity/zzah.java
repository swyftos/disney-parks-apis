package com.google.android.gms.internal.identity;

import X4.C0767k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0798q;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzah extends IStatusCallback.Stub {
    final /* synthetic */ C0767k f;

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void j3(Status status) {
        C0798q.a(status, this.f);
    }
}
