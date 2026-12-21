package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
public final class zzba extends zzan {
    private final zzq zzsu;

    zzba(zzap zzapVar) {
        super(zzapVar);
        this.zzsu = new zzq();
    }

    @Override // com.google.android.gms.internal.gtm.zzan
    protected final void zzaw() {
        zzcq().zzat().zzb(this.zzsu);
        zzda zzdaVarZzcu = zzcu();
        String strZzaz = zzdaVarZzcu.zzaz();
        if (strZzaz != null) {
            this.zzsu.setAppName(strZzaz);
        }
        String strZzba = zzdaVarZzcu.zzba();
        if (strZzba != null) {
            this.zzsu.setAppVersion(strZzba);
        }
    }

    public final zzq zzdv() {
        zzdb();
        return this.zzsu;
    }
}
