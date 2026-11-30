package com.google.android.gms.internal.mlkit_common;

import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzkm implements d {
    static final zzkm zza = new zzkm();

    static {
        c.b bVarA = c.a(RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        bVarA.b(zzayVar.zzb()).a();
        c.b bVarA2 = c.a("durationMs");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        bVarA2.b(zzayVar2.zzb()).a();
        c.b bVarA3 = c.a("errorCode");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        bVarA3.b(zzayVar3.zzb()).a();
    }

    private zzkm() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
