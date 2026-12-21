package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.replicator.AndroidConnectivityObserver;
import com.couchbase.lite.internal.replicator.NetworkConnectivityManager;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Replicator extends AbstractReplicator {
    private final AndroidConnectivityObserver connectivityObserver;

    public Replicator(ReplicatorConfiguration replicatorConfiguration) {
        this(CouchbaseLiteInternal.getNetworkConnectivityManager(), replicatorConfiguration);
    }

    Replicator(NetworkConnectivityManager networkConnectivityManager, ReplicatorConfiguration replicatorConfiguration) {
        super(replicatorConfiguration);
        this.connectivityObserver = (!replicatorConfiguration.isContinuous() || networkConnectivityManager == null) ? null : new AndroidConnectivityObserver(networkConnectivityManager, new Fn.Provider() { // from class: com.couchbase.lite.Replicator$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.Provider
            public final Object get() {
                return this.f$0.getC4Replicator();
            }
        });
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
}
