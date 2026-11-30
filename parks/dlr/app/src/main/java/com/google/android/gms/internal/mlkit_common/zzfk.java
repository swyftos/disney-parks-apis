package com.google.android.gms.internal.mlkit_common;

import java.io.IOException;
import kb0.c;
import kb0.d;
import kb0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzfk implements d {
    static final zzfk zza = new zzfk();
    private static final c zzb;
    private static final c zzc;
    private static final c zzd;

    static {
        c.b bVarA = c.a("modelType");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarA.b(zzayVar.zzb()).a();
        c.b bVarA2 = c.a("isSuccessful");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = bVarA2.b(zzayVar2.zzb()).a();
        c.b bVarA3 = c.a("modelName");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = bVarA3.b(zzayVar3.zzb()).a();
    }

    private zzfk() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzlo zzloVar = (zzlo) obj;
        e eVar = (e) obj2;
        eVar.add(zzb, zzloVar.zza());
        eVar.add(zzc, zzloVar.zzb());
        eVar.add(zzd, (Object) null);
    }
}
