package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzni implements zznf {
    private static final zzcw<Boolean> zza;
    private static final zzcw<Long> zzb;

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zzb() {
        return zza.zzc().booleanValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.sdk.referrer.delayed_install_referrer_api", false);
        zzb = zzdfVar.zza("measurement.id.sdk.referrer.delayed_install_referrer_api", 0L);
    }
}
