package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import kb0.c;
import kb0.d;
import kb0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
