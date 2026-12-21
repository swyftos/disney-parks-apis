package com.google.android.gms.internal.gtm;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
public final class zzcg {
    private final long zzabf;
    private final int zzabg;
    private double zzabh;
    private long zzabi;
    private final Object zzabj;
    private final Clock zzsd;
    private final String zzup;

    private zzcg(int i, long j, String str, Clock clock) {
        this.zzabj = new Object();
        this.zzabg = 60;
        this.zzabh = 60;
        this.zzabf = 2000L;
        this.zzup = str;
        this.zzsd = clock;
    }

    public zzcg(String str, Clock clock) {
        this(60, 2000L, str, clock);
    }

    public final boolean zzfm() {
        synchronized (this.zzabj) {
            try {
                long jCurrentTimeMillis = this.zzsd.currentTimeMillis();
                double d = this.zzabh;
                int i = this.zzabg;
                if (d < i) {
                    double d2 = (jCurrentTimeMillis - this.zzabi) / this.zzabf;
                    if (d2 > FolioConstants.AMOUNT_ZERO) {
                        this.zzabh = Math.min(i, d + d2);
                    }
                }
                this.zzabi = jCurrentTimeMillis;
                double d3 = this.zzabh;
                if (d3 >= 1.0d) {
                    this.zzabh = d3 - 1.0d;
                    return true;
                }
                String str = this.zzup;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
                sb.append("Excessive ");
                sb.append(str);
                sb.append(" detected; call ignored.");
                zzch.zzac(sb.toString());
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
