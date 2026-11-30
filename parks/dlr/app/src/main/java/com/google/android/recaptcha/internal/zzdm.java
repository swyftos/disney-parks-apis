package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzdm extends Exception {

    @Nullable
    private final Throwable zza;

    @NotNull
    private final zzys zzb;

    @NotNull
    private final int zzc;

    @NotNull
    private final int zzd;

    public zzdm(@NotNull int i, @NotNull int i2, @Nullable Throwable th) {
        this.zzc = i;
        this.zzd = i2;
        this.zza = th;
        zzys zzysVarZzf = zzyt.zzf();
        zzysVarZzf.zzq(i2);
        zzysVarZzf.zzr(i);
        this.zzb = zzysVarZzf;
    }

    @Override // java.lang.Throwable
    @Nullable
    public final Throwable getCause() {
        return this.zza;
    }

    @NotNull
    public final zzys zza() {
        return this.zzb;
    }

    @NotNull
    public final int zzb() {
        return this.zzd;
    }
}
