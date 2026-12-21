package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzff {
    private static final zzfd<?> zza = new zzfc();
    private static final zzfd<?> zzb = zzc();

    private static zzfd<?> zzc() {
        try {
            return (zzfd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    static zzfd<?> zza() {
        return zza;
    }

    static zzfd<?> zzb() {
        zzfd<?> zzfdVar = zzb;
        if (zzfdVar != null) {
            return zzfdVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
