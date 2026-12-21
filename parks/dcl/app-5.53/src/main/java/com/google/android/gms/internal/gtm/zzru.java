package com.google.android.gms.internal.gtm;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
abstract class zzru {
    private static final zzru zzbch;
    private static final zzru zzbci;

    private zzru() {
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);

    static zzru zzqc() {
        return zzbch;
    }

    static zzru zzqd() {
        return zzbci;
    }

    static {
        zzrv zzrvVar = null;
        zzbch = new zzrw();
        zzbci = new zzrx();
    }
}
