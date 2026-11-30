package com.couchbase.lite.internal;

import com.couchbase.lite.Collection;
import com.couchbase.lite.Database;
import com.couchbase.lite.ListenerAuthenticator;
import com.couchbase.lite.TLSIdentity;
import com.couchbase.lite.URLEndpointListenerConfiguration;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ImmutableURLEndpointListenerConfiguration {
    private final ListenerAuthenticator authenticator;
    private final Set<Collection> collections;
    private final Database db;
    private final boolean disableTls;
    private final boolean enableDeltaSync;
    private final TLSIdentity identity;
    private final String networkInterface;
    private final int port;
    private final boolean readOnly;

    public ImmutableURLEndpointListenerConfiguration(URLEndpointListenerConfiguration uRLEndpointListenerConfiguration) {
        HashSet hashSet = new HashSet(uRLEndpointListenerConfiguration.getCollections());
        this.collections = hashSet;
        this.db = ((Collection) hashSet.iterator().next()).db;
        this.networkInterface = uRLEndpointListenerConfiguration.getNetworkInterface();
        this.port = uRLEndpointListenerConfiguration.getPort();
        this.disableTls = uRLEndpointListenerConfiguration.isTlsDisabled();
        this.identity = uRLEndpointListenerConfiguration.getTlsIdentity();
        this.authenticator = uRLEndpointListenerConfiguration.getAuthenticator();
        this.readOnly = uRLEndpointListenerConfiguration.isReadOnly();
        this.enableDeltaSync = uRLEndpointListenerConfiguration.isDeltaSyncEnabled();
    }

    public ListenerAuthenticator getAuthenticator() {
        return this.authenticator;
    }

    public Set<Collection> getCollections() {
        return new HashSet(this.collections);
    }

    public Database getDatabase() {
        return this.db;
    }

    public String getNetworkInterface() {
        return this.networkInterface;
    }

    public int getPort() {
        return this.port;
    }

    public TLSIdentity getTlsIdentity() {
        return this.identity;
    }

    public boolean isDeltaSyncEnabled() {
        return this.enableDeltaSync;
    }

    public boolean isReadOnly() {
        return this.readOnly;
    }

    public boolean isTlsDisabled() {
        return this.disableTls;
    }
}
