package com.newrelic.agent.android.sessionReplay;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class Debouncer {
    private static final long DEBOUNCE_TIME_IN_MS = 64;
    private static final long MAX_DELAY_THRESHOLD_NS = TimeUnit.MILLISECONDS.toNanos(1000);
    private long lastTimeRecordWasPerformed = 0;
    private boolean firstRequest = true;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final long maxRecordDelayInNs = MAX_DELAY_THRESHOLD_NS;

    public Debouncer(boolean z) {
    }

    public void debounce(final Runnable runnable) {
        if (this.firstRequest) {
            this.lastTimeRecordWasPerformed = System.nanoTime();
            this.firstRequest = false;
        }
        this.handler.removeCallbacksAndMessages(null);
        if (System.nanoTime() - this.lastTimeRecordWasPerformed >= this.maxRecordDelayInNs) {
            m623x60ccbcf7(runnable);
        } else {
            this.handler.postDelayed(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.Debouncer$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m623x60ccbcf7(runnable);
                }
            }, DEBOUNCE_TIME_IN_MS);
        }
    }

    public void cancel() {
        this.handler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: executeRunnable, reason: merged with bridge method [inline-methods] */
    public void m623x60ccbcf7(Runnable runnable) {
        runnable.run();
        this.lastTimeRecordWasPerformed = System.nanoTime();
    }
}
