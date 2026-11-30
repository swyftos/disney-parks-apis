package com.newrelic.agent.android.sessionReplay;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class Debouncer {
    private static final long DEBOUNCE_TIME_IN_MS = 64;
    private static final long MAX_DELAY_THRESHOLD_NS = TimeUnit.MILLISECONDS.toNanos(1000);
    private long lastTimeRecordWasPerformed = 0;
    private boolean firstRequest = true;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final long maxRecordDelayInNs = MAX_DELAY_THRESHOLD_NS;

    public Debouncer(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeRunnable(Runnable runnable) {
        runnable.run();
        this.lastTimeRecordWasPerformed = System.nanoTime();
    }

    public void cancel() {
        this.handler.removeCallbacksAndMessages(null);
    }

    public void debounce(final Runnable runnable) {
        if (this.firstRequest) {
            this.lastTimeRecordWasPerformed = System.nanoTime();
            this.firstRequest = false;
        }
        this.handler.removeCallbacksAndMessages(null);
        if (System.nanoTime() - this.lastTimeRecordWasPerformed >= this.maxRecordDelayInNs) {
            executeRunnable(runnable);
        } else {
            this.handler.postDelayed(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.executeRunnable(runnable);
                }
            }, DEBOUNCE_TIME_IN_MS);
        }
    }
}
