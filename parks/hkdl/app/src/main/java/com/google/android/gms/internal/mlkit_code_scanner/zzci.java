package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzci implements d {
    static final zzci zza = new zzci();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;
    private static final c zzf;
    private static final c zzg;
    private static final c zzh;
    private static final c zzi;

    static {
        c.b bVarA = c.a("errorCode");
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("imageInfo");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
        c.b bVarA3 = c.a("isColdCall");
        zzad zzadVar3 = new zzad();
        zzadVar3.zza(3);
        zzd = bVarA3.b(zzadVar3.zzb()).a();
        c.b bVarA4 = c.a("options");
        zzad zzadVar4 = new zzad();
        zzadVar4.zza(4);
        zze = bVarA4.b(zzadVar4.zzb()).a();
        c.b bVarA5 = c.a("documentPresenceConfidence");
        zzad zzadVar5 = new zzad();
        zzadVar5.zza(5);
        zzf = bVarA5.b(zzadVar5.zzb()).a();
        c.b bVarA6 = c.a("documentCornerConfidence");
        zzad zzadVar6 = new zzad();
        zzadVar6.zza(6);
        zzg = bVarA6.b(zzadVar6.zzb()).a();
        c.b bVarA7 = c.a("documentRotationSuggestionDegrees");
        zzad zzadVar7 = new zzad();
        zzadVar7.zza(7);
        zzh = bVarA7.b(zzadVar7.zzb()).a();
        c.b bVarA8 = c.a("documentRotationSuggestionConfidence");
        zzad zzadVar8 = new zzad();
        zzadVar8.zza(8);
        zzi = bVarA8.b(zzadVar8.zzb()).a();
    }

    private zzci() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
