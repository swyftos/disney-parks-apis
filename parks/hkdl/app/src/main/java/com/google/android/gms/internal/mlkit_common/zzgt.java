package com.google.android.gms.internal.mlkit_common;

import java.io.IOException;
import lc0.c;
import lc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzgt implements d {
    static final zzgt zza = new zzgt();

    static {
        c.b bVarA = c.a("isChargingRequired");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        bVarA.b(zzayVar.zzb()).a();
        c.b bVarA2 = c.a("isWifiRequired");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        bVarA2.b(zzayVar2.zzb()).a();
        c.b bVarA3 = c.a("isDeviceIdleRequired");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        bVarA3.b(zzayVar3.zzb()).a();
        c.b bVarA4 = c.a("canDownloadInBackground");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        bVarA4.b(zzayVar4.zzb()).a();
    }

    private zzgt() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
