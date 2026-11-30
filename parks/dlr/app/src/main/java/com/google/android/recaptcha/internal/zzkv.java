package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzkv implements zzkt {

    @NotNull
    private final zzku zza;

    public zzkv(@NotNull zzku zzkuVar, @NotNull zzks zzksVar) {
        this.zza = zzkuVar;
    }

    private final zzzo zzb(String str, List list) throws zzdm {
        if (str.length() == 0) {
            throw new zzdm(3, 17, null);
        }
        try {
            zzkr zzkrVar = new zzkr(this.zza.zza(CollectionsKt.toLongArray(list)), 255L, zzkr.zza);
            StringBuilder sb = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                sb.append((char) UInt.constructor-impl(UInt.constructor-impl(str.charAt(i)) ^ UInt.constructor-impl((int) zzkrVar.zza())));
            }
            return zzzo.zzg(zzpp.zzh().zzj(sb.toString()));
        } catch (Exception e) {
            throw new zzdm(3, 18, e);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzkt
    @NotNull
    public final zzzo zza(@NotNull zzzq zzzqVar) throws zzdm {
        zzmf zzmfVarZzb = zzmf.zzb();
        zzzo zzzoVarZzb = zzb(zzzqVar.zzj(), zzzqVar.zzk());
        zzmfVarZzb.zzf();
        long jZza = zzmfVarZzb.zza(TimeUnit.MICROSECONDS);
        int i = zzco.zza;
        zzco.zza(zzcp.zza.zza(), jZza);
        return zzzoVarZzb;
    }
}
