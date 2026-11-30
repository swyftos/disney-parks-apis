package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzgv {
    private static final zzgt zza = zzc();
    private static final zzgt zzb = new zzgs();

    static zzgt zza() {
        return zza;
    }

    static zzgt zzb() {
        return zzb;
    }

    private static zzgt zzc() {
        try {
            return (zzgt) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
