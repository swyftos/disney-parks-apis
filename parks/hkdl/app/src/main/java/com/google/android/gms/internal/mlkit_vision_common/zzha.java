package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzha implements d {
    static final zzha zza = new zzha();
    private static final c zzb;
    private static final c zzc;

    static {
        c.b bVarA = c.a("sourceLanguage");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarA.b(zzaeVar.zzb()).a();
        c.b bVarA2 = c.a("targetLanguage");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarA2.b(zzaeVar2.zzb()).a();
    }

    private zzha() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
