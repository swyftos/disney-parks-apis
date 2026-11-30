package com.looksery.sdk;

import android.os.SystemClock;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class TimestampConverter {
    private static final boolean DEBUG = false;
    private static final String TAG = "com.looksery.sdk.TimestampConverter";
    private String mTag;
    private boolean mHasComputedOffset = false;
    private boolean mOffsetCorrectionEnabled = true;
    private double mTimestampOffsetSeconds = 0.0d;

    public TimestampConverter(String str) {
        this.mTag = str + " timestamps";
    }

    public double convert(long j) {
        if (!this.mHasComputedOffset && this.mOffsetCorrectionEnabled && j > 0) {
            long j2 = j / Constants.Network.MAX_PAYLOAD_SIZE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jAbs = Math.abs(j2 - jElapsedRealtime);
            long j3 = j2 - jUptimeMillis;
            if (Math.abs(j3) < jAbs) {
                jAbs = Math.abs(j3);
            } else {
                jUptimeMillis = jElapsedRealtime;
            }
            if (Math.abs(j2 - jCurrentTimeMillis) >= jAbs) {
                jCurrentTimeMillis = jUptimeMillis;
            }
            this.mTimestampOffsetSeconds = (jElapsedRealtime - jCurrentTimeMillis) / 1000.0d;
            this.mHasComputedOffset = true;
        }
        return (j / 1.0E9d) + this.mTimestampOffsetSeconds;
    }

    public void reset() {
        this.mHasComputedOffset = false;
    }

    public void setOffsetCorrectionEnabled(boolean z) {
        this.mOffsetCorrectionEnabled = z;
        if (!z) {
            this.mTimestampOffsetSeconds = 0.0d;
        }
        reset();
    }
}
