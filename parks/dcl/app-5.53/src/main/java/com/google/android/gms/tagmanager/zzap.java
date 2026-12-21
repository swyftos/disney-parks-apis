package com.google.android.gms.tagmanager;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzap implements zzaq {
    private final /* synthetic */ DataLayer zzafv;

    zzap(DataLayer dataLayer) {
        this.zzafv = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzaq
    public final void zzc(List<DataLayer.zza> list) {
        for (DataLayer.zza zzaVar : list) {
            this.zzafv.zze(DataLayer.zzg(zzaVar.mKey, zzaVar.mValue));
        }
        this.zzafv.zzafu.countDown();
    }
}
