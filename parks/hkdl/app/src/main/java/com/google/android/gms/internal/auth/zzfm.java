package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzfm {
    private static final zzfl zza;
    private static final zzfl zzb;

    static {
        zzfl zzflVar = null;
        try {
            zzflVar = (zzfl) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zza = zzflVar;
        zzb = new zzfl();
    }

    static zzfl zza() {
        return zza;
    }

    static zzfl zzb() {
        return zzb;
    }
}
