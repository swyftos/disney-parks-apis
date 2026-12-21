package com.couchbase.lite.internal;

import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionConfiguration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    protected void removeCollectionInternal(Collection collection) {
        if (collection != null) {
            this.internalCollectionConfigurations.remove(collection);
        }
    }

    protected Map<Collection, CollectionConfiguration> getCollectionConfigurations() {
        return this.collectionConfigurations;
    }
}
