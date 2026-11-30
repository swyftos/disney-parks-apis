package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzlt implements zzlu {
    private static final zzcw<Boolean> zza;
    private static final zzcw<Boolean> zzb;

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zza() {
        return zza.zzc().booleanValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.androidId.delete_feature", true);
        zzb = zzdfVar.zza("measurement.log_androidId_enabled", false);
    }
}
