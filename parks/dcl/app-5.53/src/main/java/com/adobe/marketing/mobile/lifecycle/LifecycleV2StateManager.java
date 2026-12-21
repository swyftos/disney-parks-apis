package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.Log;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class LifecycleV2StateManager {
    private static final String SELF_LOG_TAG = "LifecycleV2StateManager";
    private AdobeCallback<Boolean> cancelableCallback;
    private State currentState;
    private final Object stateUpdatesMutex = new Object();
    private final LifecycleTimerState updateTimer = new LifecycleTimerState("ADBLifecycleStateManager");

    enum State {
        START("start"),
        PAUSE("pause");

        private final String value;

        State(String str) {
            this.value = str;
        }
    }

    LifecycleV2StateManager() {
    }

    void updateState(State state, AdobeCallback<Boolean> adobeCallback) {
        if (adobeCallback == null || state == null) {
            return;
        }
        synchronized (this.stateUpdatesMutex) {
            try {
                if (this.updateTimer.isTimerRunning()) {
                    if (State.START.equals(state)) {
                        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Consecutive pause-start state update detected, ignoring.", new Object[0]);
                        cancelTimer();
                        adobeCallback.call(Boolean.FALSE);
                    } else if (State.PAUSE.equals(state)) {
                        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "New pause state update received while waiting, restarting the count.", new Object[0]);
                        restartTimer(state, adobeCallback);
                    }
                    return;
                }
                State state2 = this.currentState;
                if (state2 == state) {
                    Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Consecutive %s state update received, ignoring.", state2);
                    adobeCallback.call(Boolean.FALSE);
                    return;
                }
                if (State.PAUSE.equals(state)) {
                    Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "New pause state update received, waiting for %s (ms) before updating.", Integer.valueOf(AnalyticsConstants.Default.DEFAULT_LAUNCH_DEEPLINK_DATA_WAIT_TIMEOUT));
                    startTimer(state, adobeCallback);
                } else {
                    Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "New start state update received.", new Object[0]);
                    this.currentState = state;
                    adobeCallback.call(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void startTimer(final State state, final AdobeCallback<Boolean> adobeCallback) {
        this.cancelableCallback = adobeCallback;
        this.updateTimer.startTimer(500L, new AdobeCallback() { // from class: com.adobe.marketing.mobile.lifecycle.LifecycleV2StateManager$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                LifecycleV2StateManager.m363$r8$lambda$22t3t0yDIr416ynb0gKk_SmZAI(this.f$0, state, adobeCallback, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$22t3t0yDI-r416ynb0gKk_SmZAI, reason: not valid java name */
    public static /* synthetic */ void m363$r8$lambda$22t3t0yDIr416ynb0gKk_SmZAI(LifecycleV2StateManager lifecycleV2StateManager, State state, AdobeCallback adobeCallback, Boolean bool) {
        synchronized (lifecycleV2StateManager.stateUpdatesMutex) {
            lifecycleV2StateManager.currentState = state;
            lifecycleV2StateManager.updateTimer.cancel();
            adobeCallback.call(Boolean.TRUE);
            lifecycleV2StateManager.cancelableCallback = null;
        }
    }

    private void restartTimer(State state, AdobeCallback<Boolean> adobeCallback) {
        cancelTimer();
        startTimer(state, adobeCallback);
    }

    private void cancelTimer() {
        AdobeCallback<Boolean> adobeCallback = this.cancelableCallback;
        if (adobeCallback != null) {
            adobeCallback.call(Boolean.FALSE);
            this.cancelableCallback = null;
        }
        this.updateTimer.cancel();
    }
}
