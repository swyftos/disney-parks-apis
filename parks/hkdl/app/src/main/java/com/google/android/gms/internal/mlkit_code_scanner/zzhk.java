package com.google.android.gms.internal.mlkit_code_scanner;

import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
        c.b bVarA3 = c.a(LocationServicesSDKClientVersion.SDK_VERSION_NAME);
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
