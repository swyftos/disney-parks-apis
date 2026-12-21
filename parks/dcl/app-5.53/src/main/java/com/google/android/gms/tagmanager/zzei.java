package com.google.android.gms.tagmanager;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzei extends zzbq {
    private static final String ID = com.google.android.gms.internal.gtm.zza.RANDOM.toString();
    private static final String zzaix = com.google.android.gms.internal.gtm.zzb.MIN.toString();
    private static final String zzaiy = com.google.android.gms.internal.gtm.zzb.MAX.toString();

    public zzei() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zzgw() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.gtm.zzl zzb(Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        double dDoubleValue;
        double dDoubleValue2;
        com.google.android.gms.internal.gtm.zzl zzlVar = map.get(zzaix);
        com.google.android.gms.internal.gtm.zzl zzlVar2 = map.get(zzaiy);
        if (zzlVar == null || zzlVar == zzgj.zzkc() || zzlVar2 == null || zzlVar2 == zzgj.zzkc()) {
            dDoubleValue = FolioConstants.AMOUNT_ZERO;
            dDoubleValue2 = 2.147483647E9d;
        } else {
            zzgi zzgiVarZzd = zzgj.zzd(zzlVar);
            zzgi zzgiVarZzd2 = zzgj.zzd(zzlVar2);
            if (zzgiVarZzd == zzgj.zzka() || zzgiVarZzd2 == zzgj.zzka()) {
                dDoubleValue = FolioConstants.AMOUNT_ZERO;
                dDoubleValue2 = 2.147483647E9d;
            } else {
                dDoubleValue = zzgiVarZzd.doubleValue();
                dDoubleValue2 = zzgiVarZzd2.doubleValue();
                if (dDoubleValue > dDoubleValue2) {
                    dDoubleValue = FolioConstants.AMOUNT_ZERO;
                    dDoubleValue2 = 2.147483647E9d;
                }
            }
        }
        return zzgj.zzi(Long.valueOf(Math.round((Math.random() * (dDoubleValue2 - dDoubleValue)) + dDoubleValue)));
    }
}
