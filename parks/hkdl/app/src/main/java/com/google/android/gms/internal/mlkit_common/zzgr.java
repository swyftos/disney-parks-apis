package com.google.android.gms.internal.mlkit_common;

import java.io.IOException;
import lc0.c;
import lc0.d;
import lc0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzgr implements d {
    static final zzgr zza = new zzgr();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;
    private static final c zze;
    private static final c zzf;
    private static final c zzg;
    private static final c zzh;
    private static final c zzi;
    private static final c zzj;

    static {
        c.b bVarA = c.a("name");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarA.b(zzayVar.zzb()).a();
        c.b bVarA2 = c.a("version");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = bVarA2.b(zzayVar2.zzb()).a();
        c.b bVarA3 = c.a("source");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = bVarA3.b(zzayVar3.zzb()).a();
        c.b bVarA4 = c.a("uri");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        zze = bVarA4.b(zzayVar4.zzb()).a();
        c.b bVarA5 = c.a("hash");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        zzf = bVarA5.b(zzayVar5.zzb()).a();
        c.b bVarA6 = c.a("modelType");
        zzay zzayVar6 = new zzay();
        zzayVar6.zza(6);
        zzg = bVarA6.b(zzayVar6.zzb()).a();
        c.b bVarA7 = c.a("size");
        zzay zzayVar7 = new zzay();
        zzayVar7.zza(7);
        zzh = bVarA7.b(zzayVar7.zzb()).a();
        c.b bVarA8 = c.a("hasLabelMap");
        zzay zzayVar8 = new zzay();
        zzayVar8.zza(8);
        zzi = bVarA8.b(zzayVar8.zzb()).a();
        c.b bVarA9 = c.a("isManifestModel");
        zzay zzayVar9 = new zzay();
        zzayVar9.zza(9);
        zzj = bVarA9.b(zzayVar9.zzb()).a();
    }

    private zzgr() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zznh zznhVar = (zznh) obj;
        e eVar = (e) obj2;
        eVar.add(zzb, zznhVar.zzd());
        eVar.add(zzc, (Object) null);
        eVar.add(zzd, zznhVar.zzb());
        eVar.add(zze, (Object) null);
        eVar.add(zzf, zznhVar.zzc());
        eVar.add(zzg, zznhVar.zza());
        eVar.add(zzh, (Object) null);
        eVar.add(zzi, (Object) null);
        eVar.add(zzj, (Object) null);
    }
}
