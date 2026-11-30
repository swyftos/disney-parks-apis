package co.ujet.android.internal;

import android.app.Application;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.UjetRequestListener;
import co.ujet.android.UjetTokenCallback;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class UjetRequestListenerWrapper implements UjetRequestListener {
    public final WeakReference a;

    public UjetRequestListenerWrapper(Application application) {
        this.a = new WeakReference(application);
    }

    @Override // co.ujet.android.UjetRequestListener
    public final String onRequestPushToken() {
        Application application = (Application) this.a.get();
        UjetRequestListener ujetRequestListener = application == null ? null : (UjetRequestListener) application.getApplicationContext();
        if (ujetRequestListener == null) {
            return null;
        }
        return ujetRequestListener.onRequestPushToken();
    }

    @Override // co.ujet.android.UjetRequestListener
    public final void onSignPayloadRequest(Map map, UjetPayloadType ujetPayloadType, UjetTokenCallback ujetTokenCallback) {
        Application application = (Application) this.a.get();
        UjetRequestListener ujetRequestListener = application == null ? null : (UjetRequestListener) application.getApplicationContext();
        if (ujetRequestListener == null) {
            ujetTokenCallback.onToken(null);
        } else {
            ujetRequestListener.onSignPayloadRequest(map, ujetPayloadType, ujetTokenCallback);
        }
    }
}
