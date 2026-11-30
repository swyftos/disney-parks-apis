package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
abstract class zzku<T, B> {
    zzku() {
    }

    abstract B zza();

    abstract T zza(B b);

    abstract void zza(B b, int i, int i2);

    abstract void zza(B b, int i, long j);

    abstract void zza(B b, int i, zzgt zzgtVar);

    abstract void zza(B b, int i, T t);

    abstract void zza(T t, zzln zzlnVar) throws IOException;

    abstract void zza(Object obj, T t);

    abstract boolean zza(zzjz zzjzVar);

    abstract T zzb(Object obj);

    abstract void zzb(B b, int i, long j);

    abstract void zzb(T t, zzln zzlnVar) throws IOException;

    abstract void zzb(Object obj, B b);

    abstract B zzc(Object obj);

    abstract T zzc(T t, T t2);

    abstract void zzd(Object obj);

    abstract int zze(T t);

    abstract int zzf(T t);

    final boolean zza(B b, zzjz zzjzVar) throws IOException {
        int iZzb = zzjzVar.zzb();
        int i = iZzb >>> 3;
        int i2 = iZzb & 7;
        if (i2 == 0) {
            zza(b, i, zzjzVar.zzg());
            return true;
        }
        if (i2 == 1) {
            zzb(b, i, zzjzVar.zzi());
            return true;
        }
        if (i2 == 2) {
            zza((Object) b, i, zzjzVar.zzn());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzij.zzf();
            }
            zza((Object) b, i, zzjzVar.zzj());
            return true;
        }
        B bZza = zza();
        int i3 = 4 | (i << 3);
        while (zzjzVar.zza() != Integer.MAX_VALUE && zza((Object) bZza, zzjzVar)) {
        }
        if (i3 != zzjzVar.zzb()) {
            throw zzij.zze();
        }
        zza(b, i, zza(bZza));
        return true;
    }
}
