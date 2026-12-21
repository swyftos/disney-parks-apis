package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimerState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/TimerState;", "", "debugName", "", "(Ljava/lang/String;)V", "isTimerRunning", "", "timer", "Ljava/util/Timer;", "timerMutex", "cancel", "", "startTimer", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "", "callback", "Lcom/adobe/marketing/mobile/AdobeCallback;", "Companion", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nTimerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerState.kt\ncom/adobe/marketing/mobile/analytics/internal/TimerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
public final class TimerState {
    private static final String CLASS_NAME = "TimerState";
    private final String debugName;
    private boolean isTimerRunning;
    private Timer timer;
    private final Object timerMutex;

    public TimerState(String str) {
        Intrinsics.checkNotNullParameter(str, "debugName");
        this.debugName = str;
        this.timerMutex = new Object();
    }

    public final boolean isTimerRunning() {
        boolean z;
        synchronized (this.timerMutex) {
            z = this.isTimerRunning;
        }
        return z;
    }

    public static /* synthetic */ void startTimer$default(TimerState timerState, long j, AdobeCallback adobeCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        timerState.startTimer(j, adobeCallback);
    }

    public final void startTimer(long timeout, final AdobeCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.timerMutex) {
            if (this.isTimerRunning) {
                Log.debug("Analytics", CLASS_NAME, "Timer has already started.", new Object[0]);
                return;
            }
            this.isTimerRunning = true;
            try {
                Timer timer = new Timer(this.debugName);
                this.timer = timer;
                timer.schedule(new TimerTask() { // from class: com.adobe.marketing.mobile.analytics.internal.TimerState$startTimer$1$1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        this.this$0.isTimerRunning = false;
                        callback.call(Boolean.TRUE);
                    }
                }, timeout);
                Log.trace("Analytics", CLASS_NAME, "%s timer scheduled having timeout %s ms", this.debugName, Long.valueOf(timeout));
            } catch (Exception e) {
                Log.warning("Analytics", CLASS_NAME, "Error creating %s timer, failed with error: (%s)", this.debugName, e);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void cancel() {
        synchronized (this.timerMutex) {
            try {
                try {
                    Timer timer = this.timer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    Log.trace("Analytics", CLASS_NAME, "%s timer was canceled", this.debugName);
                } catch (Exception e) {
                    Log.warning("Analytics", CLASS_NAME, "Error cancelling %s timer, failed with error: (%s)", this.debugName, e);
                }
                this.isTimerRunning = false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
