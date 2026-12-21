package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzij extends zzih<zzig, zzig> {
    zzij() {
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final boolean zza(zzhm zzhmVar) {
        return false;
    }

    /* JADX INFO: renamed from: zza, reason: avoid collision after fix types in other method */
    private static void zza2(Object obj, zzig zzigVar) {
        ((zzfo) obj).zzb = zzigVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final void zzd(Object obj) {
        ((zzfo) obj).zzb.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ int zzf(zzig zzigVar) {
        return zzigVar.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ int zze(zzig zzigVar) {
        return zzigVar.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ zzig zzc(zzig zzigVar, zzig zzigVar2) {
        zzig zzigVar3 = zzigVar;
        zzig zzigVar4 = zzigVar2;
        return zzigVar4.equals(zzig.zza()) ? zzigVar3 : zzig.zza(zzigVar3, zzigVar4);
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zzb(zzig zzigVar, zzja zzjaVar) throws IOException {
        zzigVar.zza(zzjaVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zza(zzig zzigVar, zzja zzjaVar) throws IOException {
        zzigVar.zzb(zzjaVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zzb(Object obj, zzig zzigVar) {
        zza2(obj, zzigVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ zzig zzc(Object obj) {
        zzig zzigVar = ((zzfo) obj).zzb;
        if (zzigVar != zzig.zza()) {
            return zzigVar;
        }
        zzig zzigVarZzb = zzig.zzb();
        zza2(obj, zzigVarZzb);
        return zzigVarZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ zzig zzb(Object obj) {
        return ((zzfo) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* bridge */ /* synthetic */ void zza(Object obj, zzig zzigVar) {
        zza2(obj, zzigVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ zzig zza(zzig zzigVar) {
        zzig zzigVar2 = zzigVar;
        zzigVar2.zzc();
        return zzigVar2;
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ zzig zza() {
        return zzig.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zza(zzig zzigVar, int i, zzig zzigVar2) {
        zzigVar.zza((i << 3) | 3, zzigVar2);
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zza(zzig zzigVar, int i, zzeg zzegVar) {
        zzigVar.zza((i << 3) | 2, zzegVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zzb(zzig zzigVar, int i, long j) {
        zzigVar.zza((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zza(zzig zzigVar, int i, int i2) {
        zzigVar.zza((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.measurement.zzih
    final /* synthetic */ void zza(zzig zzigVar, int i, long j) {
        zzigVar.zza(i << 3, Long.valueOf(j));
    }
}
