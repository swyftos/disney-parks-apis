package com.google.android.recaptcha.internal;

import kotlinx.coroutines.k3;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzh {
    public static final zzcg zza(Exception exc, zzcg zzcgVar) {
        if (exc instanceof k3) {
            return new zzcg(zzce.zzb, zzcd.zzb, exc.getMessage(), null, 8, null);
        }
        return exc instanceof zzcg ? (zzcg) exc : zzcgVar;
    }
}
