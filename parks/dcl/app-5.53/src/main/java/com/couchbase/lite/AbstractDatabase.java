package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.ImmutableDatabaseConfiguration;
import com.couchbase.lite.internal.SocketFactory;
import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.core.C4Database;
import com.couchbase.lite.internal.core.C4Document;
import com.couchbase.lite.internal.core.C4Query;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.C4Socket;
import com.couchbase.lite.internal.exec.ClientTask;
import com.couchbase.lite.internal.exec.ExecutionService;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLSharedKeys;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.listener.ChangeListenerToken;
import com.couchbase.lite.internal.listener.Listenable;
import com.couchbase.lite.internal.logging.LogSinksImpl;
import com.couchbase.lite.internal.replicator.ConflictResolutionException;
import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.FileUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.PlatformUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class AbstractDatabase extends BaseDatabase implements Listenable<DatabaseChange, DatabaseChangeListener>, AutoCloseable {
    private static final int DB_CLOSE_MAX_RETRIES = 5;
    private static final int DB_CLOSE_WAIT_SECS = 6;
    private static final String ERROR_RESOLVER_FAILED = "Conflict resolution failed for document '%s': %s";
    private static final int EXECUTOR_CLOSE_MAX_WAIT_SECS = 5;
    private static final String WARN_WRONG_COLLECTION = "Conflict resolution for document '%s' produced a new document belonging to collection '%s', not the collection into which it would be stored (%s)";
    private static final String WARN_WRONG_ID = "Conflict resolution for a document produced a new document with ID '%s', which does not match the IDs of the conflicting document (%s)";
    private final Set<ActiveProcess<?>> activeProcesses;
    private volatile CountDownLatch closeLatch;
    protected final ImmutableDatabaseConfiguration config;
    private Collection defaultCollection;
    private final String name;
    private final ExecutionService.CloseableExecutor postExecutor;
    private final ExecutionService.CloseableExecutor queryExecutor;
    private final FLSharedKeys sharedKeys;
    private static final LogDomain DOMAIN = LogDomain.DATABASE;

    @Deprecated
    public static final Log log = new Log();

    protected abstract Database getDatabase();

    abstract int getEncryptionAlgorithm();

    abstract byte[] getEncryptionKey();

    static class ActiveProcess<T> {
        private final T process;

        public boolean isActive() {
            return true;
        }

        public void stop() {
        }

        ActiveProcess(T t) {
            this.process = t;
        }

        public String toString() {
            return this.process.toString();
        }

        public int hashCode() {
            return this.process.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ActiveProcess) {
                return this.process.equals(((ActiveProcess) obj).process);
            }
            return false;
        }
    }

    public static void delete(String str, File file) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str, "name");
        if (file == null) {
            file = CouchbaseLiteInternal.getDefaultDbDir();
        }
        if (!exists(str, file)) {
            throw new CouchbaseLiteException("Database not found for delete", CBLError.Domain.CBLITE, 7);
        }
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Delete database %s in %s", str, file);
        try {
            C4Database.deleteNamedDb(file.getCanonicalPath(), str);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        } catch (IOException e2) {
            throw new CouchbaseLiteException("No canonical path for " + file, e2);
        }
    }

    public static boolean exists(String str, File file) {
        Preconditions.assertNotNull(str, "name");
        if (file == null) {
            file = CouchbaseLiteInternal.getDefaultDbDir();
        }
        return C4Database.getDatabaseFile(file, str).exists();
    }

    protected static void copy(File file, String str, String str2, int i, byte[] bArr) throws CouchbaseLiteException {
        CouchbaseLiteException couchbaseLiteException;
        Preconditions.assertNotNull(file, "path");
        Preconditions.assertNotNull(str, "name");
        try {
            C4Database.copyDb(file.getCanonicalPath(), str2, str, i, bArr);
        } catch (LiteCoreException e) {
            couchbaseLiteException = CouchbaseLiteException.convertException(e);
            FileUtils.eraseFileOrDir(C4Database.getDatabaseFile(new File(str2), str));
            throw couchbaseLiteException;
        } catch (IOException e2) {
            couchbaseLiteException = new CouchbaseLiteException("Failed creating canonical path for " + file, e2);
            FileUtils.eraseFileOrDir(C4Database.getDatabaseFile(new File(str2), str));
            throw couchbaseLiteException;
        }
    }

    static Database getDbForCollections(Set<Collection> set) {
        if (set == null || set.isEmpty()) {
            return null;
        }
        Database database = set.iterator().next().getDatabase();
        database.verifyCollections(set);
        return database;
    }

    protected AbstractDatabase(String str) throws CouchbaseLiteException {
        this(str, new ImmutableDatabaseConfiguration(null));
    }

    protected AbstractDatabase(String str, DatabaseConfiguration databaseConfiguration) throws CouchbaseLiteException {
        this(str, new ImmutableDatabaseConfiguration(databaseConfiguration));
    }

    protected AbstractDatabase(String str, ImmutableDatabaseConfiguration immutableDatabaseConfiguration) throws CouchbaseLiteException {
        Preconditions.assertNotEmpty(str, "db name");
        Preconditions.assertNotNull(immutableDatabaseConfiguration, "config");
        CouchbaseLiteInternal.requireInit("Cannot create database");
        this.name = str;
        this.config = immutableDatabaseConfiguration;
        this.postExecutor = CouchbaseLiteInternal.getExecutionService().getSerialExecutor();
        this.queryExecutor = CouchbaseLiteInternal.getExecutionService().getSerialExecutor();
        this.activeProcesses = new HashSet();
        fixHydrogenBug(immutableDatabaseConfiguration, str);
        C4Database c4DatabaseOpenC4Db = openC4Db();
        setC4DatabaseLocked(c4DatabaseOpenC4Db);
        this.sharedKeys = c4DatabaseOpenC4Db.getFLSharedKeys();
        LogSinksImpl.warnNoFileLogSink();
    }

    public String getName() {
        return this.name;
    }

    public String getPath() {
        String dbPath;
        synchronized (getDbLock()) {
            dbPath = !isOpenLocked() ? null : getDbPath();
        }
        return dbPath;
    }

    public boolean performMaintenance(MaintenanceType maintenanceType) throws CouchbaseLiteException {
        boolean zPerformMaintenance;
        synchronized (getDbLock()) {
            try {
                try {
                    zPerformMaintenance = getOpenC4DbLocked().performMaintenance(maintenanceType);
                } catch (LiteCoreException e) {
                    throw CouchbaseLiteException.convertException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zPerformMaintenance;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws CouchbaseLiteException {
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Closing %s at path %s", this, getDbPath());
        shutdown(false, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.AbstractDatabase$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws Exception {
                ((C4Database) obj).closeDb();
            }
        });
    }

    public void delete() throws CouchbaseLiteException {
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Deleting %s at path %s", this, getDbPath());
        shutdown(true, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.AbstractDatabase$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws Exception {
                ((C4Database) obj).deleteDb();
            }
        });
    }

    public final Set<Scope> getScopes() throws CouchbaseLiteException {
        HashSet hashSet;
        synchronized (getDbLock()) {
            try {
                try {
                    Set<String> scopeNames = getC4DbOrThrowLocked().getScopeNames();
                    hashSet = new HashSet(scopeNames.size());
                    Iterator<String> it = scopeNames.iterator();
                    while (it.hasNext()) {
                        hashSet.add(new Scope(it.next(), getDatabase()));
                    }
                } catch (LiteCoreException e) {
                    throw CouchbaseLiteException.convertException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet;
    }

    public final Scope getScope(String str) throws CouchbaseLiteException {
        Scope scope;
        synchronized (getDbLock()) {
            scope = !getC4DbOrThrowLocked().hasScope(str) ? null : new Scope(str, getDatabase());
        }
        return scope;
    }

    public final Scope getDefaultScope() throws CouchbaseLiteException {
        Scope scope;
        synchronized (getDbLock()) {
            assertOpenChecked();
            scope = new Scope(getDatabase());
        }
        return scope;
    }

    public final Collection createCollection(String str) throws CouchbaseLiteException {
        return createCollection(str, "_default");
    }

    public final Collection createCollection(String str, String str2) throws CouchbaseLiteException {
        Collection collectionCreateCollection;
        if (str2 == null) {
            str2 = "_default";
        }
        synchronized (getDbLock()) {
            assertOpenChecked();
            collectionCreateCollection = Collection.createCollection(getDatabase(), str2, str);
        }
        return collectionCreateCollection;
    }

    public final Set<Collection> getCollections() throws CouchbaseLiteException {
        return getCollections("_default");
    }

    public final Set<Collection> getCollections(String str) throws CouchbaseLiteException {
        Set<String> collectionNames;
        if (str == null) {
            str = "_default";
        }
        synchronized (getDbLock()) {
            try {
                collectionNames = getC4DbOrThrowLocked().getCollectionNames(str);
            } catch (LiteCoreException e) {
                throw CouchbaseLiteException.convertException(e);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator<String> it = collectionNames.iterator();
        while (it.hasNext()) {
            hashSet.add(getCollection(it.next(), str));
        }
        return hashSet;
    }

    public final Collection getCollection(String str) throws CouchbaseLiteException {
        return getCollection(str, "_default");
    }

    public final Collection getCollection(String str, String str2) throws CouchbaseLiteException {
        Collection collection;
        if (str2 == null) {
            str2 = "_default";
        }
        synchronized (getDbLock()) {
            assertOpenChecked();
            collection = Collection.getCollection(getDatabase(), str2, str);
        }
        return collection;
    }

    public Collection getDefaultCollection() throws CouchbaseLiteException {
        Collection defaultCollectionLocked;
        synchronized (getDbLock()) {
            assertOpenChecked();
            defaultCollectionLocked = getDefaultCollectionLocked();
        }
        return defaultCollectionLocked;
    }

    public final void deleteCollection(String str) throws CouchbaseLiteException {
        deleteCollection(str, "_default");
    }

    public final void deleteCollection(String str, String str2) throws CouchbaseLiteException {
        if (str2 == null) {
            str2 = "_default";
        }
        synchronized (getDbLock()) {
            try {
                try {
                    getC4DbOrThrowLocked().deleteCollection(str2, str);
                } catch (LiteCoreException e) {
                    throw CouchbaseLiteException.convertException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <T extends Exception> void inBatch(UnitOfWork<T> unitOfWork) throws Exception {
        Preconditions.assertNotNull(unitOfWork, "work");
        synchronized (getDbLock()) {
            C4Database openC4DbLocked = getOpenC4DbLocked();
            try {
                openC4DbLocked.beginTransaction();
                try {
                    unitOfWork.run();
                    openC4DbLocked.endTransaction(true);
                } catch (Throwable th) {
                    openC4DbLocked.endTransaction(false);
                    throw th;
                }
            } catch (LiteCoreException e) {
                throw CouchbaseLiteException.convertException(e);
            }
        }
    }

    public Query createQuery(String str) {
        N1qlQuery n1qlQuery;
        synchronized (getDbLock()) {
            assertOpenUnchecked();
            n1qlQuery = new N1qlQuery(this, str);
        }
        return n1qlQuery;
    }

    public void saveBlob(Blob blob) {
        synchronized (getDbLock()) {
            assertOpenUnchecked();
        }
        blob.installInDatabase((Database) this);
    }

    public Blob getBlob(Map<String, Object> map) {
        synchronized (getDbLock()) {
            assertOpenUnchecked();
        }
        if (!Blob.isBlob(map)) {
            throw new IllegalArgumentException("getBlob arg does not specify a blob");
        }
        Blob blob = new Blob(this, map);
        if (blob.updateSize() < 0) {
            return null;
        }
        return blob;
    }

    public DatabaseConfiguration getConfig() {
        return new DatabaseConfiguration(this.config);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Database{@");
        sb.append(ClassUtils.objId(this));
        sb.append(": '");
        sb.append(this.name);
        sb.append(this.config.isFullSync() ? "!" : "");
        sb.append(this.config.isMMapEnabled() ? "*" : "");
        sb.append("'}");
        return sb.toString();
    }

    public int hashCode() {
        return Objects.hash(this.name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractDatabase)) {
            return false;
        }
        AbstractDatabase abstractDatabase = (AbstractDatabase) obj;
        return Objects.equals(getPath(), abstractDatabase.getPath()) && this.name.equals(abstractDatabase.name);
    }

    @Deprecated
    public long getCount() {
        long count;
        try {
            synchronized (getDbLock()) {
                count = getDefaultCollectionLocked().getCount();
            }
            return count;
        } catch (CouchbaseLiteException e) {
            throw new CouchbaseLiteError("Failed getting default collection", e);
        }
    }

    @Deprecated
    public Document getDocument(String str) {
        Document document;
        synchronized (getDbLock()) {
            try {
                try {
                    document = getDefaultCollectionOrThrow().getDocument(str);
                } catch (CouchbaseLiteException e) {
                    com.couchbase.lite.internal.logging.Log.i(LogDomain.DATABASE, "Failed retrieving document: %s", e, str);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return document;
    }

    @Deprecated
    public void save(MutableDocument mutableDocument) throws CouchbaseLiteException {
        save(mutableDocument, ConcurrencyControl.LAST_WRITE_WINS);
    }

    @Deprecated
    public boolean save(MutableDocument mutableDocument, ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        return getDefaultCollectionOrThrow().save(mutableDocument, concurrencyControl);
    }

    @Deprecated
    public boolean save(MutableDocument mutableDocument, ConflictHandler conflictHandler) throws CouchbaseLiteException {
        Preconditions.assertNotNull(mutableDocument, "document");
        Preconditions.assertNotNull(conflictHandler, "conflictHandler");
        try {
            return getDefaultCollectionOrThrow().save(mutableDocument, conflictHandler);
        } catch (CouchbaseLiteException e) {
            if (!CBLError.Domain.CBLITE.equals(e.getDomain()) || 6 != e.getCode()) {
                throw e;
            }
            throw new CouchbaseLiteError(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("DBClosedOrCollectionDeleted"), e);
        }
    }

    @Deprecated
    public void delete(Document document) throws CouchbaseLiteException {
        delete(document, ConcurrencyControl.LAST_WRITE_WINS);
    }

    @Deprecated
    public boolean delete(Document document, ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        return getDefaultCollectionOrThrow().delete(document, concurrencyControl);
    }

    @Deprecated
    public void purge(Document document) throws CouchbaseLiteException {
        getDefaultCollectionOrThrow().purge(document);
    }

    @Deprecated
    public void purge(String str) throws CouchbaseLiteException {
        getDefaultCollectionOrThrow().purge(str);
    }

    @Deprecated
    public void setDocumentExpiration(String str, Date date) throws CouchbaseLiteException {
        getDefaultCollectionOrThrow().setDocumentExpiration(str, date);
    }

    @Deprecated
    public Date getDocumentExpiration(String str) throws CouchbaseLiteException {
        return getDefaultCollectionOrThrow().getDocumentExpiration(str);
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    @Deprecated
    public ListenerToken addChangeListener(DatabaseChangeListener databaseChangeListener) {
        return addChangeListener((Executor) null, databaseChangeListener);
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    @Deprecated
    public ListenerToken addChangeListener(Executor executor, final DatabaseChangeListener databaseChangeListener) {
        Collection defaultCollectionOrThrow = getDefaultCollectionOrThrow();
        Objects.requireNonNull(databaseChangeListener);
        return defaultCollectionOrThrow.addChangeListener(executor, new CollectionChangeListener() { // from class: com.couchbase.lite.AbstractDatabase$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.ChangeListener
            public final void changed(CollectionChange collectionChange) {
                databaseChangeListener.changed(collectionChange);
            }
        });
    }

    @Deprecated
    public ListenerToken addDocumentChangeListener(String str, DocumentChangeListener documentChangeListener) {
        return addDocumentChangeListener(str, null, documentChangeListener);
    }

    @Deprecated
    public ListenerToken addDocumentChangeListener(String str, Executor executor, DocumentChangeListener documentChangeListener) {
        return getDefaultCollectionOrThrow().addDocumentChangeListener(str, executor, documentChangeListener);
    }

    @Deprecated
    public void removeChangeListener(ListenerToken listenerToken) {
        Preconditions.assertNotNull(listenerToken, C4Replicator.REPLICATOR_AUTH_TOKEN);
        if (listenerToken instanceof ChangeListenerToken) {
            Collection defaultCollectionOrThrow = getDefaultCollectionOrThrow();
            if (((ChangeListenerToken) listenerToken).getKey() == null) {
                defaultCollectionOrThrow.removeCollectionChangeListener(listenerToken);
            } else {
                defaultCollectionOrThrow.removeDocumentChangeListener(listenerToken);
            }
        }
    }

    @Deprecated
    public List<String> getIndexes() throws CouchbaseLiteException {
        return new ArrayList(getDefaultCollectionOrThrow().getIndexes());
    }

    @Deprecated
    public void createIndex(String str, Index index) throws CouchbaseLiteException {
        getDefaultCollectionOrThrow().createIndexInternal(str, index);
    }

    @Deprecated
    public void createIndex(String str, IndexConfiguration indexConfiguration) throws CouchbaseLiteException {
        getDefaultCollectionOrThrow().createIndexInternal(str, indexConfiguration);
    }

    @Deprecated
    public void deleteIndex(String str) throws CouchbaseLiteException {
        getDefaultCollectionOrThrow().deleteIndex(str);
    }

    protected void finalize() throws Throwable {
        try {
            shutdownActiveProcesses(this.activeProcesses);
            shutdownExecutors(this.postExecutor, this.queryExecutor, 0);
        } finally {
            super.finalize();
        }
    }

    Database copy() throws CouchbaseLiteException {
        return new Database(this.name, this.config);
    }

    File getFilePath() {
        String path = getPath();
        if (path == null) {
            return null;
        }
        return new File(path);
    }

    File getDbFile() {
        String dbPath = getDbPath();
        if (dbPath == null) {
            return null;
        }
        return new File(dbPath);
    }

    String getUuid() throws LiteCoreException {
        byte[] publicUUID;
        synchronized (getDbLock()) {
            if (!isOpenLocked()) {
                return null;
            }
            try {
                publicUUID = getOpenC4DbLocked().getPublicUUID();
                e = null;
            } catch (LiteCoreException e) {
                e = e;
                publicUUID = null;
            }
            if (e != null) {
                com.couchbase.lite.internal.logging.Log.w(DOMAIN, "Failed retrieving database UUID", e);
            }
            if (publicUUID == null) {
                return null;
            }
            return PlatformUtils.getEncoder().encodeToString(publicUUID);
        }
    }

    FLSharedKeys getSharedKeys() {
        return this.sharedKeys;
    }

    void verifyCollections(Set<Collection> set) {
        for (Collection collection : set) {
            if (collection == null) {
                throw new IllegalArgumentException("Collection may not be null");
            }
            if (!equals(collection.getDatabase())) {
                throw new IllegalArgumentException("Collection " + collection + " does not belong to database " + getName());
            }
        }
    }

    Set<Collection> getDefaultCollectionAsSet() {
        try {
            Collection defaultCollection = Collection.getDefaultCollection(getDatabase());
            HashSet hashSet = new HashSet();
            hashSet.add(defaultCollection);
            return hashSet;
        } catch (CouchbaseLiteException e) {
            throw new CouchbaseLiteError("Can't get default collection", e);
        }
    }

    C4Collection addC4Collection(String str, String str2) throws LiteCoreException {
        C4Collection c4CollectionAddCollection;
        synchronized (getDbLock()) {
            c4CollectionAddCollection = getOpenC4DbLocked().addCollection(str, str2);
        }
        return c4CollectionAddCollection;
    }

    C4Collection getC4Collection(String str, String str2) throws LiteCoreException {
        C4Collection collection;
        synchronized (getDbLock()) {
            collection = getOpenC4DbLocked().getCollection(str, str2);
        }
        return collection;
    }

    C4Collection getDefaultC4Collection() throws LiteCoreException {
        C4Collection defaultCollection;
        synchronized (getDbLock()) {
            defaultCollection = getOpenC4DbLocked().getDefaultCollection();
        }
        return defaultCollection;
    }

    void beginTransaction() throws CouchbaseLiteException {
        try {
            getOpenC4DbLocked().beginTransaction();
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    void endTransaction(boolean z) throws CouchbaseLiteException {
        try {
            getOpenC4DbLocked().endTransaction(z);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    C4Replicator createRemoteReplicator(Map<Collection, CollectionConfiguration> map, String str, String str2, int i, String str3, String str4, MessageFraming messageFraming, ReplicatorType replicatorType, boolean z, Map<String, Object> map2, C4Replicator.StatusListener statusListener, C4Replicator.DocEndsListener docEndsListener, Replicator replicator, SocketFactory socketFactory) throws LiteCoreException {
        C4Replicator c4ReplicatorCreateRemoteReplicator;
        synchronized (getDbLock()) {
            c4ReplicatorCreateRemoteReplicator = getOpenC4DbLocked().createRemoteReplicator(map, str, str2, i, str3, str4, messageFraming, replicatorType, z, map2, statusListener, docEndsListener, replicator, socketFactory);
        }
        return c4ReplicatorCreateRemoteReplicator;
    }

    C4Replicator createLocalReplicator(Map<Collection, CollectionConfiguration> map, Database database, ReplicatorType replicatorType, boolean z, Map<String, Object> map2, C4Replicator.StatusListener statusListener, C4Replicator.DocEndsListener docEndsListener, Replicator replicator) throws LiteCoreException {
        C4Replicator c4ReplicatorCreateLocalReplicator;
        synchronized (getDbLock()) {
            c4ReplicatorCreateLocalReplicator = getOpenC4DbLocked().createLocalReplicator(map, database.getOpenC4DbLocked(), replicatorType, z, map2, statusListener, docEndsListener, replicator);
        }
        return c4ReplicatorCreateLocalReplicator;
    }

    C4Replicator createMessageEndpointReplicator(Set<Collection> set, C4Socket c4Socket, Map<String, Object> map, C4Replicator.StatusListener statusListener) throws LiteCoreException {
        C4Replicator c4ReplicatorCreateMessageEndpointReplicator;
        synchronized (getDbLock()) {
            c4ReplicatorCreateMessageEndpointReplicator = getOpenC4DbLocked().createMessageEndpointReplicator(set, c4Socket, map, statusListener);
        }
        return c4ReplicatorCreateMessageEndpointReplicator;
    }

    void addActiveReplicator(final AbstractReplicator abstractReplicator) {
        synchronized (getDbLock()) {
            assertOpenUnchecked();
            registerProcess(new ActiveProcess<AbstractReplicator>(abstractReplicator) { // from class: com.couchbase.lite.AbstractDatabase.1
                @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
                public void stop() {
                    abstractReplicator.stop();
                }

                @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
                public boolean isActive() {
                    return !ReplicatorActivityLevel.STOPPED.equals(abstractReplicator.getState());
                }
            });
        }
    }

    void removeActiveReplicator(AbstractReplicator abstractReplicator) {
        unregisterProcess(abstractReplicator);
    }

    void resolveReplicationConflict(ConflictResolver conflictResolver, ReplicatedDocument replicatedDocument, AbstractReplicator.ConflictResolutionTask conflictResolutionTask) {
        CouchbaseLiteException couchbaseLiteException;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 13) {
                couchbaseLiteException = new CouchbaseLiteException("Too many attempts to resolve a conflicted document(" + i2 + "): " + replicatedDocument, CBLError.Domain.CBLITE, 10);
                break;
            }
            String scope = replicatedDocument.getScope();
            String collection = replicatedDocument.getCollection();
            try {
                try {
                    Collection collection2 = Collection.getCollection(getDatabase(), scope, collection);
                    if (collection2 == null) {
                        couchbaseLiteException = new CouchbaseLiteException("Cannot find collection " + getName() + "." + scope + "." + collection, CBLError.Domain.CBLITE, 10);
                        break;
                    }
                    resolveConflictOnce(conflictResolver, collection2, replicatedDocument.getID());
                    conflictResolutionTask.onResolved(null);
                    return;
                } catch (ConflictResolutionException e) {
                    com.couchbase.lite.internal.logging.Log.w(DOMAIN, "Conflict already resolved: %s", e.getMessage());
                    couchbaseLiteException = null;
                }
            } catch (CouchbaseLiteException e2) {
                try {
                    if (!CouchbaseLiteException.isConflict(e2)) {
                        couchbaseLiteException = e2;
                        break;
                    }
                    i = i2;
                } catch (RuntimeException e3) {
                    String message = e3.getMessage();
                    if (message == null) {
                        message = "Conflict resolution failed";
                    }
                    couchbaseLiteException = new CouchbaseLiteException(message, e3, CBLError.Domain.CBLITE, 10);
                }
            }
        }
        conflictResolutionTask.onResolved(couchbaseLiteException);
    }

    void setCookies(URI uri, List<String> list, boolean z) {
        try {
            synchronized (getDbLock()) {
                try {
                    C4Database openC4DbLocked = getOpenC4DbLocked();
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        openC4DbLocked.setCookie(uri, it.next(), z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (LiteCoreException e) {
            com.couchbase.lite.internal.logging.Log.w(DOMAIN, "Cannot save cookies for " + uri, e);
        }
    }

    String getCookies(URI uri) {
        String cookies;
        try {
            synchronized (getDbLock()) {
                cookies = getOpenC4DbLocked().getCookies(uri);
            }
            return cookies;
        } catch (LiteCoreException e) {
            com.couchbase.lite.internal.logging.Log.w(DOMAIN, "Cannot get cookies for " + uri, e);
            return null;
        }
    }

    void registerProcess(ActiveProcess<?> activeProcess) {
        synchronized (this.activeProcesses) {
            this.activeProcesses.add(activeProcess);
        }
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Added active process(%s): %s", getName(), activeProcess);
    }

    <T> void unregisterProcess(T t) {
        synchronized (this.activeProcesses) {
            this.activeProcesses.remove(new ActiveProcess(t));
        }
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Removed active process(%s): %s", getName(), t);
        verifyActiveProcesses();
    }

    C4Query createJsonQuery(String str) throws LiteCoreException {
        C4Query c4QueryCreateJsonQuery;
        synchronized (getDbLock()) {
            c4QueryCreateJsonQuery = getOpenC4DbLocked().createJsonQuery(str);
        }
        return c4QueryCreateJsonQuery;
    }

    C4Query createN1qlQuery(String str) throws LiteCoreException {
        C4Query c4QueryCreateN1qlQuery;
        synchronized (getDbLock()) {
            c4QueryCreateN1qlQuery = getOpenC4DbLocked().createN1qlQuery(str);
        }
        return c4QueryCreateN1qlQuery;
    }

    FLEncoder getSharedFleeceEncoder() {
        FLEncoder sharedFleeceEncoder;
        synchronized (getDbLock()) {
            sharedFleeceEncoder = getOpenC4DbLocked().getSharedFleeceEncoder();
        }
        return sharedFleeceEncoder;
    }

    private Collection getDefaultCollectionOrThrow() {
        Collection defaultCollectionLocked;
        try {
            synchronized (getDbLock()) {
                assertOpenUnchecked();
                defaultCollectionLocked = getDefaultCollectionLocked();
            }
            return defaultCollectionLocked;
        } catch (CouchbaseLiteException e) {
            throw new CouchbaseLiteError(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("DBClosedOrCollectionDeleted"), e);
        }
    }

    private Collection getDefaultCollectionLocked() throws CouchbaseLiteException {
        Collection collection = this.defaultCollection;
        if (collection == null) {
            this.defaultCollection = Collection.getDefaultCollection(getDatabase());
        } else if (!collection.isValid()) {
            throw new CouchbaseLiteException("Database " + getName() + " default collection is invalid");
        }
        return this.defaultCollection;
    }

    private C4Database openC4Db() throws CouchbaseLiteException {
        String directory = this.config.getDirectory();
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Opening db %s at path %s", this, directory);
        try {
            return C4Database.getDatabase(directory, this.name, this.config.isFullSync(), this.config.isMMapEnabled(), getEncryptionAlgorithm(), getEncryptionKey());
        } catch (LiteCoreException e) {
            int i = e.code;
            if (i == 20) {
                throw new CouchbaseLiteException("The provided encryption key was incorrect.", e, CBLError.Domain.CBLITE, e.code);
            }
            if (i == 11) {
                throw new CouchbaseLiteException("CreateDBDirectoryFailed", e, CBLError.Domain.CBLITE, e.code);
            }
            throw CouchbaseLiteException.convertException(e);
        }
    }

    private void resolveConflictOnce(ConflictResolver conflictResolver, Collection collection, String str) throws ConflictResolutionException, CouchbaseLiteException {
        Document documentWithDeleted;
        Document conflictingRevision;
        Document documentResolveConflict;
        synchronized (getDbLock()) {
            documentWithDeleted = Document.getDocumentWithDeleted(collection, str);
            conflictingRevision = getConflictingRevision(collection, str);
        }
        if (documentWithDeleted.isDeleted() && conflictingRevision.isDeleted()) {
            documentResolveConflict = conflictingRevision;
        } else {
            if (conflictResolver == null) {
                conflictResolver = ConflictResolver.DEFAULT;
            }
            documentResolveConflict = resolveConflict(conflictResolver, str, documentWithDeleted, conflictingRevision);
        }
        synchronized (getDbLock()) {
            try {
                beginTransaction();
                try {
                    saveResolvedDocument(documentResolveConflict, documentWithDeleted, conflictingRevision);
                    endTransaction(true);
                } catch (Throwable th) {
                    endTransaction(false);
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private Document getConflictingRevision(Collection collection, String str) throws ConflictResolutionException, CouchbaseLiteException {
        Document documentWithRevisions = Document.getDocumentWithRevisions(collection, str);
        try {
            if (documentWithRevisions.selectConflictingRevision()) {
                return documentWithRevisions;
            }
            throw new ConflictResolutionException("Unable to select conflicting revision for doc '" + str + "'. Skipping.");
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    private Document resolveConflict(ConflictResolver conflictResolver, String str, Document document, Document document2) throws CouchbaseLiteException {
        LogDomain logDomain = DOMAIN;
        com.couchbase.lite.internal.logging.Log.d(logDomain, "Resolving doc '%s' (local=%s and remote=%s) with resolver %s", str, document.getRevisionID(), document2.getRevisionID(), conflictResolver);
        Collection collection = document.getCollection();
        if (collection == null) {
            throw new CouchbaseLiteError("Local doc does not belong to any collection: " + str);
        }
        Document documentRunClientResolver = runClientResolver(conflictResolver, str, document, document2);
        if (documentRunClientResolver == null) {
            return null;
        }
        Collection collection2 = documentRunClientResolver.getCollection();
        if (collection2 == null) {
            documentRunClientResolver.setCollection(collection);
            collection2 = collection;
        }
        if (!collection.equals(collection2)) {
            String str2 = String.format(WARN_WRONG_COLLECTION, str, collection2, collection);
            com.couchbase.lite.internal.logging.Log.w(logDomain, str2);
            throw new CouchbaseLiteException(str2, CBLError.Domain.CBLITE, 10);
        }
        if (str.equals(documentRunClientResolver.getId())) {
            return documentRunClientResolver;
        }
        com.couchbase.lite.internal.logging.Log.w(logDomain, WARN_WRONG_ID, documentRunClientResolver.getId(), str);
        return new MutableDocument(str, documentRunClientResolver);
    }

    private Document runClientResolver(final ConflictResolver conflictResolver, String str, Document document, Document document2) throws CouchbaseLiteException {
        if (document.isDeleted()) {
            document = null;
        }
        if (document2.isDeleted()) {
            document2 = null;
        }
        final Conflict conflict = new Conflict(document, document2);
        ClientTask clientTask = new ClientTask(new Callable() { // from class: com.couchbase.lite.AbstractDatabase$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return conflictResolver.resolve(conflict);
            }
        });
        clientTask.execute();
        Exception failure = clientTask.getFailure();
        if (failure != null) {
            String str2 = String.format(ERROR_RESOLVER_FAILED, str, failure.getLocalizedMessage());
            com.couchbase.lite.internal.logging.Log.w(DOMAIN, str2, failure);
            throw new CouchbaseLiteException(str2, failure, CBLError.Domain.CBLITE, 10);
        }
        return (Document) clientTask.getResult();
    }

    private void saveResolvedDocument(Document document, Document document2, Document document3) throws CouchbaseLiteException {
        C4Document c4doc;
        if (document == null) {
            if (document3.isDeleted()) {
                document = document3;
            } else if (document2.isDeleted()) {
                document = document2;
            }
        }
        try {
            saveResolvedDocumentWithFlags(document, document2, document3, (document == null || (c4doc = document.getC4doc()) == null) ? 0 : c4doc.getSelectedFlags());
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    private void saveResolvedDocumentWithFlags(Document document, Document document2, Document document3, int i) throws LiteCoreException {
        byte[] content;
        if (document == document3) {
            content = null;
        } else if (document == null || document.isDeleted()) {
            i |= 1;
            FLEncoder sharedFleeceEncoder = getSharedFleeceEncoder();
            try {
                sharedFleeceEncoder.writeValue(Collections.EMPTY_MAP);
                byte[] bArrFinish = sharedFleeceEncoder.finish();
                sharedFleeceEncoder.close();
                content = bArrFinish;
            } catch (Throwable th) {
                if (sharedFleeceEncoder != null) {
                    try {
                        sharedFleeceEncoder.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } else {
            FLSliceResult fLSliceResultEncode = document.encode();
            try {
                if (C4Document.dictContainsBlobs(fLSliceResultEncode, this.sharedKeys)) {
                    i |= 8;
                }
                content = fLSliceResultEncode.getContent();
                fLSliceResultEncode.close();
            } catch (Throwable th3) {
                if (fLSliceResultEncode != null) {
                    try {
                        fLSliceResultEncode.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
        C4Document c4Document = (C4Document) Preconditions.assertNotNull(document2.getC4doc(), "raw doc is null");
        c4Document.resolveConflict(document3.getRevisionID(), document2.getRevisionID(), content, i);
        c4Document.save(0);
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Conflict resolved as doc '%s' rev %s", document2.getId(), c4Document.getRevID());
    }

    private void verifyActiveProcesses() {
        HashSet<ActiveProcess> hashSet;
        HashSet hashSet2;
        synchronized (this.activeProcesses) {
            hashSet = new HashSet(this.activeProcesses);
        }
        HashSet hashSet3 = new HashSet();
        for (ActiveProcess activeProcess : hashSet) {
            if (!activeProcess.isActive()) {
                com.couchbase.lite.internal.logging.Log.i(DOMAIN, "Found dead db process: " + activeProcess);
                hashSet3.add(activeProcess);
            }
        }
        if (!hashSet3.isEmpty()) {
            synchronized (this.activeProcesses) {
                this.activeProcesses.removeAll(hashSet3);
            }
        }
        if (this.closeLatch == null) {
            return;
        }
        synchronized (this.activeProcesses) {
            hashSet2 = new HashSet(this.activeProcesses);
        }
        int size = hashSet2.size();
        com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Active processes %s: %d", getName(), Integer.valueOf(size));
        if (size <= 0) {
            this.closeLatch.countDown();
            return;
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            com.couchbase.lite.internal.logging.Log.d(DOMAIN, " processes: %s", (ActiveProcess) it.next());
        }
    }

    private void shutdown(boolean z, Fn.ConsumerThrows<C4Database, LiteCoreException> consumerThrows) throws CouchbaseLiteException {
        HashSet hashSet;
        synchronized (getDbLock()) {
            try {
                boolean zIsOpenLocked = isOpenLocked();
                com.couchbase.lite.internal.logging.Log.d(DOMAIN, "Shutdown (%b, %b)", Boolean.valueOf(z), Boolean.valueOf(zIsOpenLocked));
                if (z || zIsOpenLocked) {
                    C4Database openC4DbLocked = getOpenC4DbLocked();
                    setC4DatabaseLocked(null);
                    this.closeLatch = new CountDownLatch(1);
                    synchronized (this.activeProcesses) {
                        try {
                            hashSet = this.activeProcesses.isEmpty() ? null : new HashSet(this.activeProcesses);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    shutdownActiveProcesses(hashSet);
                    int i = 0;
                    while (true) {
                        try {
                            verifyActiveProcesses();
                            if (i >= 5 && this.closeLatch.getCount() > 0) {
                                throw new CouchbaseLiteException("Shutdown failed", CBLError.Domain.CBLITE, 16);
                            }
                            if (this.closeLatch.await(6L, TimeUnit.SECONDS)) {
                                break;
                            } else {
                                i++;
                            }
                        } catch (InterruptedException unused) {
                        }
                    }
                    synchronized (getDbLock()) {
                        try {
                            consumerThrows.accept(openC4DbLocked);
                        } catch (LiteCoreException e) {
                            throw CouchbaseLiteException.convertException(e);
                        }
                    }
                    shutdownExecutors(this.postExecutor, this.queryExecutor, 5);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void shutdownActiveProcesses(java.util.Collection<ActiveProcess<?>> collection) {
        if (collection == null) {
            return;
        }
        Iterator<ActiveProcess<?>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().stop();
        }
    }

    private void shutdownExecutors(ExecutionService.CloseableExecutor closeableExecutor, ExecutionService.CloseableExecutor closeableExecutor2, int i) {
        if (closeableExecutor != null) {
            closeableExecutor.stop(i, TimeUnit.SECONDS);
        }
        if (closeableExecutor2 != null) {
            closeableExecutor2.stop(i, TimeUnit.SECONDS);
        }
    }

    private void fixHydrogenBug(ImmutableDatabaseConfiguration immutableDatabaseConfiguration, String str) throws CouchbaseLiteException {
        String absolutePath = CouchbaseLiteInternal.getDefaultDbDir().getAbsolutePath();
        if (absolutePath.equals(immutableDatabaseConfiguration.getDirectory())) {
            File file = new File(absolutePath);
            File file2 = new File(file, ".couchbase");
            if (exists(str, file2) && !exists(str, file)) {
                try {
                    Database.copy(C4Database.getDatabaseFile(file2, str), str, immutableDatabaseConfiguration);
                } catch (CouchbaseLiteException e) {
                    try {
                        FileUtils.eraseFileOrDir(C4Database.getDatabaseFile(file, str));
                    } catch (Exception unused) {
                    }
                    throw e;
                }
            }
        }
    }
}
