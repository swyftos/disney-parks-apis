package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import sc0.c;
import sc0.d;

/* JADX INFO: loaded from: classes30.dex */
final class zzeu implements d {
    static final zzeu zza = new zzeu();
    private static final c zzb;
    private static final c zzc;

    static {
        c.b bVarA = c.a("eventType");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarA.b(zzaeVar.zzb()).a();
        c.b bVarA2 = c.a("errorCode");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarA2.b(zzaeVar2.zzb()).a();
    }

    private zzeu() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
