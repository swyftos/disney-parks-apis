package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzco {
    public static final /* synthetic */ int zza = 0;

    @NotNull
    private static final ConcurrentHashMap zzb = new ConcurrentHashMap();

    public static final void zza(int i, long j) {
        ConcurrentHashMap concurrentHashMap = zzb;
        Integer numValueOf = Integer.valueOf(i);
        Object zzcnVar = concurrentHashMap.get(numValueOf);
        if (zzcnVar == null) {
            zzcnVar = new zzcn();
        }
        zzcn zzcnVar2 = (zzcn) zzcnVar;
        zzcnVar2.zzg(zzcnVar2.zzb() + 1);
        zzcnVar2.zzf(zzcnVar2.zzd() + j);
        zzcnVar2.zze(Math.max(j, zzcnVar2.zzc()));
        concurrentHashMap.put(numValueOf, zzcnVar2);
    }
}
