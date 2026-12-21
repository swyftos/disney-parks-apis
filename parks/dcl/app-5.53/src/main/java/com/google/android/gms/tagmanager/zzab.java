package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzab implements zzac {
    private final /* synthetic */ zzy zzafg;
    private Long zzafh;
    private final /* synthetic */ boolean zzafi;

    zzab(zzy zzyVar, boolean z) {
        this.zzafg = zzyVar;
        this.zzafi = z;
    }

    @Override // com.google.android.gms.tagmanager.zzac
    public final boolean zzb(Container container) {
        if (!this.zzafi) {
            return !container.isDefault();
        }
        long lastRefreshTime = container.getLastRefreshTime();
        if (this.zzafh == null) {
            this.zzafh = Long.valueOf(this.zzafg.zzaex.zzhl());
        }
        return lastRefreshTime + this.zzafh.longValue() >= this.zzafg.zzsd.currentTimeMillis();
    }
}
