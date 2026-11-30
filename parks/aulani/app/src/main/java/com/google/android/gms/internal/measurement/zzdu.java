package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzdu {
    public static <T> zzdv<T> zza(zzdv<T> zzdvVar) {
        if ((zzdvVar instanceof zzdw) || (zzdvVar instanceof zzdx)) {
            return zzdvVar;
        }
        return zzdvVar instanceof Serializable ? new zzdx(zzdvVar) : new zzdw(zzdvVar);
    }

    public static <T> zzdv<T> zza(@NullableDecl T t) {
        return new zzdz(t);
    }
}
