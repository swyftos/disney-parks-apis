package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzif implements d {
    static final zzif zza = new zzif();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;

    static {
        c.b bVarA = c.a("numSamples");
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("errorCode");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
        c.b bVarA3 = c.a("metricResults");
        zzad zzadVar3 = new zzad();
        zzadVar3.zza(3);
        zzd = bVarA3.b(zzadVar3.zzb()).a();
    }

    private zzif() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
