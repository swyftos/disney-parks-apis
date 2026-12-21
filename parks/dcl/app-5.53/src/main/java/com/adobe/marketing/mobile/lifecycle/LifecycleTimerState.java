package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class LifecycleTimerState {
    private static final String SELF_LOG_TAG = "LifecycleTimerState";
    private AdobeCallback<Boolean> callback;
    private final String debugName;
    private Timer timer;
    private TimerTask timerTask;
    private long timeout = 0;
    private boolean isTimerRunning = false;
    private final Object timerMutex = new Object();

    LifecycleTimerState(String str) {
        this.debugName = str;
    }

    boolean isTimerRunning() {
        boolean z;
        synchronized (this.timerMutex) {
            try {
                z = this.timerTask != null && this.isTimerRunning;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    void startTimer(long j, AdobeCallback<Boolean> adobeCallback) {
        synchronized (this.timerMutex) {
            try {
                if (this.timerTask != null) {
                    Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Timer has already started.", new Object[0]);
                    return;
                }
                this.timeout = j;
                this.isTimerRunning = true;
                this.callback = adobeCallback;
                try {
                    this.timerTask = new TimerTask() { // from class: com.adobe.marketing.mobile.lifecycle.LifecycleTimerState.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            LifecycleTimerState.this.isTimerRunning = false;
                            if (LifecycleTimerState.this.callback != null) {
                                LifecycleTimerState.this.callback.call(Boolean.TRUE);
                            }
                        }
                    };
                    Timer timer = new Timer(this.debugName);
                    this.timer = timer;
                    timer.schedule(this.timerTask, j);
                    Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s timer scheduled having timeout %s ms", this.debugName, Long.valueOf(this.timeout));
                } catch (Exception e) {
                    Log.warning(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Error creating %s timer, failed with error: (%s)", this.debugName, e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void cancel() {
        synchronized (this.timerMutex) {
            Timer timer = this.timer;
            if (timer != null) {
                try {
                    timer.cancel();
                    Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s timer was canceled", this.debugName);
                } catch (Exception e) {
                    Log.warning(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Error cancelling %s timer, failed with error: (%s)", this.debugName, e);
                }
                this.timerTask = null;
                this.isTimerRunning = false;
            } else {
                this.isTimerRunning = false;
            }
            throw th;
        }
    }
}
