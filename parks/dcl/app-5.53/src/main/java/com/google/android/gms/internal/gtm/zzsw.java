package com.google.android.gms.internal.gtm;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzsw {
    private static final zzsw zzbdr = new zzsw();
    private final ConcurrentMap<Class<?>, zzsz<?>> zzbdt = new ConcurrentHashMap();
    private final zzta zzbds = new zzrz();

    public static zzsw zzqs() {
        return zzbdr;
    }

    public final <T> zzsz<T> zzi(Class<T> cls) {
        zzre.zza(cls, "messageType");
        zzsz<T> zzszVarZzh = (zzsz) this.zzbdt.get(cls);
        if (zzszVarZzh == null) {
            zzszVarZzh = this.zzbds.zzh(cls);
            zzre.zza(cls, "messageType");
            zzre.zza(zzszVarZzh, "schema");
            zzsz<T> zzszVar = (zzsz) this.zzbdt.putIfAbsent(cls, zzszVarZzh);
            if (zzszVar != null) {
                return zzszVar;
            }
        }
        return zzszVarZzh;
    }

    public final <T> zzsz<T> zzaf(T t) {
        return zzi(t.getClass());
    }

    private zzsw() {
    }
}
