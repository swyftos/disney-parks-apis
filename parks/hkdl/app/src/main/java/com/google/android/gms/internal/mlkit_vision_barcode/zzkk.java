package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import lc0.c;
import lc0.d;
import lc0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzkk implements d {
    static final zzkk zza = new zzkk();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;
    private static final c zzf;
    private static final c zzg;
    private static final c zzh;
    private static final c zzi;
    private static final c zzj;
    private static final c zzk;

    static {
        c.b bVarA = c.a("durationMs");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarA.b(zzfaVar.zzb()).a();
        c.b bVarA2 = c.a("errorCode");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        zzc = bVarA2.b(zzfaVar2.zzb()).a();
        c.b bVarA3 = c.a("isColdCall");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(3);
        zzd = bVarA3.b(zzfaVar3.zzb()).a();
        c.b bVarA4 = c.a("autoManageModelOnBackground");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza(4);
        zze = bVarA4.b(zzfaVar4.zzb()).a();
        c.b bVarA5 = c.a("autoManageModelOnLowMemory");
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza(5);
        zzf = bVarA5.b(zzfaVar5.zzb()).a();
        c.b bVarA6 = c.a("isNnApiEnabled");
        zzfa zzfaVar6 = new zzfa();
        zzfaVar6.zza(6);
        zzg = bVarA6.b(zzfaVar6.zzb()).a();
        c.b bVarA7 = c.a("eventsCount");
        zzfa zzfaVar7 = new zzfa();
        zzfaVar7.zza(7);
        zzh = bVarA7.b(zzfaVar7.zzb()).a();
        c.b bVarA8 = c.a("otherErrors");
        zzfa zzfaVar8 = new zzfa();
        zzfaVar8.zza(8);
        zzi = bVarA8.b(zzfaVar8.zzb()).a();
        c.b bVarA9 = c.a("remoteConfigValueForAcceleration");
        zzfa zzfaVar9 = new zzfa();
        zzfaVar9.zza(9);
        zzj = bVarA9.b(zzfaVar9.zzb()).a();
        c.b bVarA10 = c.a("isAccelerated");
        zzfa zzfaVar10 = new zzfa();
        zzfaVar10.zza(10);
        zzk = bVarA10.b(zzfaVar10.zzb()).a();
    }

    private zzkk() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzqq zzqqVar = (zzqq) obj;
        e eVar = (e) obj2;
        eVar.add(zzb, zzqqVar.zze());
        eVar.add(zzc, zzqqVar.zza());
        eVar.add(zzd, zzqqVar.zzd());
        eVar.add(zze, zzqqVar.zzb());
        eVar.add(zzf, zzqqVar.zzc());
        eVar.add(zzg, (Object) null);
        eVar.add(zzh, (Object) null);
        eVar.add(zzi, (Object) null);
        eVar.add(zzj, (Object) null);
        eVar.add(zzk, (Object) null);
    }
}
