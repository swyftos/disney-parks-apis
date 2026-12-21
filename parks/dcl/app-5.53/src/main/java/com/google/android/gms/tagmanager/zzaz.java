package com.google.android.gms.tagmanager;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzaz extends zzgh {
    private static final String ID = com.google.android.gms.internal.gtm.zza.DATA_LAYER_WRITE.toString();
    private static final String VALUE = com.google.android.gms.internal.gtm.zzb.VALUE.toString();
    private static final String zzagi = com.google.android.gms.internal.gtm.zzb.CLEAR_PERSISTENT_DATA_LAYER_PREFIX.toString();
    private final DataLayer zzaed;

    public zzaz(DataLayer dataLayer) {
        super(ID, VALUE);
        this.zzaed = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzgh
    public final void zzd(Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        String strZzc;
        com.google.android.gms.internal.gtm.zzl zzlVar = map.get(VALUE);
        if (zzlVar != null && zzlVar != zzgj.zzjw()) {
            Object objZzh = zzgj.zzh(zzlVar);
            if (objZzh instanceof List) {
                for (Object obj : (List) objZzh) {
                    if (obj instanceof Map) {
                        this.zzaed.push((Map) obj);
                    }
                }
            }
        }
        com.google.android.gms.internal.gtm.zzl zzlVar2 = map.get(zzagi);
        if (zzlVar2 == null || zzlVar2 == zzgj.zzjw() || (strZzc = zzgj.zzc(zzlVar2)) == zzgj.zzkb()) {
            return;
        }
        this.zzaed.zzaq(strZzc);
    }
}
