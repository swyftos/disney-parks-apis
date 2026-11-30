package com.google.android.gms.internal.mlkit_vision_common;

import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzgk implements d {
    static final zzgk zza = new zzgk();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;

    static {
        c.b bVarA = c.a("languageOption");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(3);
        zzb = bVarA.b(zzaeVar.zzb()).a();
        c.b bVarA2 = c.a("isUsingLegacyApi");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(4);
        zzc = bVarA2.b(zzaeVar2.zzb()).a();
        c.b bVarA3 = c.a(LocationServicesSDKClientVersion.SDK_VERSION_NAME);
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza(5);
        zzd = bVarA3.b(zzaeVar3.zzb()).a();
    }

    private zzgk() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
