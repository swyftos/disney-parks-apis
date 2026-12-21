package com.couchbase.lite.internal.connectivity;

import android.net.ConnectivityManager;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.logging.Log;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
abstract class ConnectivityWatcher {
    private final WeakReference<AndroidConnectivityManager> mgr;
    protected final String name;

    public abstract boolean isConnected();

    public abstract void start();

    public abstract void stop();

    ConnectivityWatcher(String str, AndroidConnectivityManager androidConnectivityManager) {
        this.name = str;
        this.mgr = new WeakReference<>(androidConnectivityManager);
    }

    protected final AndroidConnectivityManager getCblMgr() {
        return this.mgr.get();
    }

    protected final ConnectivityManager getSysMgr() {
        return (ConnectivityManager) CouchbaseLiteInternal.getContext().getSystemService("connectivity");
    }

    protected final void onConnectivityChange(boolean z) {
        AndroidConnectivityManager cblMgr = getCblMgr();
        if (cblMgr == null) {
            stop();
        } else {
            Log.d(LogDomain.NETWORK, "Changed %s connectivity to %s for %s: %s", this.name, Boolean.valueOf(z), getCblMgr(), this);
            cblMgr.connectivityChanged(z);
        }
    }

    protected final void logStart() {
        Log.d(LogDomain.NETWORK, "Started %s network listener for %s: %s", this.name, getCblMgr(), this);
    }

    protected final void startFailed(RuntimeException runtimeException) {
        Log.w(LogDomain.NETWORK, "Failed starting %s network listener for %s: %s", runtimeException, this.name, getCblMgr(), this);
    }
}
