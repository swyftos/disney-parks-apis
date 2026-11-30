package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzon implements zzoo {
    private static final zzcw<Boolean> zza;
    private static final zzcw<Boolean> zzb;
    private static final zzcw<Boolean> zzc;
    private static final zzcw<Boolean> zzd;
    private static final zzcw<Long> zze;

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final boolean zza() {
        return zza.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final boolean zzb() {
        return zzb.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final boolean zzc() {
        return zzc.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final boolean zzd() {
        return zzd.zzc().booleanValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.sdk.collection.enable_extend_user_property_size", true);
        zzb = zzdfVar.zza("measurement.sdk.collection.last_deep_link_referrer2", true);
        zzc = zzdfVar.zza("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        zzd = zzdfVar.zza("measurement.sdk.collection.last_gclid_from_referrer2", false);
        zze = zzdfVar.zza("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }
}
