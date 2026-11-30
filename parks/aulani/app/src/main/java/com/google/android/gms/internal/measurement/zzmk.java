package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzmk implements zzmh {
    private static final zzcw<Boolean> zza;
    private static final zzcw<Boolean> zzb;

    @Override // com.google.android.gms.internal.measurement.zzmh
    public final boolean zza() {
        return zza.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmh
    public final boolean zzb() {
        return zzb.zzc().booleanValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.client.consent_state_v1.dev", false);
        zzb = zzdfVar.zza("measurement.service.consent_state_v1", false);
    }
}
