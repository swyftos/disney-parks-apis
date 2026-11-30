package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzkw extends zzku<zzkt, zzkt> {
    zzkw() {
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final boolean zza(zzjz zzjzVar) {
        return false;
    }

    /* JADX INFO: renamed from: zza, reason: avoid collision after fix types in other method */
    private static void zza2(Object obj, zzkt zzktVar) {
        ((zzib) obj).zzb = zzktVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final void zzd(Object obj) {
        ((zzib) obj).zzb.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ int zzf(zzkt zzktVar) {
        return zzktVar.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ int zze(zzkt zzktVar) {
        return zzktVar.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ zzkt zzc(zzkt zzktVar, zzkt zzktVar2) {
        zzkt zzktVar3 = zzktVar;
        zzkt zzktVar4 = zzktVar2;
        return zzktVar4.equals(zzkt.zza()) ? zzktVar3 : zzkt.zza(zzktVar3, zzktVar4);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zzb(zzkt zzktVar, zzln zzlnVar) throws IOException {
        zzktVar.zza(zzlnVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zza(zzkt zzktVar, zzln zzlnVar) throws IOException {
        zzktVar.zzb(zzlnVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zzb(Object obj, zzkt zzktVar) {
        zza2(obj, zzktVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ zzkt zzc(Object obj) {
        zzkt zzktVar = ((zzib) obj).zzb;
        if (zzktVar != zzkt.zza()) {
            return zzktVar;
        }
        zzkt zzktVarZzb = zzkt.zzb();
        zza2(obj, zzktVarZzb);
        return zzktVarZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ zzkt zzb(Object obj) {
        return ((zzib) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* bridge */ /* synthetic */ void zza(Object obj, zzkt zzktVar) {
        zza2(obj, zzktVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ zzkt zza(zzkt zzktVar) {
        zzkt zzktVar2 = zzktVar;
        zzktVar2.zzc();
        return zzktVar2;
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ zzkt zza() {
        return zzkt.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zza(zzkt zzktVar, int i, zzkt zzktVar2) {
        zzktVar.zza((i << 3) | 3, zzktVar2);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zza(zzkt zzktVar, int i, zzgt zzgtVar) {
        zzktVar.zza((i << 3) | 2, zzgtVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zzb(zzkt zzktVar, int i, long j) {
        zzktVar.zza((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zza(zzkt zzktVar, int i, int i2) {
        zzktVar.zza((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    final /* synthetic */ void zza(zzkt zzktVar, int i, long j) {
        zzktVar.zza(i << 3, Long.valueOf(j));
    }
}
