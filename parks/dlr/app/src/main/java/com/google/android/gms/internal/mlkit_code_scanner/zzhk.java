package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import kb0.c;
import kb0.d;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
final class zzhk implements d {
    static final zzhk zza = new zzhk();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;

    static {
        c.b bVarA = c.a("languageOption");
        zzad zzadVar = new zzad();
        zzadVar.zza(3);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("isUsingLegacyApi");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(4);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
        c.b bVarA3 = c.a("sdkVersion");
        zzad zzadVar3 = new zzad();
        zzadVar3.zza(5);
        zzd = bVarA3.b(zzadVar3.zzb()).a();
    }

    private zzhk() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
