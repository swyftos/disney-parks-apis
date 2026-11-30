package com.couchbase.lite;

import com.couchbase.lite.internal.BaseReplicatorConfiguration;
import com.couchbase.lite.internal.ImmutableReplicatorConfiguration;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractReplicatorConfiguration extends BaseReplicatorConfiguration {
    public static final int DISABLE_HEARTBEAT = 2147483;
    private boolean acceptParentCookies;
    private Authenticator authenticator;
    private boolean continuous;
    private Database database;
    private boolean enableAutoPurge;
    private Map<String, String> headers;
    private int heartbeat;
    private int maxAttemptWaitTime;
    private int maxAttempts;
    private X509Certificate pinnedServerCertificate;
    private ProxyAuthenticator proxyAuthenticator;
    private final Endpoint target;
    private com.couchbase.lite.ReplicatorType type;

    @Deprecated
    public enum ReplicatorType {
        PUSH_AND_PULL,
        PUSH,
        PULL
    }

    abstract ReplicatorConfiguration getReplicatorConfiguration();

    private static int verifyHeartbeat(int i) {
        try {
            Util.checkDuration(C4Replicator.REPLICATOR_HEARTBEAT_INTERVAL, i, TimeUnit.SECONDS);
            return i;
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    protected static Map<Collection, CollectionConfiguration> configureDefaultCollection(Database database) {
        if (database == null) {
            return null;
        }
        try {
            Collection defaultCollection = database.getDefaultCollection();
            HashMap map = new HashMap();
            map.put(defaultCollection, new CollectionConfiguration());
            return map;
        } catch (CouchbaseLiteException e) {
            throw new CouchbaseLiteError(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("NoDefaultCollectionInConfig"), e);
        }
    }

    private static Map<Collection, CollectionConfiguration> copyConfigs(Map<Collection, CollectionConfiguration> map) {
        if (map == null) {
            return null;
        }
        return new HashMap(map);
    }

    protected AbstractReplicatorConfiguration(Database database, Map<Collection, CollectionConfiguration> map, Endpoint endpoint) {
        this(map, endpoint, Defaults.Replicator.TYPE, false, null, null, null, false, null, 10, 300, 300, true, database);
    }

    protected AbstractReplicatorConfiguration(AbstractReplicatorConfiguration abstractReplicatorConfiguration) {
        this(abstractReplicatorConfiguration.collectionConfigurations, abstractReplicatorConfiguration.target, abstractReplicatorConfiguration.type, abstractReplicatorConfiguration.continuous, abstractReplicatorConfiguration.authenticator, abstractReplicatorConfiguration.proxyAuthenticator, abstractReplicatorConfiguration.headers, abstractReplicatorConfiguration.acceptParentCookies, abstractReplicatorConfiguration.pinnedServerCertificate, abstractReplicatorConfiguration.maxAttempts, abstractReplicatorConfiguration.maxAttemptWaitTime, abstractReplicatorConfiguration.heartbeat, abstractReplicatorConfiguration.enableAutoPurge, abstractReplicatorConfiguration.database);
    }

    AbstractReplicatorConfiguration(ImmutableReplicatorConfiguration immutableReplicatorConfiguration) {
        this(immutableReplicatorConfiguration.getCollectionConfigs(), immutableReplicatorConfiguration.getTarget(), immutableReplicatorConfiguration.getType(), immutableReplicatorConfiguration.isContinuous(), immutableReplicatorConfiguration.getAuthenticator(), immutableReplicatorConfiguration.getProxyAuthenticator(), immutableReplicatorConfiguration.getHeaders(), immutableReplicatorConfiguration.isAcceptParentCookies(), immutableReplicatorConfiguration.getPinnedServerCertificate(), immutableReplicatorConfiguration.getMaxRetryAttempts(), immutableReplicatorConfiguration.getMaxRetryAttemptWaitTime(), immutableReplicatorConfiguration.getHeartbeat(), immutableReplicatorConfiguration.isAutoPurgeEnabled(), immutableReplicatorConfiguration.getDatabase());
    }

    private AbstractReplicatorConfiguration(Map<Collection, CollectionConfiguration> map, Endpoint endpoint, com.couchbase.lite.ReplicatorType replicatorType, boolean z, Authenticator authenticator, ProxyAuthenticator proxyAuthenticator, Map<String, String> map2, boolean z2, X509Certificate x509Certificate, int i, int i2, int i3, boolean z3, Database database) {
        super(copyConfigs(map));
        this.target = endpoint;
        this.type = replicatorType;
        this.continuous = z;
        this.authenticator = authenticator;
        this.proxyAuthenticator = proxyAuthenticator;
        this.headers = map2;
        this.acceptParentCookies = z2;
        this.pinnedServerCertificate = x509Certificate;
        this.maxAttempts = i;
        this.maxAttemptWaitTime = i2;
        this.heartbeat = i3;
        this.enableAutoPurge = z3;
        this.database = database;
    }

    public final ReplicatorConfiguration addCollection(Collection collection, CollectionConfiguration collectionConfiguration) {
        addCollectionConfig(collection, collectionConfiguration == null ? new CollectionConfiguration() : new CollectionConfiguration(collectionConfiguration));
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration addCollections(java.util.Collection<Collection> collection, CollectionConfiguration collectionConfiguration) {
        if (collectionConfiguration == null) {
            collectionConfiguration = new CollectionConfiguration();
        }
        Iterator<Collection> it = collection.iterator();
        while (it.hasNext()) {
            addCollectionConfig(it.next(), collectionConfiguration);
        }
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration removeCollection(Collection collection) {
        removeCollectionInternal(collection);
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setType(com.couchbase.lite.ReplicatorType replicatorType) {
        this.type = (com.couchbase.lite.ReplicatorType) Preconditions.assertNotNull(replicatorType, "replicator type");
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setContinuous(boolean z) {
        this.continuous = z;
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setAutoPurgeEnabled(boolean z) {
        this.enableAutoPurge = z;
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setHeaders(Map<String, String> map) {
        this.headers = map == null ? null : new HashMap(map);
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setAcceptParentDomainCookies(boolean z) {
        this.acceptParentCookies = z;
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setAuthenticator(Authenticator authenticator) {
        this.authenticator = authenticator;
        return getReplicatorConfiguration();
    }

    public ReplicatorConfiguration setProxyAuthenticator(ProxyAuthenticator proxyAuthenticator) {
        this.proxyAuthenticator = proxyAuthenticator;
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setPinnedServerX509Certificate(X509Certificate x509Certificate) {
        this.pinnedServerCertificate = x509Certificate;
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setMaxAttempts(int i) {
        this.maxAttempts = Preconditions.assertNotNegative(i, "max attempts");
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setMaxAttemptWaitTime(int i) {
        this.maxAttemptWaitTime = Preconditions.assertNotNegative(i, "max attempt wait time");
        return getReplicatorConfiguration();
    }

    public final ReplicatorConfiguration setHeartbeat(int i) {
        this.heartbeat = verifyHeartbeat(i);
        return getReplicatorConfiguration();
    }

    @Deprecated
    public final ReplicatorConfiguration setReplicatorType(ReplicatorType replicatorType) {
        com.couchbase.lite.ReplicatorType replicatorType2;
        int i = AnonymousClass1.$SwitchMap$com$couchbase$lite$AbstractReplicatorConfiguration$ReplicatorType[((ReplicatorType) Preconditions.assertNotNull(replicatorType, "replicator type")).ordinal()];
        if (i == 1) {
            replicatorType2 = com.couchbase.lite.ReplicatorType.PUSH_AND_PULL;
        } else if (i == 2) {
            replicatorType2 = com.couchbase.lite.ReplicatorType.PUSH;
        } else if (i == 3) {
            replicatorType2 = com.couchbase.lite.ReplicatorType.PULL;
        } else {
            throw new CouchbaseLiteError("Unrecognized replicator type: " + replicatorType);
        }
        return setType(replicatorType2);
    }

    @Deprecated
    public final ReplicatorConfiguration setPinnedServerCertificate(byte[] bArr) {
        if (bArr == null) {
            this.pinnedServerCertificate = null;
        } else {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    this.pinnedServerCertificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
                    byteArrayInputStream.close();
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException | CertificateException e) {
                throw new IllegalArgumentException("Argument could not be parsed as an X509 Certificate", e);
            }
        }
        return getReplicatorConfiguration();
    }

    @Deprecated
    public final ReplicatorConfiguration setDocumentIDs(final List<String> list) {
        updateValidDefaultConfigOrThrow(new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicatorConfiguration$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                List list2 = list;
                ((CollectionConfiguration) obj).setDocumentIDs(list2 == null ? null : new ArrayList(list2));
            }
        });
        return getReplicatorConfiguration();
    }

    @Deprecated
    public final ReplicatorConfiguration setChannels(final List<String> list) {
        updateValidDefaultConfigOrThrow(new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicatorConfiguration$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                List list2 = list;
                ((CollectionConfiguration) obj).setChannels(list2 == null ? null : new ArrayList(list2));
            }
        });
        return getReplicatorConfiguration();
    }

    @Deprecated
    public final ReplicatorConfiguration setConflictResolver(final ConflictResolver conflictResolver) {
        updateValidDefaultConfigOrThrow(new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicatorConfiguration$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((CollectionConfiguration) obj).setConflictResolver(conflictResolver);
            }
        });
        return getReplicatorConfiguration();
    }

    @Deprecated
    public final ReplicatorConfiguration setPullFilter(final ReplicationFilter replicationFilter) {
        updateValidDefaultConfigOrThrow(new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicatorConfiguration$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((CollectionConfiguration) obj).setPullFilter(replicationFilter);
            }
        });
        return getReplicatorConfiguration();
    }

    @Deprecated
    public final ReplicatorConfiguration setPushFilter(final ReplicationFilter replicationFilter) {
        updateValidDefaultConfigOrThrow(new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicatorConfiguration$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((CollectionConfiguration) obj).setPushFilter(replicationFilter);
            }
        });
        return getReplicatorConfiguration();
    }

    public final Endpoint getTarget() {
        return this.target;
    }

    public final CollectionConfiguration getCollectionConfiguration(Collection collection) {
        CollectionConfiguration collectionConfiguration = this.collectionConfigurations.get(collection);
        if (collectionConfiguration == null) {
            return null;
        }
        return new CollectionConfiguration(collectionConfiguration);
    }

    public final Set<Collection> getCollections() {
        return new HashSet(this.collectionConfigurations.keySet());
    }

    public final com.couchbase.lite.ReplicatorType getType() {
        return this.type;
    }

    public final boolean isContinuous() {
        return this.continuous;
    }

    public final boolean isAutoPurgeEnabled() {
        return this.enableAutoPurge;
    }

    public final Map<String, String> getHeaders() {
        if (this.headers == null) {
            return null;
        }
        return new HashMap(this.headers);
    }

    public final boolean isAcceptParentDomainCookies() {
        return this.acceptParentCookies;
    }

    public final Authenticator getAuthenticator() {
        return this.authenticator;
    }

    public ProxyAuthenticator getProxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    public final X509Certificate getPinnedServerX509Certificate() {
        return this.pinnedServerCertificate;
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final int getMaxAttemptWaitTime() {
        return this.maxAttemptWaitTime;
    }

    public final int getHeartbeat() {
        return this.heartbeat;
    }

    /* JADX INFO: renamed from: com.couchbase.lite.AbstractReplicatorConfiguration$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$couchbase$lite$AbstractReplicatorConfiguration$ReplicatorType;
        static final /* synthetic */ int[] $SwitchMap$com$couchbase$lite$ReplicatorType;

        static {
            int[] iArr = new int[com.couchbase.lite.ReplicatorType.values().length];
            $SwitchMap$com$couchbase$lite$ReplicatorType = iArr;
            try {
                iArr[com.couchbase.lite.ReplicatorType.PUSH_AND_PULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$couchbase$lite$ReplicatorType[com.couchbase.lite.ReplicatorType.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$couchbase$lite$ReplicatorType[com.couchbase.lite.ReplicatorType.PULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ReplicatorType.values().length];
            $SwitchMap$com$couchbase$lite$AbstractReplicatorConfiguration$ReplicatorType = iArr2;
            try {
                iArr2[ReplicatorType.PUSH_AND_PULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$couchbase$lite$AbstractReplicatorConfiguration$ReplicatorType[ReplicatorType.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$couchbase$lite$AbstractReplicatorConfiguration$ReplicatorType[ReplicatorType.PULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Deprecated
    public final ReplicatorType getReplicatorType() {
        int i = AnonymousClass1.$SwitchMap$com$couchbase$lite$ReplicatorType[this.type.ordinal()];
        if (i == 1) {
            return ReplicatorType.PUSH_AND_PULL;
        }
        if (i == 2) {
            return ReplicatorType.PUSH;
        }
        if (i == 3) {
            return ReplicatorType.PULL;
        }
        throw new CouchbaseLiteError("Unrecognized replicator type: " + this.type);
    }

    @Deprecated
    public final byte[] getPinnedServerCertificate() {
        try {
            X509Certificate x509Certificate = this.pinnedServerCertificate;
            if (x509Certificate == null) {
                return null;
            }
            return x509Certificate.getEncoded();
        } catch (CertificateEncodingException e) {
            throw new CouchbaseLiteError("Unrecognized certificate encoding", e);
        }
    }

    @Deprecated
    public final Database getDatabase() {
        Database database = this.database;
        if (database != null) {
            return database;
        }
        throw new CouchbaseLiteError("No database or collections provided for replication configuration");
    }

    @Deprecated
    public final List<String> getDocumentIDs() {
        List<String> documentIDs = getValidDefaultConfigOrThrow().getDocumentIDs();
        if (documentIDs == null) {
            return null;
        }
        return new ArrayList(documentIDs);
    }

    @Deprecated
    public final List<String> getChannels() {
        List<String> channels = getValidDefaultConfigOrThrow().getChannels();
        if (channels == null) {
            return null;
        }
        return new ArrayList(channels);
    }

    @Deprecated
    public final ConflictResolver getConflictResolver() {
        return getValidDefaultConfigOrThrow().getConflictResolver();
    }

    @Deprecated
    public final ReplicationFilter getPullFilter() {
        return getValidDefaultConfigOrThrow().getPullFilter();
    }

    @Deprecated
    public final ReplicationFilter getPushFilter() {
        return getValidDefaultConfigOrThrow().getPushFilter();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        for (Collection collection : this.collectionConfigurations.keySet()) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(collection.getScope().getName());
            sb.append('.');
            sb.append(collection.getName());
        }
        sb.append(") ");
        com.couchbase.lite.ReplicatorType replicatorType = this.type;
        if (replicatorType == com.couchbase.lite.ReplicatorType.PULL || replicatorType == com.couchbase.lite.ReplicatorType.PUSH_AND_PULL) {
            sb.append(Typography.less);
        }
        sb.append(this.continuous ? '*' : 'o');
        com.couchbase.lite.ReplicatorType replicatorType2 = this.type;
        if (replicatorType2 == com.couchbase.lite.ReplicatorType.PUSH || replicatorType2 == com.couchbase.lite.ReplicatorType.PUSH_AND_PULL) {
            sb.append(Typography.greater);
        }
        if (this.authenticator != null) {
            sb.append('@');
        }
        if (this.pinnedServerCertificate != null) {
            sb.append('^');
        }
        sb.append(SafeJsonPrimitive.NULL_CHAR);
        return "ReplicatorConfig{" + ((Object) sb) + this.target + AbstractJsonLexerKt.END_OBJ;
    }

    @SuppressFBWarnings({"NP_NULL_ON_SOME_PATH", "NP_LOAD_OF_KNOWN_NULL_VALUE", "RCN_REDUNDANT_NULLCHECK_OF_NULL_VALUE"})
    private void addCollectionConfig(Collection collection, CollectionConfiguration collectionConfiguration) {
        Database database = ((Collection) Preconditions.assertNotNull(collection, "collection")).getDatabase();
        Database database2 = this.database;
        if (database2 == null) {
            this.database = database;
        } else if (!database2.equals(database)) {
            throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("AddCollectionFromAnotherDB", collection.toString(), this.database.getName()));
        }
        if (!this.database.isOpen()) {
            throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("AddCollectionFromClosedDB", collection.toString(), this.database.getName()));
        }
        try {
            Collection collection2 = this.database.getCollection(collection.getName(), collection.getScope().getName());
            if (collection2 == null) {
                try {
                    throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("AddDeletedCollection", collection.toString()));
                } catch (Throwable th) {
                    if (collection2 != null) {
                        try {
                            collection2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            collection2.close();
            addCollectionInternal(collection, collectionConfiguration);
        } catch (CouchbaseLiteException e) {
            throw new IllegalArgumentException("Failed getting collection " + collection, e);
        }
    }

    private CollectionConfiguration getValidDefaultConfigOrThrow() {
        return getAndUpdateDefaultConfig(null);
    }

    private void updateValidDefaultConfigOrThrow(Fn.Consumer<CollectionConfiguration> consumer) {
        getAndUpdateDefaultConfig(consumer);
    }

    private CollectionConfiguration getAndUpdateDefaultConfig(Fn.Consumer<CollectionConfiguration> consumer) {
        Collection collection = (Collection) Fn.firstOrNull(this.collectionConfigurations.keySet(), new Fn.Predicate() { // from class: com.couchbase.lite.AbstractReplicatorConfiguration$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.Predicate
            public final boolean test(Object obj) {
                return ((Collection) obj).isDefault();
            }
        });
        if (collection == null) {
            throw new IllegalArgumentException("Cannot use legacy parameters when there is no default collection");
        }
        CollectionConfiguration collectionConfiguration = this.collectionConfigurations.get(collection);
        if (collectionConfiguration == null) {
            throw new IllegalArgumentException("Cannot use legacy parameters when the default collection has no configuration");
        }
        if (consumer == null) {
            return collectionConfiguration;
        }
        CollectionConfiguration collectionConfiguration2 = new CollectionConfiguration(collectionConfiguration);
        consumer.accept(collectionConfiguration2);
        addCollectionInternal(collection, collectionConfiguration2);
        return collectionConfiguration2;
    }
}
