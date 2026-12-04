package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class zzcf extends zzbs {
    private final zzav zza;

    zzcf(zzbv zzbvVar) {
        super(zzbvVar);
        this.zza = new zzav();
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    protected final void zzd() {
        zzq().b().zzh(this.zza);
        zzft zzftVarZzB = zzB();
        zzftVarZzB.zzW();
        String str = zzftVarZzB.zzb;
        if (str != null) {
            this.zza.zzk(str);
        }
        zzftVarZzB.zzW();
        String str2 = zzftVarZzB.zza;
        if (str2 != null) {
            this.zza.zzl(str2);
        }
    }
}
