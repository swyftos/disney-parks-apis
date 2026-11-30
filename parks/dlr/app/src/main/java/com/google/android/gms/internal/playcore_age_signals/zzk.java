package com.google.android.gms.internal.playcore_age_signals;

import android.os.IBinder;
import da0.a;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzk extends zze {
    final /* synthetic */ IBinder zza;
    final /* synthetic */ zzm zzb;

    zzk(zzm zzmVar, IBinder iBinder) {
        this.zza = iBinder;
        Objects.requireNonNull(zzmVar);
        this.zzb = zzmVar;
    }

    @Override // com.google.android.gms.internal.playcore_age_signals.zze
    public final void zzb() {
        a aVarB = a.AbstractBinderC0020a.B(this.zza);
        zzo zzoVar = this.zzb.zza;
        zzoVar.zzn = aVarB;
        zzo.zzr(zzoVar);
        zzoVar.zzh = false;
        Iterator it = zzoVar.zze.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        zzoVar.zze.clear();
    }
}
