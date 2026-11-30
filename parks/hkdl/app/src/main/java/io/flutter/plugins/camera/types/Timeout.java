package io.flutter.plugins.camera.types;

import android.os.SystemClock;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class Timeout {
    private final long timeStarted = SystemClock.elapsedRealtime();
    private final long timeoutMs;

    private Timeout(long j) {
        this.timeoutMs = j;
    }

    public static Timeout create(long j) {
        return new Timeout(j);
    }

    public boolean getIsExpired() {
        return SystemClock.elapsedRealtime() - this.timeStarted > this.timeoutMs;
    }
}
