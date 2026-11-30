package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzhp extends zzhq<zzib.zze> {
    zzhp() {
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final boolean zza(zzjj zzjjVar) {
        return zzjjVar instanceof zzib.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final zzhr<zzib.zze> zza(Object obj) {
        return ((zzib.zzb) obj).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final zzhr<zzib.zze> zzb(Object obj) {
        return ((zzib.zzb) obj).zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final void zzc(Object obj) {
        zza(obj).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final <UT, UB> UB zza(zzjz zzjzVar, Object obj, zzho zzhoVar, zzhr<zzib.zze> zzhrVar, UB ub, zzku<UT, UB> zzkuVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final int zza(Map.Entry<?, ?> entry) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final void zza(zzln zzlnVar, Map.Entry<?, ?> entry) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final Object zza(zzho zzhoVar, zzjj zzjjVar, int i) {
        return zzhoVar.zza(zzjjVar, i);
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final void zza(zzjz zzjzVar, Object obj, zzho zzhoVar, zzhr<zzib.zze> zzhrVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final void zza(zzgt zzgtVar, Object obj, zzho zzhoVar, zzhr<zzib.zze> zzhrVar) throws IOException {
        throw new NoSuchMethodError();
    }
}
