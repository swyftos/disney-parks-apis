package com.couchbase.lite;

import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class MessageEndpointListenerConfiguration {
    private final Set<Collection> collections;
    private final Database db;
    private final ProtocolType protocolType;

    @Deprecated
    public MessageEndpointListenerConfiguration(Database database, ProtocolType protocolType) {
        this((Database) Preconditions.assertNotNull(database, "database"), database.getDefaultCollectionAsSet(), protocolType);
    }

    public Set<Collection> getCollections() {
        return new HashSet(this.collections);
    }

    @Deprecated
    public Database getDatabase() {
        return getDb();
    }

    Database getDb() {
        return this.db;
    }

    MessageFraming getMessageFraming() {
        return ProtocolType.getFramingForProtocol(this.protocolType);
    }

    public ProtocolType getProtocolType() {
        return this.protocolType;
    }

    public MessageEndpointListenerConfiguration(Set<Collection> set, ProtocolType protocolType) {
        this((Database) Preconditions.assertNotNull(AbstractDatabase.getDbForCollections(set), "collections"), set, protocolType);
    }

    private MessageEndpointListenerConfiguration(Database database, Set<Collection> set, ProtocolType protocolType) {
        this.db = database;
        this.collections = set;
        this.protocolType = (ProtocolType) Preconditions.assertNotNull(protocolType, "protocolType");
    }
}
