package com.google.android.gms.internal.clearcut;

import com.couchbase.lite.Defaults;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class zzbk {
    private static volatile boolean zzft = true;
    private int zzfq;
    private int zzfr;
    private boolean zzfs;

    private zzbk() {
        this.zzfq = 100;
        this.zzfr = Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS;
        this.zzfs = false;
    }

    public static long zza(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int zzm(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int zzaf();

    public abstract int zzl(int i) throws zzco;

    static zzbk zza(byte[] bArr, int i, int i2, boolean z) {
        zzbm zzbmVar = new zzbm(bArr, 0, i2, false);
        try {
            zzbmVar.zzl(i2);
            return zzbmVar;
        } catch (zzco e) {
            throw new IllegalArgumentException(e);
        }
    }
}
