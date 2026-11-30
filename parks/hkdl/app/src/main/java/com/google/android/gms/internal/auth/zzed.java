package com.google.android.gms.internal.auth;

import com.couchbase.lite.Defaults;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzed extends zzee {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    /* synthetic */ zzed(byte[] bArr, int i, int i2, boolean z, zzec zzecVar) {
        super(null);
        this.zze = Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS;
        this.zzb = bArr;
        this.zzc = 0;
    }

    public final int zza(int i) throws zzew {
        int i2 = this.zze;
        this.zze = 0;
        int i3 = this.zzc + this.zzd;
        this.zzc = i3;
        if (i3 <= 0) {
            this.zzd = 0;
            return i2;
        }
        this.zzd = i3;
        this.zzc = 0;
        return i2;
    }
}
