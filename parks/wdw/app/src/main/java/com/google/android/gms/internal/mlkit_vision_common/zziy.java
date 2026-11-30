package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: classes30.dex */
public final class zziy {
    private final zzla zza;
    private final zziv zzb;
    private final zziq zzc;

    /* synthetic */ zziy(zziw zziwVar, zzix zzixVar) {
        this.zza = zziwVar.zza;
        this.zzb = zziwVar.zzb;
        this.zzc = zziwVar.zzc;
    }

    @zzai(zza = DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY)
    public final zziq zza() {
        return this.zzc;
    }

    @zzai(zza = 2)
    public final zziv zzb() {
        return this.zzb;
    }

    @zzai(zza = 1)
    public final zzla zzc() {
        return this.zza;
    }
}
