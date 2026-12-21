package com.google.android.gms.internal.gtm;

import A4.d;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzfo {
    private final d zza;
    private long zzb;

    public zzfo(d dVar) {
        C2608m.l(dVar);
        this.zza = dVar;
    }

    public final void zza() {
        this.zzb = 0L;
    }

    public final void zzb() {
        this.zzb = this.zza.c();
    }

    public final boolean zzc(long j10) {
        return this.zzb == 0 || this.zza.c() - this.zzb > j10;
    }
}
