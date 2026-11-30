package com.google.android.recaptcha.internal;

import kotlinx.coroutines.k3;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzh {
    @NotNull
    public static final zzcg zza(@NotNull Exception exc, @NotNull zzcg zzcgVar) {
        if (exc instanceof k3) {
            return new zzcg(zzce.zzb, zzcd.zzb, exc.getMessage(), null, 8, null);
        }
        return exc instanceof zzcg ? (zzcg) exc : zzcgVar;
    }
}
