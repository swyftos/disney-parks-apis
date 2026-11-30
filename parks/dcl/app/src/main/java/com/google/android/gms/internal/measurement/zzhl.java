package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzhl {
    private static final zzhl zza = new zzhl();
    private final ConcurrentMap<Class<?>, zzhp<?>> zzc = new ConcurrentHashMap();
    private final zzho zzb = new zzgn();

    public static zzhl zza() {
        return zza;
    }

    public final <T> zzhp<T> zza(Class<T> cls) {
        zzfr.zza(cls, "messageType");
        zzhp<T> zzhpVarZza = (zzhp) this.zzc.get(cls);
        if (zzhpVarZza == null) {
            zzhpVarZza = this.zzb.zza(cls);
            zzfr.zza(cls, "messageType");
            zzfr.zza(zzhpVarZza, "schema");
            zzhp<T> zzhpVar = (zzhp) this.zzc.putIfAbsent(cls, zzhpVarZza);
            if (zzhpVar != null) {
                return zzhpVar;
            }
        }
        return zzhpVarZza;
    }

    public final <T> zzhp<T> zza(T t) {
        return zza((Class) t.getClass());
    }

    private zzhl() {
    }
}
