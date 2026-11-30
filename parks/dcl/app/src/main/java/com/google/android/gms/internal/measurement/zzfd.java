package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfg;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzfd<T extends zzfg<T>> {
    zzfd() {
    }

    abstract int zza(Map.Entry<?, ?> entry);

    abstract zzfe<T> zza(Object obj);

    abstract Object zza(zzfb zzfbVar, zzgw zzgwVar, int i);

    abstract <UT, UB> UB zza(zzhm zzhmVar, Object obj, zzfb zzfbVar, zzfe<T> zzfeVar, UB ub, zzih<UT, UB> zzihVar) throws IOException;

    abstract void zza(zzeg zzegVar, Object obj, zzfb zzfbVar, zzfe<T> zzfeVar) throws IOException;

    abstract void zza(zzhm zzhmVar, Object obj, zzfb zzfbVar, zzfe<T> zzfeVar) throws IOException;

    abstract void zza(zzja zzjaVar, Map.Entry<?, ?> entry) throws IOException;

    abstract boolean zza(zzgw zzgwVar);

    abstract zzfe<T> zzb(Object obj);

    abstract void zzc(Object obj);
}
