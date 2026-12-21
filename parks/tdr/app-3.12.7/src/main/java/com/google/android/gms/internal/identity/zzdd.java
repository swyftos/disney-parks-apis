package com.google.android.gms.internal.identity;

import W4.C2003k;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C2587q;
import com.google.android.gms.location.zzw;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzdd extends zzq {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C2003k f26963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzw f26964g;

    zzdd(C2003k c2003k, zzw zzwVar) {
        this.f26963f = c2003k;
        this.f26964g = zzwVar;
    }

    @Override // com.google.android.gms.internal.identity.zzr
    public final void c1(b0 b0Var) {
        C2587q.a(b0Var.a(), this.f26963f);
    }

    @Override // com.google.android.gms.internal.identity.zzr
    public final void e() throws RemoteException {
        this.f26964g.f();
    }
}
