package com.google.android.gms.tagmanager;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzfl implements zzej {
    private final long zzabf;
    private final int zzabg;
    private double zzabh;
    private final Object zzabj;
    private long zzakm;
    private final Clock zzsd;

    private zzfl(int i, long j) {
        this.zzabj = new Object();
        this.zzabg = 60;
        this.zzabh = 60;
        this.zzabf = 2000L;
        this.zzsd = DefaultClock.getInstance();
    }

    public zzfl() {
        this(60, 2000L);
    }

    @Override // com.google.android.gms.tagmanager.zzej
    public final boolean zzfm() {
        synchronized (this.zzabj) {
            try {
                long jCurrentTimeMillis = this.zzsd.currentTimeMillis();
                double d = this.zzabh;
                int i = this.zzabg;
                if (d < i) {
                    double d2 = (jCurrentTimeMillis - this.zzakm) / this.zzabf;
                    if (d2 > FolioConstants.AMOUNT_ZERO) {
                        this.zzabh = Math.min(i, d + d2);
                    }
                }
                this.zzakm = jCurrentTimeMillis;
                double d3 = this.zzabh;
                if (d3 >= 1.0d) {
                    this.zzabh = d3 - 1.0d;
                    return true;
                }
                zzdi.zzac("No more tokens available.");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
