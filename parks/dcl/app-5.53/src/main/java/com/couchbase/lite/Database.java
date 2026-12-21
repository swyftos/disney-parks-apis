package com.couchbase.lite;

import com.couchbase.lite.internal.ImmutableDatabaseConfiguration;
import com.couchbase.lite.internal.utils.Preconditions;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Database extends AbstractDatabase {
    public static final Prediction prediction = new Prediction();

    @Override // com.couchbase.lite.AbstractDatabase
    protected Database getDatabase() {
        return this;
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ ListenerToken addChangeListener(DatabaseChangeListener databaseChangeListener) {
        return super.addChangeListener(databaseChangeListener);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ ListenerToken addChangeListener(Executor executor, DatabaseChangeListener databaseChangeListener) {
        return super.addChangeListener(executor, databaseChangeListener);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ ListenerToken addDocumentChangeListener(String str, DocumentChangeListener documentChangeListener) {
        return super.addDocumentChangeListener(str, documentChangeListener);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ ListenerToken addDocumentChangeListener(String str, Executor executor, DocumentChangeListener documentChangeListener) {
        return super.addDocumentChangeListener(str, executor, documentChangeListener);
    }

    @Override // com.couchbase.lite.AbstractDatabase, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() throws CouchbaseLiteException {
        super.close();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void createIndex(String str, Index index) throws CouchbaseLiteException {
        super.createIndex(str, index);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void createIndex(String str, IndexConfiguration indexConfiguration) throws CouchbaseLiteException {
        super.createIndex(str, indexConfiguration);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ Query createQuery(String str) {
        return super.createQuery(str);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ void delete() throws CouchbaseLiteException {
        super.delete();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void delete(Document document) throws CouchbaseLiteException {
        super.delete(document);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ boolean delete(Document document, ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        return super.delete(document, concurrencyControl);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void deleteIndex(String str) throws CouchbaseLiteException {
        super.deleteIndex(str);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ Blob getBlob(Map map) {
        return super.getBlob(map);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ DatabaseConfiguration getConfig() {
        return super.getConfig();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ long getCount() {
        return super.getCount();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ Document getDocument(String str) {
        return super.getDocument(str);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ Date getDocumentExpiration(String str) throws CouchbaseLiteException {
        return super.getDocumentExpiration(str);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ List getIndexes() throws CouchbaseLiteException {
        return super.getIndexes();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ String getPath() {
        return super.getPath();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ void inBatch(UnitOfWork unitOfWork) throws Exception {
        super.inBatch(unitOfWork);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ boolean performMaintenance(MaintenanceType maintenanceType) throws CouchbaseLiteException {
        return super.performMaintenance(maintenanceType);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void purge(Document document) throws CouchbaseLiteException {
        super.purge(document);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void purge(String str) throws CouchbaseLiteException {
        super.purge(str);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void removeChangeListener(ListenerToken listenerToken) {
        super.removeChangeListener(listenerToken);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void save(MutableDocument mutableDocument) throws CouchbaseLiteException {
        super.save(mutableDocument);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ boolean save(MutableDocument mutableDocument, ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        return super.save(mutableDocument, concurrencyControl);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ boolean save(MutableDocument mutableDocument, ConflictHandler conflictHandler) throws CouchbaseLiteException {
        return super.save(mutableDocument, conflictHandler);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ void saveBlob(Blob blob) {
        super.saveBlob(blob);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    @Deprecated
    public /* bridge */ /* synthetic */ void setDocumentExpiration(String str, Date date) throws CouchbaseLiteException {
        super.setDocumentExpiration(str, date);
    }

    @Override // com.couchbase.lite.AbstractDatabase
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static void copy(File file, String str, DatabaseConfiguration databaseConfiguration) throws CouchbaseLiteException {
        Preconditions.assertNotNull(databaseConfiguration, "config");
        EncryptionKey encryptionKey = databaseConfiguration.getEncryptionKey();
        AbstractDatabase.copy(file, str, databaseConfiguration.getDirectory(), getEncryptionAlgorithm(encryptionKey), getEncryptionKey(encryptionKey));
    }

    static void copy(File file, String str, ImmutableDatabaseConfiguration immutableDatabaseConfiguration) throws CouchbaseLiteException {
        EncryptionKey encryptionKey = immutableDatabaseConfiguration.getEncryptionKey();
        AbstractDatabase.copy(file, str, immutableDatabaseConfiguration.getDirectory(), getEncryptionAlgorithm(encryptionKey), getEncryptionKey(encryptionKey));
    }

    private static byte[] getEncryptionKey(EncryptionKey encryptionKey) {
        if (encryptionKey == null) {
            return null;
        }
        return encryptionKey.getKey();
    }

    private static int getEncryptionAlgorithm(EncryptionKey encryptionKey) {
        return getEncryptionKey(encryptionKey) == null ? 0 : 1;
    }

    public Database(String str) throws CouchbaseLiteException {
        super(str);
    }

    public Database(String str, DatabaseConfiguration databaseConfiguration) throws CouchbaseLiteException {
        super(str, databaseConfiguration);
    }

    Database(String str, ImmutableDatabaseConfiguration immutableDatabaseConfiguration) throws CouchbaseLiteException {
        super(str, immutableDatabaseConfiguration);
    }

    public void changeEncryptionKey(EncryptionKey encryptionKey) throws CouchbaseLiteException {
        synchronized (getDbLock()) {
            try {
                try {
                    getOpenC4DbLocked().rekey(getEncryptionAlgorithm(encryptionKey), getEncryptionKey(encryptionKey));
                } catch (LiteCoreException e) {
                    throw CouchbaseLiteException.convertException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.couchbase.lite.AbstractDatabase
    int getEncryptionAlgorithm() {
        return getEncryptionAlgorithm(this.config.getEncryptionKey());
    }

    @Override // com.couchbase.lite.AbstractDatabase
    byte[] getEncryptionKey() {
        return getEncryptionKey(this.config.getEncryptionKey());
    }

    void registerUrlListener(final URLEndpointListener uRLEndpointListener) {
        synchronized (getDbLock()) {
            assertOpenUnchecked();
            registerProcess(new AbstractDatabase.ActiveProcess<URLEndpointListener>(uRLEndpointListener) { // from class: com.couchbase.lite.Database.1
                @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
                public void stop() {
                    uRLEndpointListener.stop();
                }

                @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
                public boolean isActive() {
                    return uRLEndpointListener.isRunning();
                }
            });
        }
    }

    void unregisterUrlListener(URLEndpointListener uRLEndpointListener) {
        unregisterProcess(uRLEndpointListener);
    }

    void registerMessageListener(final MessageEndpointListener messageEndpointListener) {
        synchronized (getDbLock()) {
            assertOpenUnchecked();
            registerProcess(new AbstractDatabase.ActiveProcess<MessageEndpointListener>(messageEndpointListener) { // from class: com.couchbase.lite.Database.2
                @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
                public void stop() {
                    messageEndpointListener.stop();
                }

                @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
                public boolean isActive() {
                    return !messageEndpointListener.isStopped();
                }
            });
        }
    }

    void unregisterMessageListener(MessageEndpointListener messageEndpointListener) {
        unregisterProcess(messageEndpointListener);
    }
}
