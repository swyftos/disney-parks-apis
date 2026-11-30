package com.google.android.gms.internal.mlkit_vision_barcode;

import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zznv implements d {
    static final zznv zza = new zznv();

    static {
        c.b bVarA = c.a("languageOption");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(3);
        bVarA.b(zzfaVar.zzb()).a();
        c.b bVarA2 = c.a("isUsingLegacyApi");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(4);
        bVarA2.b(zzfaVar2.zzb()).a();
        c.b bVarA3 = c.a(LocationServicesSDKClientVersion.SDK_VERSION_NAME);
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(5);
        bVarA3.b(zzfaVar3.zzb()).a();
    }

    private zznv() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
