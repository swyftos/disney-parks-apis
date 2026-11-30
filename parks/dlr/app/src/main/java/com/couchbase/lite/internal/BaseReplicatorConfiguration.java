package com.couchbase.lite.internal;

import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionConfiguration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class BaseReplicatorConfiguration {
    protected final Map<Collection, CollectionConfiguration> collectionConfigurations;
    private final Map<Collection, CollectionConfiguration> internalCollectionConfigurations;

    protected BaseReplicatorConfiguration(Map<Collection, CollectionConfiguration> map) {
        map = map == null ? new HashMap<>() : map;
        this.internalCollectionConfigurations = map;
        this.collectionConfigurations = Collections.unmodifiableMap(map);
    }

    protected void addCollectionInternal(Collection collection, CollectionConfiguration collectionConfiguration) {
        if (collection != null) {
            this.internalCollectionConfigurations.put(collection, collectionConfiguration);
        }
    }

    protected Map<Collection, CollectionConfiguration> getCollectionConfigurations() {
        return this.collectionConfigurations;
    }

    protected void removeCollectionInternal(Collection collection) {
        if (collection != null) {
            this.internalCollectionConfigurations.remove(collection);
        }
    }
}
