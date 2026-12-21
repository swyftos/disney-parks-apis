package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class zzdi<T> implements Serializable {
    zzdi() {
    }

    public static <T> zzdi<T> zzc() {
        return zzdg.zza;
    }

    public abstract boolean zza();

    public abstract T zzb();

    public static <T> zzdi<T> zza(T t) {
        return new zzdk(zzdh.zza(t));
    }
}
