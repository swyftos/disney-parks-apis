package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzku {
    private static final zzks zza = zzc();
    private static final zzks zzb = new zzkv();

    static zzks zza() {
        return zza;
    }

    static zzks zzb() {
        return zzb;
    }

    private static zzks zzc() {
        try {
            return (zzks) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
