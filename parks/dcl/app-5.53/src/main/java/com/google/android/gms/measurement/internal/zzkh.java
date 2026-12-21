package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
class zzkh extends zzgs implements zzgu {
    protected final zzkj zza;

    zzkh(zzkj zzkjVar) {
        super(zzkjVar.zzs());
        Preconditions.checkNotNull(zzkjVar);
        this.zza = zzkjVar;
    }

    public zzfs zzj() {
        return this.zza.zzc();
    }

    public zzad zzi() {
        return this.zza.zze();
    }

    public zzo e_() {
        return this.zza.zzf();
    }

    public zzkn zzg() {
        return this.zza.zzh();
    }
}
