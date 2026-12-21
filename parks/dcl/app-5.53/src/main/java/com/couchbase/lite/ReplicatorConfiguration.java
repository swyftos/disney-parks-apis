package com.couchbase.lite;

import com.couchbase.lite.internal.ImmutableReplicatorConfiguration;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ReplicatorConfiguration extends AbstractReplicatorConfiguration {
    private boolean selfSignedOnly;

    @Override // com.couchbase.lite.AbstractReplicatorConfiguration
    ReplicatorConfiguration getReplicatorConfiguration() {
        return this;
    }

    @Deprecated
    public ReplicatorConfiguration(Database database, Endpoint endpoint) {
        super((Database) Preconditions.assertNotNull(database, "database"), AbstractReplicatorConfiguration.configureDefaultCollection(database), endpoint);
        this.selfSignedOnly = false;
    }

    public ReplicatorConfiguration(Endpoint endpoint) {
        super(null, null, endpoint);
        this.selfSignedOnly = false;
    }

    public ReplicatorConfiguration(ReplicatorConfiguration replicatorConfiguration) {
        super(replicatorConfiguration);
        this.selfSignedOnly = false;
        this.selfSignedOnly = replicatorConfiguration.isAcceptOnlySelfSignedServerCertificate();
    }

    ReplicatorConfiguration(ImmutableReplicatorConfiguration immutableReplicatorConfiguration) {
        super(immutableReplicatorConfiguration);
        this.selfSignedOnly = false;
        this.selfSignedOnly = immutableReplicatorConfiguration.isAcceptOnlySelfSignedServerCertificate();
    }

    ReplicatorConfiguration(Endpoint endpoint, Map<Collection, CollectionConfiguration> map) {
        super(map == null ? null : AbstractDatabase.getDbForCollections(map.keySet()), map, endpoint);
        this.selfSignedOnly = false;
    }

    public ReplicatorConfiguration setAcceptOnlySelfSignedServerCertificate(boolean z) {
        this.selfSignedOnly = z;
        return getReplicatorConfiguration();
    }

    public boolean isAcceptOnlySelfSignedServerCertificate() {
        return this.selfSignedOnly;
    }
}
