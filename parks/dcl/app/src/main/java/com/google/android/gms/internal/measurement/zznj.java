package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
public final class zznj implements zzng {
    private static final zzcv<Boolean> zza = new zzdb(zzcw.zza("com.google.android.gms.measurement")).zza("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.zzng
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzng
    public final boolean zzb() {
        return zza.zzc().booleanValue();
    }
}
