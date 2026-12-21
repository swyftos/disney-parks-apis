package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
final class zzas extends zzbq {
    private static final String ID = com.google.android.gms.internal.gtm.zza.CUSTOM_VAR.toString();
    private static final String NAME = com.google.android.gms.internal.gtm.zzb.NAME.toString();
    private static final String zzafw = com.google.android.gms.internal.gtm.zzb.DEFAULT_VALUE.toString();
    private final DataLayer zzaed;

    public zzas(DataLayer dataLayer) {
        super(ID, NAME);
        this.zzaed = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zzgw() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.gtm.zzl zzb(Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        Object obj = this.zzaed.get(zzgj.zzc(map.get(NAME)));
        if (obj == null) {
            com.google.android.gms.internal.gtm.zzl zzlVar = map.get(zzafw);
            return zzlVar != null ? zzlVar : zzgj.zzkc();
        }
        return zzgj.zzi(obj);
    }
}
