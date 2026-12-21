package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzgp implements zzgx {
    private zzgx[] zza;

    zzgp(zzgx... zzgxVarArr) {
        this.zza = zzgxVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzgx
    public final boolean zza(Class<?> cls) {
        for (zzgx zzgxVar : this.zza) {
            if (zzgxVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzgx
    public final zzgu zzb(Class<?> cls) {
        for (zzgx zzgxVar : this.zza) {
            if (zzgxVar.zza(cls)) {
                return zzgxVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
