package com.google.android.gms.internal.mlkit_code_scanner;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzok {
    private static zzok zza;

    private zzok() {
    }

    public static synchronized zzok zza() {
        try {
            if (zza == null) {
                zza = new zzok();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}
