package com.google.android.gms.internal.mlkit_code_scanner;

import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzee implements d {
    static final zzee zza = new zzee();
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
        c.b bVarA = c.a(LocationServicesSDKClientVersion.SDK_VERSION_NAME);
        zzad zzadVar = new zzad();
        zzadVar.zza(1);
        zzb = bVarA.b(zzadVar.zzb()).a();
        c.b bVarA2 = c.a("osBuild");
        zzad zzadVar2 = new zzad();
        zzadVar2.zza(2);
        zzc = bVarA2.b(zzadVar2.zzb()).a();
        c.b bVarA3 = c.a("brand");
        zzad zzadVar3 = new zzad();
        zzadVar3.zza(3);
        zzd = bVarA3.b(zzadVar3.zzb()).a();
        c.b bVarA4 = c.a("device");
        zzad zzadVar4 = new zzad();
        zzadVar4.zza(4);
        zze = bVarA4.b(zzadVar4.zzb()).a();
        c.b bVarA5 = c.a("hardware");
        zzad zzadVar5 = new zzad();
        zzadVar5.zza(5);
        zzf = bVarA5.b(zzadVar5.zzb()).a();
        c.b bVarA6 = c.a("manufacturer");
        zzad zzadVar6 = new zzad();
        zzadVar6.zza(6);
        zzg = bVarA6.b(zzadVar6.zzb()).a();
        c.b bVarA7 = c.a("model");
        zzad zzadVar7 = new zzad();
        zzadVar7.zza(7);
        zzh = bVarA7.b(zzadVar7.zzb()).a();
        c.b bVarA8 = c.a("product");
        zzad zzadVar8 = new zzad();
        zzadVar8.zza(8);
        zzi = bVarA8.b(zzadVar8.zzb()).a();
        c.b bVarA9 = c.a("soc");
        zzad zzadVar9 = new zzad();
        zzadVar9.zza(9);
        zzj = bVarA9.b(zzadVar9.zzb()).a();
        c.b bVarA10 = c.a("socMetaBuildId");
        zzad zzadVar10 = new zzad();
        zzadVar10.zza(10);
        zzk = bVarA10.b(zzadVar10.zzb()).a();
    }

    private zzee() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
