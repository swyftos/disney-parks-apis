package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzev<E> extends zzeq<E> {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzeq zzc;

    zzev(zzeq zzeqVar, int i, int i2) {
        this.zzc = zzeqVar;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final boolean zzh() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final int zzf() {
        return this.zzc.zzf() + this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final int zzg() {
        return this.zzc.zzf() + this.zza + this.zzb;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzdq.zza(i, this.zzb);
        return this.zzc.get(i + this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzeq
    /* JADX INFO: renamed from: zza */
    public final zzeq<E> subList(int i, int i2) {
        zzdq.zza(i, i2, this.zzb);
        zzeq zzeqVar = this.zzc;
        int i3 = this.zza;
        return (zzeq) zzeqVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzeq, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
