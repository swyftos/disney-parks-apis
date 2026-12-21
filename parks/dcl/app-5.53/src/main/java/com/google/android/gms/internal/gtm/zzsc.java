package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzsc<K, V> {
    static <K, V> void zza(zzqj zzqjVar, zzsd<K, V> zzsdVar, K k, V v) throws IOException {
        zzqt.zza(zzqjVar, zzsdVar.zzbcp, 1, k);
        zzqt.zza(zzqjVar, zzsdVar.zzbcr, 2, v);
    }

    static <K, V> int zza(zzsd<K, V> zzsdVar, K k, V v) {
        return zzqt.zza(zzsdVar.zzbcp, 1, k) + zzqt.zza(zzsdVar.zzbcr, 2, v);
    }
}
