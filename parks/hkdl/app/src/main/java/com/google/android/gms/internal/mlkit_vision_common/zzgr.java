package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzgr implements d {
    static final zzgr zza = new zzgr();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;
    private static final c zzf;

    static {
        c.b bVarA = c.a("durationMs");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarA.b(zzaeVar.zzb()).a();
        c.b bVarA2 = c.a("handledErrors");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarA2.b(zzaeVar2.zzb()).a();
        c.b bVarA3 = c.a("partiallyHandledErrors");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza(3);
        zzd = bVarA3.b(zzaeVar3.zzb()).a();
        c.b bVarA4 = c.a("unhandledErrors");
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza(4);
        zze = bVarA4.b(zzaeVar4.zzb()).a();
        c.b bVarA5 = c.a("httpResponseCode");
        zzae zzaeVar5 = new zzae();
        zzaeVar5.zza(5);
        zzf = bVarA5.b(zzaeVar5.zzb()).a();
    }

    private zzgr() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
