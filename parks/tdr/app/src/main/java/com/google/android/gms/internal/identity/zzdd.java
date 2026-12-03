package com.google.android.gms.internal.identity;

import X4.C0767k;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C0798q;
import com.google.android.gms.location.zzw;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzdd extends zzq {
    final /* synthetic */ C0767k f;
    final /* synthetic */ zzw g;

    zzdd(C0767k c0767k, zzw zzwVar) {
        this.f = c0767k;
        this.g = zzwVar;
    }

    @Override // com.google.android.gms.internal.identity.zzr
    public final void e() throws RemoteException {
        this.g.f();
    }

    @Override // com.google.android.gms.internal.identity.zzr
    public final void e1(b0 b0Var) {
        C0798q.a(b0Var.a(), this.f);
    }
}
