package com.assaabloy.mobilekeys.api.ble.filter;

import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class AmnesiacArmaSignalFilter extends ArmaSignalFilter {
    public static final long SIGNAL_FILTER_RESET_TIME = 2000;
    private long mLastEventTime;
    private final long mMemorySpan;

    public AmnesiacArmaSignalFilter(long j) {
        this.mMemorySpan = j;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.ArmaSignalFilter, com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.mLastEventTime >= this.mMemorySpan) {
            set(d);
        } else {
            d = super.filter(d);
        }
        this.mLastEventTime = jElapsedRealtime;
        return d;
    }

    public AmnesiacArmaSignalFilter(double d, long j) {
        super(d);
        this.mMemorySpan = j;
    }
}
