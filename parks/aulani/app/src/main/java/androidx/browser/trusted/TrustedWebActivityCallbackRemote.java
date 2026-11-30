package androidx.browser.trusted;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class TrustedWebActivityCallbackRemote {
    private final ITrustedWebActivityCallback mCallbackBinder;

    private TrustedWebActivityCallbackRemote(ITrustedWebActivityCallback r1) {
        this.mCallbackBinder = r1;
    }

    static TrustedWebActivityCallbackRemote fromBinder(IBinder r1) {
        if (r1 != null) goto L5;
        ITrustedWebActivityCallback r2 = null;
    L6:
        if (r2 != null) goto L9;
        return null;
    L9:
        return new TrustedWebActivityCallbackRemote(r2);
    L5:
        r2 = ITrustedWebActivityCallback.Stub.asInterface(r1);
        goto L6
    }

    public void runExtraCallback(String r1, Bundle r2) throws RemoteException {
        this.mCallbackBinder.onExtraCallback(r1, r2);
    }
}
