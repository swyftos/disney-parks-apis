package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import sc0.c;
import sc0.d;
import sc0.e;

/* JADX INFO: loaded from: classes30.dex */
final class zziw implements d {
    static final zziw zza = new zziw();
    private static final c zzb;

    static {
        c.b bVarA = c.a("format");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarA.b(zzfaVar.zzb()).a();
    }

    private zziw() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        ((e) obj2).add(zzb, ((zzvz) obj).zza());
    }
}
