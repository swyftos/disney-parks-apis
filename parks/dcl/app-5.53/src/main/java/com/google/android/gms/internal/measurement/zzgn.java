package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzgn implements zzho {
    private static final zzgx zzb = new zzgm();
    private final zzgx zza;

    public zzgn() {
        this(new zzgp(zzfm.zza(), zza()));
    }

    private zzgn(zzgx zzgxVar) {
        this.zza = (zzgx) zzfr.zza(zzgxVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.measurement.zzho
    public final <T> zzhp<T> zza(Class<T> cls) {
        zzhr.zza((Class<?>) cls);
        zzgu zzguVarZzb = this.zza.zzb(cls);
        if (zzguVarZzb.zzb()) {
            if (zzfo.class.isAssignableFrom(cls)) {
                return zzhc.zza(zzhr.zzc(), zzff.zza(), zzguVarZzb.zzc());
            }
            return zzhc.zza(zzhr.zza(), zzff.zzb(), zzguVarZzb.zzc());
        }
        if (zzfo.class.isAssignableFrom(cls)) {
            if (zza(zzguVarZzb)) {
                return zzha.zza(cls, zzguVarZzb, zzhg.zzb(), zzgg.zzb(), zzhr.zzc(), zzff.zza(), zzgv.zzb());
            }
            return zzha.zza(cls, zzguVarZzb, zzhg.zzb(), zzgg.zzb(), zzhr.zzc(), (zzfd<?>) null, zzgv.zzb());
        }
        if (zza(zzguVarZzb)) {
            return zzha.zza(cls, zzguVarZzb, zzhg.zza(), zzgg.zza(), zzhr.zza(), zzff.zzb(), zzgv.zza());
        }
        return zzha.zza(cls, zzguVarZzb, zzhg.zza(), zzgg.zza(), zzhr.zzb(), (zzfd<?>) null, zzgv.zza());
    }

    private static boolean zza(zzgu zzguVar) {
        return zzguVar.zza() == zzfo.zzf.zzh;
    }

    private static zzgx zza() {
        try {
            return (zzgx) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
