package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzjb<K, V> {
    static <K, V> void zza(zzhi zzhiVar, zzje<K, V> zzjeVar, K k, V v) throws IOException {
        zzhr.zza(zzhiVar, zzjeVar.zza, 1, k);
        zzhr.zza(zzhiVar, zzjeVar.zzc, 2, v);
    }

    static <K, V> int zza(zzje<K, V> zzjeVar, K k, V v) {
        return zzhr.zza(zzjeVar.zza, 1, k) + zzhr.zza(zzjeVar.zzc, 2, v);
    }
}
