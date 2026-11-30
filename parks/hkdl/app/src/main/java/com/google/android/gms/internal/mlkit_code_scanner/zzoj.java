package com.google.android.gms.internal.mlkit_code_scanner;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzoj {
    private static zzoi zza;

    public static synchronized zzny zza(zznt zzntVar) {
        try {
            if (zza == null) {
                zza = new zzoi(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zzny) zza.get(zzntVar);
    }

    public static synchronized zzny zzb(String str) {
        return zza(zznt.zzd("play-services-code-scanner").zzd());
    }
}
