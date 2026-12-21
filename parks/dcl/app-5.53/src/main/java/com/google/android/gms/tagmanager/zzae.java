package com.google.android.gms.tagmanager;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzae implements zzdh<com.google.android.gms.internal.gtm.zzk> {
    private final /* synthetic */ zzy zzafg;

    private zzae(zzy zzyVar) {
        this.zzafg = zzyVar;
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final void zzhj() {
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final void zzs(int i) {
        if (i == zzcz.zzahw) {
            this.zzafg.zzaex.zzhn();
        }
        synchronized (this.zzafg) {
            try {
                if (!this.zzafg.isReady()) {
                    if (this.zzafg.zzafa != null) {
                        zzy zzyVar = this.zzafg;
                        zzyVar.setResult(zzyVar.zzafa);
                    } else {
                        zzy zzyVar2 = this.zzafg;
                        zzyVar2.setResult(zzyVar2.createFailedResult(Status.RESULT_TIMEOUT));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zzafg.zzk(this.zzafg.zzaex.zzhm());
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final /* synthetic */ void zze(com.google.android.gms.internal.gtm.zzk zzkVar) {
        com.google.android.gms.internal.gtm.zzk zzkVar2 = zzkVar;
        this.zzafg.zzaex.zzho();
        synchronized (this.zzafg) {
            try {
                if (zzkVar2.zzqk == null) {
                    if (this.zzafg.zzafc.zzqk == null) {
                        zzdi.zzav("Current resource is null; network resource is also null");
                        this.zzafg.zzk(this.zzafg.zzaex.zzhm());
                        return;
                    }
                    zzkVar2.zzqk = this.zzafg.zzafc.zzqk;
                }
                zzy zzyVar = this.zzafg;
                zzyVar.zza(zzkVar2, zzyVar.zzsd.currentTimeMillis(), false);
                long j = this.zzafg.zzaeh;
                StringBuilder sb = new StringBuilder(58);
                sb.append("setting refresh time to current time: ");
                sb.append(j);
                zzdi.zzab(sb.toString());
                if (!this.zzafg.zzhi()) {
                    this.zzafg.zza(zzkVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* synthetic */ zzae(zzy zzyVar, zzz zzzVar) {
        this(zzyVar);
    }
}
