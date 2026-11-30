package com.google.android.gms.internal.mlkit_common;

import java.io.IOException;
import sc0.c;
import sc0.d;

/* JADX INFO: loaded from: classes30.dex */
final class zzhk implements d {
    static final zzhk zza = new zzhk();

    static {
        c.b bVarA = c.a("handwritingRecognitionStrategy");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        bVarA.b(zzayVar.zzb()).a();
        c.b bVarA2 = c.a("recognitionSchedulingStrategy");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        bVarA2.b(zzayVar2.zzb()).a();
    }

    private zzhk() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
