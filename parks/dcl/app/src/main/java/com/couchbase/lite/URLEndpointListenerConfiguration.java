package com.couchbase.lite;

import com.couchbase.lite.internal.ImmutableURLEndpointListenerConfiguration;
import com.couchbase.lite.internal.utils.Preconditions;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public class URLEndpointListenerConfiguration {
    public static final int MAX_PORT = 65535;
    public static final int MIN_PORT = 0;
    ListenerAuthenticator authenticator;
    private final Set<Collection> collections;
    private final Database db;
    private boolean disableTls;
    private boolean enableDeltaSync;
    private TLSIdentity identity;
    private String networkInterface;
    private int port;
    private boolean readOnly;

    @Deprecated
    public URLEndpointListenerConfiguration(Database database) {
        this((Database) Preconditions.assertNotNull(database, "database"), database.getDefaultCollectionAsSet(), null, 0, false, null, null, false, false);
    }

    public URLEndpointListenerConfiguration(Set<Collection> set) {
        this(set, null, 0, false, null, null, false, false);
    }

    @SuppressFBWarnings({"NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE"})
    public URLEndpointListenerConfiguration(Set<Collection> set, String str, int i, boolean z, TLSIdentity tLSIdentity, ListenerAuthenticator listenerAuthenticator, boolean z2, boolean z3) {
        this(AbstractDatabase.getDbForCollections(set), new HashSet(Preconditions.assertNotEmpty(set, "collections")), str, i, z, tLSIdentity, listenerAuthenticator, z2, z3);
    }

    public URLEndpointListenerConfiguration(URLEndpointListenerConfiguration uRLEndpointListenerConfiguration) {
        this(uRLEndpointListenerConfiguration.getDb(), new HashSet(uRLEndpointListenerConfiguration.getCollections()), uRLEndpointListenerConfiguration.getNetworkInterface(), uRLEndpointListenerConfiguration.getPort(), uRLEndpointListenerConfiguration.isTlsDisabled(), uRLEndpointListenerConfiguration.getTlsIdentity(), uRLEndpointListenerConfiguration.getAuthenticator(), uRLEndpointListenerConfiguration.isReadOnly(), uRLEndpointListenerConfiguration.isDeltaSyncEnabled());
    }

    URLEndpointListenerConfiguration(ImmutableURLEndpointListenerConfiguration immutableURLEndpointListenerConfiguration) {
        this(immutableURLEndpointListenerConfiguration.getDatabase(), immutableURLEndpointListenerConfiguration.getCollections(), immutableURLEndpointListenerConfiguration.getNetworkInterface(), immutableURLEndpointListenerConfiguration.getPort(), immutableURLEndpointListenerConfiguration.isTlsDisabled(), immutableURLEndpointListenerConfiguration.getTlsIdentity(), immutableURLEndpointListenerConfiguration.getAuthenticator(), immutableURLEndpointListenerConfiguration.isReadOnly(), immutableURLEndpointListenerConfiguration.isDeltaSyncEnabled());
    }

    private URLEndpointListenerConfiguration(Database database, Set<Collection> set, String str, int i, boolean z, TLSIdentity tLSIdentity, ListenerAuthenticator listenerAuthenticator, boolean z2, boolean z3) {
        this.db = database;
        this.collections = set;
        this.networkInterface = str;
        this.identity = tLSIdentity;
        this.authenticator = listenerAuthenticator;
        this.port = i;
        this.disableTls = z;
        this.enableDeltaSync = z3;
        this.readOnly = z2;
    }

    @Deprecated
    public Database getDatabase() {
        return this.db;
    }

    public Set<Collection> getCollections() {
        return new HashSet(this.collections);
    }

    public String getNetworkInterface() {
        return this.networkInterface;
    }

    public void setNetworkInterface(String str) {
        this.networkInterface = str;
    }

    public int getPort() {
        return this.port;
    }

    public void setPort(int i) {
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException("port " + i + "is not between 0 and 65535 inclusive");
        }
        this.port = i;
    }

    public boolean isTlsDisabled() {
        return this.disableTls;
    }

    public void setDisableTls(boolean z) {
        this.disableTls = z;
    }

    public TLSIdentity getTlsIdentity() {
        return this.identity;
    }

    public void setTlsIdentity(TLSIdentity tLSIdentity) {
        this.identity = tLSIdentity;
    }

    public ListenerAuthenticator getAuthenticator() {
        return this.authenticator;
    }

    public void setAuthenticator(ListenerAuthenticator listenerAuthenticator) {
        this.authenticator = listenerAuthenticator;
    }

    public boolean isReadOnly() {
        return this.readOnly;
    }

    public void setReadOnly(boolean z) {
        this.readOnly = z;
    }

    public boolean isDeltaSyncEnabled() {
        return this.enableDeltaSync;
    }

    public void setEnableDeltaSync(boolean z) {
        this.enableDeltaSync = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("URLEndpointListenerConfig{@");
        sb.append(this.networkInterface);
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(this.port);
        if (this.authenticator != null) {
            sb.append('!');
        }
        if (this.disableTls) {
            sb.append('-');
        }
        if (this.enableDeltaSync) {
            sb.append('+');
        }
        if (this.readOnly) {
            sb.append('*');
        }
        sb.append(SafeJsonPrimitive.NULL_CHAR);
        sb.append(this.db);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        Iterator<Collection> it = this.collections.iterator();
        boolean z = false;
        while (it.hasNext()) {
            sb.append(it.next());
            if (z) {
                sb.append(", ");
            } else {
                z = true;
            }
        }
        sb.append("]}");
        return sb.toString();
    }

    Database getDb() {
        return this.db;
    }
}
