package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: InitializationCallbackHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/InitializationCallbackHolder;", "", "Lcom/disney/id/android/OneIDState;", "state", "", "reportState", "(Lcom/disney/id/android/OneIDState;)V", "Lcom/disney/id/android/OneIDStateCallback;", "getStateCallback", "()Lcom/disney/id/android/OneIDStateCallback;", "setStateCallback", "(Lcom/disney/id/android/OneIDStateCallback;)V", "stateCallback", "getCurrentState", "()Lcom/disney/id/android/OneIDState;", "setCurrentState", "currentState", "Lcom/disney/id/android/tracker/TrackerEventKey;", "getTrackerEventKey", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "setTrackerEventKey", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "trackerEventKey", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface InitializationCallbackHolder {
    OneIDState getCurrentState();

    TrackerEventKey getTrackerEventKey();

    void reportState(OneIDState state);

    void setCurrentState(OneIDState oneIDState);

    void setStateCallback(OneIDStateCallback oneIDStateCallback);

    void setTrackerEventKey(TrackerEventKey trackerEventKey);
}
