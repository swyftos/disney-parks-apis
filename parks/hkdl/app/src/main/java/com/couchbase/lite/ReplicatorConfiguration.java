package com.couchbase.lite;

import com.couchbase.lite.internal.ImmutableReplicatorConfiguration;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ReplicatorConfiguration extends AbstractReplicatorConfiguration {
    private boolean selfSignedOnly;

    @Deprecated
    public ReplicatorConfiguration(Database database, Endpoint endpoint) {
        super((Database) Preconditions.assertNotNull(database, "database"), AbstractReplicatorConfiguration.configureDefaultCollection(database), endpoint);
        this.selfSignedOnly = false;
    }

    @Override // com.couchbase.lite.AbstractReplicatorConfiguration
    ReplicatorConfiguration getReplicatorConfiguration() {
        return this;
    }

    public boolean isAcceptOnlySelfSignedServerCertificate() {
        return this.selfSignedOnly;
    }

    public ReplicatorConfiguration setAcceptOnlySelfSignedServerCertificate(boolean z) {
        this.selfSignedOnly = z;
        return getReplicatorConfiguration();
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
}
