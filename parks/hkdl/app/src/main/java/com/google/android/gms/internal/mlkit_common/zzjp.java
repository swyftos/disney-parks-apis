package com.google.android.gms.internal.mlkit_common;

import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzjp implements d {
    static final zzjp zza = new zzjp();

    static {
        c.b bVarA = c.a("languageOption");
        zzay zzayVar = new zzay();
        zzayVar.zza(3);
        bVarA.b(zzayVar.zzb()).a();
        c.b bVarA2 = c.a("isUsingLegacyApi");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(4);
        bVarA2.b(zzayVar2.zzb()).a();
        c.b bVarA3 = c.a(LocationServicesSDKClientVersion.SDK_VERSION_NAME);
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(5);
        bVarA3.b(zzayVar3.zzb()).a();
    }

    private zzjp() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
