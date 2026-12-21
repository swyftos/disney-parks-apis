package com.google.android.gms.internal.mlkit_vision_common;

import androidx.annotation.Nullable;
import com.google.firebase.encoders.annotations.Encodable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@Encodable
public final class zziy {
    private final zzla zza;
    private final zziv zzb;
    private final zziq zzc;

    /* synthetic */ zziy(zziw zziwVar, zzix zzixVar) {
        this.zza = zziwVar.zza;
        this.zzb = zziwVar.zzb;
        this.zzc = zziwVar.zzc;
    }

    @Nullable
    @zzai(zza = 50)
    public final zziq zza() {
        return this.zzc;
    }

    @Nullable
    @zzai(zza = 2)
    public final zziv zzb() {
        return this.zzb;
    }

    @Nullable
    @zzai(zza = 1)
    public final zzla zzc() {
        return this.zza;
    }
}
