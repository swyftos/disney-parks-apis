package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzcv {
    private long startTime;
    private final Clock zzsd;

    public zzcv(Clock clock) {
        Preconditions.checkNotNull(clock);
        this.zzsd = clock;
    }

    public zzcv(Clock clock, long j) {
        Preconditions.checkNotNull(clock);
        this.zzsd = clock;
        this.startTime = j;
    }

    public final void start() {
        this.startTime = this.zzsd.elapsedRealtime();
    }

    public final void clear() {
        this.startTime = 0L;
    }

    public final boolean zzj(long j) {
        return this.startTime == 0 || this.zzsd.elapsedRealtime() - this.startTime > j;
    }
}
