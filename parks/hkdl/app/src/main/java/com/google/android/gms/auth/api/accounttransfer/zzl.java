package com.google.android.gms.auth.api.accounttransfer;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.zzan;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class zzl extends zzan {
    final /* synthetic */ zzm zza;

    zzl(zzm zzmVar) {
        this.zza = zzmVar;
    }

    public final void zzd(Status status) {
        this.zza.zzb.setException(new AccountTransferException(status));
    }

    public final void zze() {
        this.zza.zzb.setResult((Object) null);
    }
}
