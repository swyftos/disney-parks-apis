package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitializationCallbackHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/OneIDInitializationCallbackHolder;", "Lcom/disney/id/android/InitializationCallbackHolder;", "<init>", "()V", "Lcom/disney/id/android/OneIDState;", "state", "", "reportState", "(Lcom/disney/id/android/OneIDState;)V", "currentState", "Lcom/disney/id/android/OneIDState;", "getCurrentState", "()Lcom/disney/id/android/OneIDState;", "setCurrentState", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "getTrackerEventKey", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "setTrackerEventKey", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "Lcom/disney/id/android/OneIDStateCallback;", "stateCallback", "Lcom/disney/id/android/OneIDStateCallback;", "getStateCallback", "()Lcom/disney/id/android/OneIDStateCallback;", "setStateCallback", "(Lcom/disney/id/android/OneIDStateCallback;)V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OneIDInitializationCallbackHolder implements InitializationCallbackHolder {
    private OneIDState currentState = OneIDState.Initializing;
    private TrackerEventKey trackerEventKey;

    public OneIDStateCallback getStateCallback() {
        return null;
    }

    @Override // com.disney.id.android.InitializationCallbackHolder
    public void setStateCallback(OneIDStateCallback oneIDStateCallback) {
    }

    @Override // com.disney.id.android.InitializationCallbackHolder
    public OneIDState getCurrentState() {
        return this.currentState;
    }

    @Override // com.disney.id.android.InitializationCallbackHolder
    public void setCurrentState(OneIDState oneIDState) {
        Intrinsics.checkNotNullParameter(oneIDState, "<set-?>");
        this.currentState = oneIDState;
    }

    @Override // com.disney.id.android.InitializationCallbackHolder
    public TrackerEventKey getTrackerEventKey() {
        return this.trackerEventKey;
    }

    @Override // com.disney.id.android.InitializationCallbackHolder
    public void setTrackerEventKey(TrackerEventKey trackerEventKey) {
        this.trackerEventKey = trackerEventKey;
    }

    @Override // com.disney.id.android.InitializationCallbackHolder
    public void reportState(OneIDState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setCurrentState(state);
        getStateCallback();
        if (state == OneIDState.PermanentFailure || state == OneIDState.Ready) {
            setStateCallback(null);
        }
    }
}
