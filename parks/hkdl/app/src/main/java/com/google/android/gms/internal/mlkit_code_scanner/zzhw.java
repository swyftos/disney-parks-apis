package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.IOException;
import lc0.c;
import lc0.d;
import lc0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzhw implements d {
    static final zzhw zza = new zzhw();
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
    private static final c zzl;
    private static final c zzm;
    private static final c zzn;
    private static final c zzo;

    static {
        c.b bVarA = c.a("appId");
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("appVersion");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
        c.b bVarA3 = c.a("firebaseProjectId");
        zzad zzadVar3 = new zzad();
        zzadVar3.zza(3);
        zzd = bVarA3.b(zzadVar3.zzb()).a();
        c.b bVarA4 = c.a("mlSdkVersion");
        zzad zzadVar4 = new zzad();
        zzadVar4.zza(4);
        zze = bVarA4.b(zzadVar4.zzb()).a();
        c.b bVarA5 = c.a("tfliteSchemaVersion");
        zzad zzadVar5 = new zzad();
        zzadVar5.zza(5);
        zzf = bVarA5.b(zzadVar5.zzb()).a();
        c.b bVarA6 = c.a("gcmSenderId");
        zzad zzadVar6 = new zzad();
        zzadVar6.zza(6);
        zzg = bVarA6.b(zzadVar6.zzb()).a();
        c.b bVarA7 = c.a("apiKey");
        zzad zzadVar7 = new zzad();
        zzadVar7.zza(7);
        zzh = bVarA7.b(zzadVar7.zzb()).a();
        c.b bVarA8 = c.a("languages");
        zzad zzadVar8 = new zzad();
        zzadVar8.zza(8);
        zzi = bVarA8.b(zzadVar8.zzb()).a();
        c.b bVarA9 = c.a("mlSdkInstanceId");
        zzad zzadVar9 = new zzad();
        zzadVar9.zza(9);
        zzj = bVarA9.b(zzadVar9.zzb()).a();
        c.b bVarA10 = c.a("isClearcutClient");
        zzad zzadVar10 = new zzad();
        zzadVar10.zza(10);
        zzk = bVarA10.b(zzadVar10.zzb()).a();
        c.b bVarA11 = c.a("isStandaloneMlkit");
        zzad zzadVar11 = new zzad();
        zzadVar11.zza(11);
        zzl = bVarA11.b(zzadVar11.zzb()).a();
        c.b bVarA12 = c.a("isJsonLogging");
        zzad zzadVar12 = new zzad();
        zzadVar12.zza(12);
        zzm = bVarA12.b(zzadVar12.zzb()).a();
        c.b bVarA13 = c.a("buildLevel");
        zzad zzadVar13 = new zzad();
        zzadVar13.zza(13);
        zzn = bVarA13.b(zzadVar13.zzb()).a();
        c.b bVarA14 = c.a("optionalModuleVersion");
        zzad zzadVar14 = new zzad();
        zzadVar14.zza(14);
        zzo = bVarA14.b(zzadVar14.zzb()).a();
    }

    private zzhw() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzms zzmsVar = (zzms) obj;
        e eVar = (e) obj2;
        eVar.add(zzb, zzmsVar.zzg());
        eVar.add(zzc, zzmsVar.zzh());
        eVar.add(zzd, (Object) null);
        eVar.add(zze, zzmsVar.zzj());
        eVar.add(zzf, zzmsVar.zzk());
        eVar.add(zzg, (Object) null);
        eVar.add(zzh, (Object) null);
        eVar.add(zzi, zzmsVar.zza());
        eVar.add(zzj, zzmsVar.zzi());
        eVar.add(zzk, zzmsVar.zzb());
        eVar.add(zzl, zzmsVar.zzd());
        eVar.add(zzm, zzmsVar.zzc());
        eVar.add(zzn, zzmsVar.zze());
        eVar.add(zzo, zzmsVar.zzf());
    }
}
