package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzkp implements d {
    static final zzkp zza = new zzkp();

    static {
        c.b bVarA = c.a("identifyLanguageConfidenceThreshold");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        bVarA.b(zzfaVar.zzb()).a();
        c.b bVarA2 = c.a("identifyAllLanguagesConfidenceThreshold");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        bVarA2.b(zzfaVar2.zzb()).a();
        c.b bVarA3 = c.a("confidenceThreshold");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(3);
        bVarA3.b(zzfaVar3.zzb()).a();
    }

    private zzkp() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
