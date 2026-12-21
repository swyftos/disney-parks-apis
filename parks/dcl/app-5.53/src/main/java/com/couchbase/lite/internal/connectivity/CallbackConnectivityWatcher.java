package com.couchbase.lite.internal.connectivity;

import android.net.ConnectivityManager;
import android.net.Network;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
abstract class CallbackConnectivityWatcher extends ConnectivityWatcher {
    protected final ConnectivityManager.NetworkCallback connectivityCallback;

    CallbackConnectivityWatcher(String str, AndroidConnectivityManager androidConnectivityManager) {
        super(str, androidConnectivityManager);
        this.connectivityCallback = new ConnectivityManager.NetworkCallback() { // from class: com.couchbase.lite.internal.connectivity.CallbackConnectivityWatcher.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                CallbackConnectivityWatcher callbackConnectivityWatcher = CallbackConnectivityWatcher.this;
                callbackConnectivityWatcher.onConnectivityChange(callbackConnectivityWatcher.isConnected());
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                CallbackConnectivityWatcher callbackConnectivityWatcher = CallbackConnectivityWatcher.this;
                callbackConnectivityWatcher.onConnectivityChange(callbackConnectivityWatcher.isConnected());
            }
        };
    }

    @Override // com.couchbase.lite.internal.connectivity.ConnectivityWatcher
    public final void stop() {
        ConnectivityManager sysMgr = getSysMgr();
        if (sysMgr == null) {
            return;
        }
        String str = this.name + " network listener for " + getCblMgr() + ": " + this;
        try {
            sysMgr.unregisterNetworkCallback(this.connectivityCallback);
            Log.d(LogDomain.NETWORK, "Stopped: %s", str);
        } catch (RuntimeException e) {
            Log.w(LogDomain.NETWORK, "Failed stopping " + str, e);
        }
    }
}
