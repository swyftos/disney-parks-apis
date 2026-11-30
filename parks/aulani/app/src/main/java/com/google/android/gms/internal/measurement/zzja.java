package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzja implements zzkb {
    private static final zzjk zzb = new zziz();
    private final zzjk zza;

    public zzja() {
        this(new zzjc(zzhz.zza(), zza()));
    }

    private zzja(zzjk zzjkVar) {
        this.zza = (zzjk) zzie.zza(zzjkVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final <T> zzkc<T> zza(Class<T> cls) {
        zzke.zza((Class<?>) cls);
        zzjh zzjhVarZzb = this.zza.zzb(cls);
        if (zzjhVarZzb.zzb()) {
            if (zzib.class.isAssignableFrom(cls)) {
                return zzjp.zza(zzke.zzc(), zzhs.zza(), zzjhVarZzb.zzc());
            }
            return zzjp.zza(zzke.zza(), zzhs.zzb(), zzjhVarZzb.zzc());
        }
        if (zzib.class.isAssignableFrom(cls)) {
            if (zza(zzjhVarZzb)) {
                return zzjn.zza(cls, zzjhVarZzb, zzjt.zzb(), zzit.zzb(), zzke.zzc(), zzhs.zza(), zzji.zzb());
            }
            return zzjn.zza(cls, zzjhVarZzb, zzjt.zzb(), zzit.zzb(), zzke.zzc(), (zzhq<?>) null, zzji.zzb());
        }
        if (zza(zzjhVarZzb)) {
            return zzjn.zza(cls, zzjhVarZzb, zzjt.zza(), zzit.zza(), zzke.zza(), zzhs.zzb(), zzji.zza());
        }
        return zzjn.zza(cls, zzjhVarZzb, zzjt.zza(), zzit.zza(), zzke.zzb(), (zzhq<?>) null, zzji.zza());
    }

    private static boolean zza(zzjh zzjhVar) {
        return zzjhVar.zza() == zzib.zzf.zzh;
    }

    private static zzjk zza() {
        try {
            return (zzjk) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
