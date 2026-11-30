package androidx.browser.auth;

import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public interface AuthTabCallback {
    void onExtraCallback(String r1, Bundle r2);

    Bundle onExtraCallbackWithResult(String r1, Bundle r2);

    void onNavigationEvent(int r1, Bundle r2);

    void onWarmupCompleted(Bundle r1);
}
