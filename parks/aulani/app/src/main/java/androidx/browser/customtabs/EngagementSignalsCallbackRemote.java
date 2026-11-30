package androidx.browser.customtabs;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.IEngagementSignalsCallback;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
final class EngagementSignalsCallbackRemote implements EngagementSignalsCallback {
    private static final String TAG = "EngagementSigsCallbkRmt";
    private final IEngagementSignalsCallback mCallbackBinder;

    private EngagementSignalsCallbackRemote(IEngagementSignalsCallback r1) {
        this.mCallbackBinder = r1;
    }

    static EngagementSignalsCallbackRemote fromBinder(IBinder r1) {
        return new EngagementSignalsCallbackRemote(IEngagementSignalsCallback.Stub.asInterface(r1));
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public void onVerticalScrollEvent(boolean r1, Bundle r2) {
        this.mCallbackBinder.onVerticalScrollEvent(r1, r2);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e(TAG, "RemoteException during IEngagementSignalsCallback transaction");
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public void onGreatestScrollPercentageIncreased(int r1, Bundle r2) {
        this.mCallbackBinder.onGreatestScrollPercentageIncreased(r1, r2);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e(TAG, "RemoteException during IEngagementSignalsCallback transaction");
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public void onSessionEnded(boolean r1, Bundle r2) {
        this.mCallbackBinder.onSessionEnded(r1, r2);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e(TAG, "RemoteException during IEngagementSignalsCallback transaction");
    }
}
