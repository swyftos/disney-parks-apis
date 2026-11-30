package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzdw implements d {
    static final zzdw zza = new zzdw();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;

    static {
        c.b bVarA = c.a("callingSource");
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("supportedFormats");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
        c.b bVarA3 = c.a("durationMs");
        zzad zzadVar3 = new zzad();
        zzadVar3.zza(3);
        zzd = bVarA3.b(zzadVar3.zzb()).a();
        c.b bVarA4 = c.a("errorCode");
        zzad zzadVar4 = new zzad();
        zzadVar4.zza(4);
        zze = bVarA4.b(zzadVar4.zzb()).a();
    }

    private zzdw() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
