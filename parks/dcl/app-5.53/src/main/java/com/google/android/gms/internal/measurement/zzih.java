package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
abstract class zzih<T, B> {
    zzih() {
    }

    abstract B zza();

    abstract T zza(B b);

    abstract void zza(B b, int i, int i2);

    abstract void zza(B b, int i, long j);

    abstract void zza(B b, int i, zzeg zzegVar);

    abstract void zza(B b, int i, T t);

    abstract void zza(T t, zzja zzjaVar) throws IOException;

    abstract void zza(Object obj, T t);

    abstract boolean zza(zzhm zzhmVar);

    abstract T zzb(Object obj);

    abstract void zzb(B b, int i, long j);

    abstract void zzb(T t, zzja zzjaVar) throws IOException;

    abstract void zzb(Object obj, B b);

    abstract B zzc(Object obj);

    abstract T zzc(T t, T t2);

    abstract void zzd(Object obj);

    abstract int zze(T t);

    abstract int zzf(T t);

    final boolean zza(B b, zzhm zzhmVar) throws IOException {
        int iZzb = zzhmVar.zzb();
        int i = iZzb >>> 3;
        int i2 = iZzb & 7;
        if (i2 == 0) {
            zza(b, i, zzhmVar.zzg());
            return true;
        }
        if (i2 == 1) {
            zzb(b, i, zzhmVar.zzi());
            return true;
        }
        if (i2 == 2) {
            zza((Object) b, i, zzhmVar.zzn());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzfw.zzf();
            }
            zza((Object) b, i, zzhmVar.zzj());
            return true;
        }
        B bZza = zza();
        int i3 = 4 | (i << 3);
        while (zzhmVar.zza() != Integer.MAX_VALUE && zza((Object) bZza, zzhmVar)) {
        }
        if (i3 != zzhmVar.zzb()) {
            throw zzfw.zze();
        }
        zza(b, i, zza(bZza));
        return true;
    }
}
