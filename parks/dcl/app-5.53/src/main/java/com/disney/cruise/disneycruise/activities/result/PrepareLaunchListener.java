package com.disney.cruise.disneycruise.activities.result;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.observer.ActivityResultObserver;
import kotlin.Metadata;

/* JADX INFO: compiled from: PrepareLaunchListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/result/PrepareLaunchListener;", "", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;", "listener", "", "createLaunch", "(Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface PrepareLaunchListener {
    void createLaunch(ActivityResultObserver.IntentListener listener);
}
