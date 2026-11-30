package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import kb0.c;
import kb0.d;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
final class zzfm implements d {
    static final zzfm zza = new zzfm();
    private static final c zzb;
    private static final c zzc;

    static {
        c.b bVarA = c.a("deviceInfos");
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("errorInfo");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
    }

    private zzfm() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
