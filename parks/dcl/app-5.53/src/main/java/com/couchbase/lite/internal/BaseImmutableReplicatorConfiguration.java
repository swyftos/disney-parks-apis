package com.couchbase.lite.internal;

import com.couchbase.lite.Authenticator;
import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionConfiguration;
import com.couchbase.lite.Database;
import com.couchbase.lite.Endpoint;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.ProxyAuthenticator;
import com.couchbase.lite.ReplicatorConfiguration;
import com.couchbase.lite.ReplicatorType;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.CBLVersion;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.couchbase.lite.internal.utils.Preconditions;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BaseImmutableReplicatorConfiguration {
    private final boolean acceptParentCookies;
    private final Authenticator authenticator;
    private final Map<Collection, CollectionConfiguration> configs;
    private final boolean continuous;
    private final Database database;
    private final boolean enableAutoPurge;
    private final Map<String, String> headers;
    private final int heartbeat;
    private final int maxAttemptWaitTime;
    private final int maxAttempts;
    private Map<String, Object> options;
    private final X509Certificate pinnedServerCertificate;
    private final ProxyAuthenticator proxyAuthenticator;
    private final Endpoint target;
    private final ReplicatorType type;

    protected BaseImmutableReplicatorConfiguration(ReplicatorConfiguration replicatorConfiguration) {
        Map<Collection, CollectionConfiguration> collectionConfigurations = replicatorConfiguration.getCollectionConfigurations();
        if (collectionConfigurations.isEmpty()) {
            throw new IllegalArgumentException("Attempt to configure a replicator with no source collections");
        }
        this.configs = Collections.unmodifiableMap(new HashMap(collectionConfigurations));
        this.target = (Endpoint) Preconditions.assertNotNull(replicatorConfiguration.getTarget(), "replication target");
        this.type = (ReplicatorType) Preconditions.assertNotNull(replicatorConfiguration.getType(), "replicator type");
        this.continuous = replicatorConfiguration.isContinuous();
        this.authenticator = replicatorConfiguration.getAuthenticator();
        this.proxyAuthenticator = replicatorConfiguration.getProxyAuthenticator();
        this.headers = replicatorConfiguration.getHeaders();
        this.acceptParentCookies = replicatorConfiguration.isAcceptParentDomainCookies();
        this.pinnedServerCertificate = replicatorConfiguration.getPinnedServerX509Certificate();
        this.maxAttempts = replicatorConfiguration.getMaxAttempts();
        this.maxAttemptWaitTime = replicatorConfiguration.getMaxAttemptWaitTime();
        this.heartbeat = replicatorConfiguration.getHeartbeat();
        this.enableAutoPurge = replicatorConfiguration.isAutoPurgeEnabled();
        this.database = (Database) Preconditions.assertNotNull(replicatorConfiguration.getDatabase(), "replications source database");
    }

    public final Map<Collection, CollectionConfiguration> getCollectionConfigs() {
        return this.configs;
    }

    public final Database getDatabase() {
        return this.database;
    }

    public final ReplicatorType getType() {
        return this.type;
    }

    public final boolean isPush() {
        ReplicatorType replicatorType = this.type;
        return replicatorType == ReplicatorType.PUSH_AND_PULL || replicatorType == ReplicatorType.PUSH;
    }

    public final boolean isPull() {
        ReplicatorType replicatorType = this.type;
        return replicatorType == ReplicatorType.PUSH_AND_PULL || replicatorType == ReplicatorType.PULL;
    }

    public final boolean isContinuous() {
        return this.continuous;
    }

    public final Authenticator getAuthenticator() {
        return this.authenticator;
    }

    public final ProxyAuthenticator getProxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public boolean isAcceptParentCookies() {
        return this.acceptParentCookies;
    }

    public final X509Certificate getPinnedServerCertificate() {
        return this.pinnedServerCertificate;
    }

    public final int getMaxRetryAttempts() {
        return this.maxAttempts;
    }

    public final int getMaxRetryAttemptWaitTime() {
        return this.maxAttemptWaitTime;
    }

    public final int getHeartbeat() {
        return this.heartbeat;
    }

    public final boolean isAutoPurgeEnabled() {
        return this.enableAutoPurge;
    }

    public final Endpoint getTarget() {
        return this.target;
    }

    public Map<String, Object> getConnectionOptions() {
        HashMap map = new HashMap();
        Object obj = this.authenticator;
        if (obj != null) {
            ((BaseAuthenticator) obj).authenticate(map);
        }
        ProxyAuthenticator proxyAuthenticator = this.proxyAuthenticator;
        if (proxyAuthenticator != null) {
            proxyAuthenticator.authenticate(map);
        }
        X509Certificate x509Certificate = this.pinnedServerCertificate;
        if (x509Certificate != null) {
            try {
                map.put(C4Replicator.REPLICATOR_OPTION_PINNED_SERVER_CERT, x509Certificate.getEncoded());
            } catch (CertificateEncodingException e) {
                Log.w(LogDomain.NETWORK, "Unable to encode pinned certificate.  Ignoring", e);
            }
        }
        int i = this.heartbeat;
        if (i <= 0) {
            i = 300;
        }
        map.put(C4Replicator.REPLICATOR_HEARTBEAT_INTERVAL, Integer.valueOf(i));
        int i2 = this.maxAttemptWaitTime;
        map.put(C4Replicator.REPLICATOR_OPTION_MAX_RETRY_INTERVAL, Integer.valueOf(i2 > 0 ? i2 : 300));
        int i3 = this.maxAttempts;
        if (i3 <= 0) {
            i3 = this.continuous ? Integer.MAX_VALUE : 10;
        }
        map.put(C4Replicator.REPLICATOR_OPTION_MAX_RETRIES, Integer.valueOf(i3 - 1));
        map.put(C4Replicator.REPLICATOR_OPTION_ACCEPT_PARENT_COOKIES, Boolean.valueOf(this.acceptParentCookies));
        map.put(C4Replicator.REPLICATOR_OPTION_ENABLE_AUTO_PURGE, Boolean.valueOf(this.enableAutoPurge));
        HashMap map2 = new HashMap();
        Map<String, String> map3 = this.headers;
        if (map3 != null) {
            String strRemove = map3.remove(AbstractCBLWebSocket.HEADER_COOKIES);
            if (strRemove != null) {
                Object obj2 = map.get(C4Replicator.REPLICATOR_OPTION_COOKIES);
                if (obj2 instanceof String) {
                    strRemove = strRemove + "; " + obj2;
                }
                map.put(C4Replicator.REPLICATOR_OPTION_COOKIES, strRemove);
            }
            map2.putAll(this.headers);
        }
        map2.put(AbstractCBLWebSocket.HEADER_USER_AGENT, CBLVersion.getUserAgent());
        map.put(C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS, map2);
        this.options = map;
        return map;
    }
}
