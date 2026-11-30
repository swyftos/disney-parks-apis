package com.google.android.gms.internal.vision;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzdi {
    public static <T> zzdf<T> zza(zzdf<T> zzdfVar) {
        if ((zzdfVar instanceof zzdk) || (zzdfVar instanceof zzdh)) {
            return zzdfVar;
        }
        return zzdfVar instanceof Serializable ? new zzdh(zzdfVar) : new zzdk(zzdfVar);
    }

    public static <T> zzdf<T> zza(@NullableDecl T t) {
        return new zzdj(t);
    }
}
