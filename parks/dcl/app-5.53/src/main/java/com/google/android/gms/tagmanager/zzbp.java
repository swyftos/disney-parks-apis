package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
final class zzbp extends zzbq {
    private static final String ID = com.google.android.gms.internal.gtm.zza.EVENT.toString();
    private final zzfb zzaee;

    public zzbp(zzfb zzfbVar) {
        super(ID, new String[0]);
        this.zzaee = zzfbVar;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zzgw() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.gtm.zzl zzb(Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        String strZzjf = this.zzaee.zzjf();
        if (strZzjf == null) {
            return zzgj.zzkc();
        }
        return zzgj.zzi(strZzjf);
    }
}
