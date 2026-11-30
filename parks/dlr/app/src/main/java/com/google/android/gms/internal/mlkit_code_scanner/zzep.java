package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import kb0.c;
import kb0.d;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
final class zzep implements d {
    static final zzep zza = new zzep();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;

    static {
        c.b bVarA = c.a("imageFormat");
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("originalImageSize");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
        c.b bVarA3 = c.a("compressedImageSize");
        zzad zzadVar3 = new zzad();
        zzadVar3.zza(3);
        zzd = bVarA3.b(zzadVar3.zzb()).a();
        c.b bVarA4 = c.a("isOdmlImage");
        zzad zzadVar4 = new zzad();
        zzadVar4.zza(4);
        zze = bVarA4.b(zzadVar4.zzb()).a();
    }

    private zzep() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
