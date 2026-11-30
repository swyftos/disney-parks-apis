package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzjy {
    private static final zzjy zza = new zzjy();
    private final ConcurrentMap<Class<?>, zzkc<?>> zzc = new ConcurrentHashMap();
    private final zzkb zzb = new zzja();

    public static zzjy zza() {
        return zza;
    }

    public final <T> zzkc<T> zza(Class<T> cls) {
        zzie.zza(cls, "messageType");
        zzkc<T> zzkcVarZza = (zzkc) this.zzc.get(cls);
        if (zzkcVarZza == null) {
            zzkcVarZza = this.zzb.zza(cls);
            zzie.zza(cls, "messageType");
            zzie.zza(zzkcVarZza, "schema");
            zzkc<T> zzkcVar = (zzkc) this.zzc.putIfAbsent(cls, zzkcVarZza);
            if (zzkcVar != null) {
                return zzkcVar;
            }
        }
        return zzkcVarZza;
    }

    public final <T> zzkc<T> zza(T t) {
        return zza((Class) t.getClass());
    }

    private zzjy() {
    }
}
