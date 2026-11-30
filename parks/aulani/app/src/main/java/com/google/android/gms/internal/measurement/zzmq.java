package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzmq implements zzmn {
    private static final zzcw<Boolean> zza;
    private static final zzcw<Boolean> zzb;
    private static final zzcw<Boolean> zzc;
    private static final zzcw<Boolean> zzd;
    private static final zzcw<Boolean> zze;
    private static final zzcw<Boolean> zzf;

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zzb() {
        return zza.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zzc() {
        return zzb.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zzd() {
        return zzc.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zze() {
        return zzd.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zzf() {
        return zze.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zzg() {
        return zzf.zzc().booleanValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.gold.enhanced_ecommerce.format_logs", true);
        zzb = zzdfVar.zza("measurement.gold.enhanced_ecommerce.log_nested_complex_events", true);
        zzc = zzdfVar.zza("measurement.gold.enhanced_ecommerce.nested_param_daily_event_count", true);
        zzd = zzdfVar.zza("measurement.gold.enhanced_ecommerce.updated_schema.client", true);
        zze = zzdfVar.zza("measurement.gold.enhanced_ecommerce.updated_schema.service", true);
        zzf = zzdfVar.zza("measurement.gold.enhanced_ecommerce.upload_nested_complex_events", true);
    }
}
