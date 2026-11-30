package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzdj {
    private final boolean zza;

    public zzdj(zzdi zzdiVar) {
        zzdq.zza(zzdiVar, "BuildInfo must be non-null");
        this.zza = !zzdiVar.zza();
    }

    public final boolean zza(String str) {
        zzdq.zza(str, "flagName must not be null");
        if (this.zza) {
            return zzdl.zza.zza().zza(str);
        }
        return true;
    }
}
