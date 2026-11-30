package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import sc0.c;
import sc0.d;
import sc0.e;

/* JADX INFO: loaded from: classes30.dex */
final class zzlg implements d {
    static final zzlg zza = new zzlg();
    private static final c zzb;

    static {
        c.b bVarA = c.a("errorCode");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarA.b(zzfaVar.zzb()).a();
    }

    private zzlg() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        ((e) obj2).add(zzb, ((zzru) obj).zza());
    }
}
