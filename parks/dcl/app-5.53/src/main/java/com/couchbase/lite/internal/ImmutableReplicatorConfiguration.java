package com.couchbase.lite.internal;

import com.couchbase.lite.ReplicatorConfiguration;
import com.couchbase.lite.internal.core.C4Replicator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ImmutableReplicatorConfiguration extends BaseImmutableReplicatorConfiguration {
    private final boolean acceptOnlySelfSignedServerCertificate;

    public ImmutableReplicatorConfiguration(ReplicatorConfiguration replicatorConfiguration) {
        super(replicatorConfiguration);
        this.acceptOnlySelfSignedServerCertificate = replicatorConfiguration.isAcceptOnlySelfSignedServerCertificate();
    }

    public final boolean isAcceptOnlySelfSignedServerCertificate() {
        return this.acceptOnlySelfSignedServerCertificate;
    }

    @Override // com.couchbase.lite.internal.BaseImmutableReplicatorConfiguration
    public Map<String, Object> getConnectionOptions() {
        Map<String, Object> connectionOptions = super.getConnectionOptions();
        connectionOptions.put(C4Replicator.REPLICATOR_OPTION_SELF_SIGNED_SERVER_CERT, Boolean.valueOf(this.acceptOnlySelfSignedServerCertificate));
        return connectionOptions;
    }
}
