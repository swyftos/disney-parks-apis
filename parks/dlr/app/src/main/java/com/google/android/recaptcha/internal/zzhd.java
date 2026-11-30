package com.google.android.recaptcha.internal;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzhd {
    @NotNull
    public static final zzww zza(@NotNull zzcs zzcsVar, @NotNull zzcs zzcsVar2) {
        zzwu zzwuVarZzf = zzww.zzf();
        zzwuVarZzf.zzq(zzvl.zzb(zzcsVar.zzb()));
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        zzwuVarZzf.zzr(zzvj.zza(zzcsVar.zza(timeUnit)));
        zzwuVarZzf.zze(zzvl.zzb(zzcsVar2.zzb()));
        zzwuVarZzf.zzf(zzvj.zza(zzcsVar2.zza(timeUnit)));
        return (zzww) zzwuVarZzf.zzk();
    }
}
