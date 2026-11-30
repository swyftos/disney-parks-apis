package com.google.android.gms.internal.mlkit_vision_common;

import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzgz implements d {
    static final zzgz zza = new zzgz();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;

    static {
        c.b bVarA = c.a(RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarA.b(zzaeVar.zzb()).a();
        c.b bVarA2 = c.a("durationMs");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarA2.b(zzaeVar2.zzb()).a();
        c.b bVarA3 = c.a("errorCode");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza(3);
        zzd = bVarA3.b(zzaeVar3.zzb()).a();
    }

    private zzgz() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
