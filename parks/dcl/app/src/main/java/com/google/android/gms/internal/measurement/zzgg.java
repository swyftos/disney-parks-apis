package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzgg {
    private static final zzgg zza;
    private static final zzgg zzb;

    private zzgg() {
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);

    static zzgg zza() {
        return zza;
    }

    static zzgg zzb() {
        return zzb;
    }

    static {
        zzgj zzgjVar = null;
        zza = new zzgi();
        zzb = new zzgl();
    }
}
