package com.google.android.gms.internal.mlkit_common;

import java.io.IOException;
import kb0.c;
import kb0.d;
import kb0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzgk implements d {
    static final zzgk zza = new zzgk();
    private static final c zzb;

    static {
        c.b bVarA = c.a("api");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarA.b(zzayVar.zzb()).a();
    }

    private zzgk() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        ((e) obj2).add(zzb, ((zzmp) obj).zza());
    }
}
