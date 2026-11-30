package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzht;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
abstract class zzhq<T extends zzht<T>> {
    zzhq() {
    }

    abstract int zza(Map.Entry<?, ?> entry);

    abstract zzhr<T> zza(Object obj);

    abstract Object zza(zzho zzhoVar, zzjj zzjjVar, int i);

    abstract <UT, UB> UB zza(zzjz zzjzVar, Object obj, zzho zzhoVar, zzhr<T> zzhrVar, UB ub, zzku<UT, UB> zzkuVar) throws IOException;

    abstract void zza(zzgt zzgtVar, Object obj, zzho zzhoVar, zzhr<T> zzhrVar) throws IOException;

    abstract void zza(zzjz zzjzVar, Object obj, zzho zzhoVar, zzhr<T> zzhrVar) throws IOException;

    abstract void zza(zzln zzlnVar, Map.Entry<?, ?> entry) throws IOException;

    abstract boolean zza(zzjj zzjjVar);

    abstract zzhr<T> zzb(Object obj);

    abstract void zzc(Object obj);
}
