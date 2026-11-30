package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class zzki extends zzgx implements zzgz {
    protected final zzkk zza;

    zzki(zzkk zzkkVar) {
        super(zzkkVar.zzs());
        Preconditions.checkNotNull(zzkkVar);
        this.zza = zzkkVar;
    }

    public zzfx zzj() {
        return this.zza.zzc();
    }

    public zzad zzi() {
        return this.zza.zze();
    }

    public zzo e_() {
        return this.zza.zzf();
    }

    public zzks zzg() {
        return this.zza.zzh();
    }
}
