package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import lc0.c;
import lc0.d;
import lc0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzoe implements d {
    static final zzoe zza = new zzoe();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;
    private static final c zzf;
    private static final c zzg;

    static {
        c.b bVarA = c.a("appName");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarA.b(zzfaVar.zzb()).a();
        c.b bVarA2 = c.a("sessionId");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        zzc = bVarA2.b(zzfaVar2.zzb()).a();
        c.b bVarA3 = c.a("startZoomLevel");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(3);
        zzd = bVarA3.b(zzfaVar3.zzb()).a();
        c.b bVarA4 = c.a("endZoomLevel");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza(4);
        zze = bVarA4.b(zzfaVar4.zzb()).a();
        c.b bVarA5 = c.a("durationMs");
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza(5);
        zzf = bVarA5.b(zzfaVar5.zzb()).a();
        c.b bVarA6 = c.a("predictedArea");
        zzfa zzfaVar6 = new zzfa();
        zzfaVar6.zza(6);
        zzg = bVarA6.b(zzfaVar6.zzb()).a();
    }

    private zzoe() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzut zzutVar = (zzut) obj;
        e eVar = (e) obj2;
        eVar.add(zzb, zzutVar.zze());
        eVar.add(zzc, zzutVar.zzf());
        eVar.add(zzd, zzutVar.zzc());
        eVar.add(zze, zzutVar.zzb());
        eVar.add(zzf, zzutVar.zzd());
        eVar.add(zzg, zzutVar.zza());
    }
}
