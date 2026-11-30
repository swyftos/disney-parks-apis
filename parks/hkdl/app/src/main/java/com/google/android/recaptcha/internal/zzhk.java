package com.google.android.recaptcha.internal;

import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzhk {
    private final zzhh zza;
    private final String zzb = UUID.randomUUID().toString();

    public zzhk(zzhh zzhhVar) {
        this.zza = zzhhVar;
    }

    public final zzhh zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
