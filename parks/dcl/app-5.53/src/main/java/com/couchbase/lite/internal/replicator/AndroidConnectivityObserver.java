package com.couchbase.lite.internal.replicator;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.ReplicatorActivityLevel;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AndroidConnectivityObserver implements NetworkConnectivityManager.Observer {
    private final NetworkConnectivityManager connectivityManager;
    private final Fn.Provider<C4Replicator> replFactory;

    public AndroidConnectivityObserver(NetworkConnectivityManager networkConnectivityManager, Fn.Provider<C4Replicator> provider) {
        this.connectivityManager = networkConnectivityManager;
        this.replFactory = provider;
    }

    @Override // com.couchbase.lite.internal.replicator.NetworkConnectivityManager.Observer
    public void onConnectivityChanged(boolean z) throws Exception {
        C4Replicator c4Replicator = this.replFactory.get();
        if (c4Replicator == null) {
            return;
        }
        Log.d(LogDomain.NETWORK, "Connectivity change for @%s: %s", this, Boolean.valueOf(z));
        c4Replicator.setHostReachable(z);
    }

    public void handleOffline(ReplicatorActivityLevel replicatorActivityLevel, boolean z) {
        if (z) {
            this.connectivityManager.unregisterObserver(this);
        } else {
            if (replicatorActivityLevel.equals(ReplicatorActivityLevel.OFFLINE)) {
                return;
            }
            this.connectivityManager.registerObserver(this);
            onConnectivityChanged(this.connectivityManager.isConnected());
        }
    }
}
