package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzic implements d {
    static final zzic zza = new zzic();
    private static final c zzb;
    private static final c zzc;

    static {
        c.b bVarA = c.a("sourceLanguage");
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("targetLanguage");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
    }

    private zzic() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
