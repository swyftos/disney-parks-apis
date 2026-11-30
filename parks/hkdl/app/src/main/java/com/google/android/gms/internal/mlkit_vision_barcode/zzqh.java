package com.google.android.gms.internal.mlkit_vision_barcode;

import com.couchbase.lite.Defaults;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzqh {
    private zzqi zza;
    private Integer zzb;

    public final zzqh zza(zzqi zzqiVar) {
        this.zza = zzqiVar;
        return this;
    }

    public final zzqh zzb(Integer num) {
        this.zzb = Integer.valueOf(num.intValue() & Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS);
        return this;
    }

    public final zzqk zzd() {
        return new zzqk(this, null);
    }
}
