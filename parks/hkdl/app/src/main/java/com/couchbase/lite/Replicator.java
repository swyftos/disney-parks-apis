package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.replicator.AndroidConnectivityObserver;
import com.couchbase.lite.internal.replicator.NetworkConnectivityManager;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class Replicator extends AbstractReplicator {
    private final AndroidConnectivityObserver connectivityObserver;

    public Replicator(ReplicatorConfiguration replicatorConfiguration) {
        this(CouchbaseLiteInternal.getNetworkConnectivityManager(), replicatorConfiguration);
    }

    @Override // com.couchbase.lite.AbstractReplicator
    protected C4Replicator createReplicatorForTarget(Endpoint endpoint) throws LiteCoreException {
        if (endpoint instanceof URLEndpoint) {
            return getRemoteC4Replicator(((URLEndpoint) endpoint).getURL());
        }
        if (endpoint instanceof DatabaseEndpoint) {
            return getLocalC4Replicator(((DatabaseEndpoint) endpoint).getDatabase());
        }
        if (endpoint instanceof MessageEndpoint) {
            return getMessageC4Replicator(((MessageEndpoint) endpoint).getMessageFraming());
        }
        throw new CouchbaseLiteError("unrecognized endpoint type: " + endpoint);
    }

    @Override // com.couchbase.lite.AbstractReplicator
    protected void handleOffline(ReplicatorActivityLevel replicatorActivityLevel, boolean z) {
        AndroidConnectivityObserver androidConnectivityObserver = this.connectivityObserver;
        if (androidConnectivityObserver == null) {
            return;
        }
        com.couchbase.lite.internal.logging.Log.d(LogDomain.NETWORK, "%s: offline state change for %s: %s -> %b", getId(), this.connectivityObserver, replicatorActivityLevel, Boolean.valueOf(z));
        androidConnectivityObserver.handleOffline(replicatorActivityLevel, z);
    }

    Replicator(NetworkConnectivityManager networkConnectivityManager, ReplicatorConfiguration replicatorConfiguration) {
        super(replicatorConfiguration);
        this.connectivityObserver = (!replicatorConfiguration.isContinuous() || networkConnectivityManager == null) ? null : new AndroidConnectivityObserver(networkConnectivityManager, new Fn.Provider() { // from class: com.couchbase.lite.j1
            @Override // com.couchbase.lite.internal.utils.Fn.Provider
            public final Object get() {
                return this.a.getC4Replicator();
            }
        });
    }
}
