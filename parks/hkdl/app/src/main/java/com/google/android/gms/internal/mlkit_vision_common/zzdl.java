package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzdl implements d {
    static final zzdl zza = new zzdl();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;

    static {
        c.b bVarA = c.a("callingSource");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarA.b(zzaeVar.zzb()).a();
        c.b bVarA2 = c.a("supportedFormats");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarA2.b(zzaeVar2.zzb()).a();
        c.b bVarA3 = c.a("durationMs");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza(3);
        zzd = bVarA3.b(zzaeVar3.zzb()).a();
        c.b bVarA4 = c.a("errorCode");
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza(4);
        zze = bVarA4.b(zzaeVar4.zzb()).a();
    }

    private zzdl() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
