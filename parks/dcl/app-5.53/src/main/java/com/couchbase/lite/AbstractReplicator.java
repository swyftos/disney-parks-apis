package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.ImmutableReplicatorConfiguration;
import com.couchbase.lite.internal.ReplicationCollection;
import com.couchbase.lite.internal.SocketFactory;
import com.couchbase.lite.internal.core.C4DocumentEnded;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.C4ReplicatorStatus;
import com.couchbase.lite.internal.exec.ExecutionService;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.listener.Listenable;
import com.couchbase.lite.internal.replicator.BaseReplicator;
import com.couchbase.lite.internal.replicator.CBLCookieStore;
import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.internal.utils.StringUtils;
import java.net.URI;
import java.security.cert.Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class AbstractReplicator extends BaseReplicator implements Listenable<ReplicatorChange, ReplicatorChangeListener> {
    private static final LogDomain LOG_DOMAIN = LogDomain.REPLICATOR;
    private boolean closed;
    private final ImmutableReplicatorConfiguration config;
    private volatile String desc;
    private CouchbaseLiteException lastError;
    private final SocketFactory socketFactory;
    private final ExecutionService.CloseableExecutor concurrentExecutor = CouchbaseLiteInternal.getExecutionService().getConcurrentExecutor();
    private final AtomicReference<List<Certificate>> serverCertificates = new AtomicReference<>();
    private final Set<ReplicatorChangeListenerToken> changeListeners = new HashSet();
    private final Set<DocumentReplicationListenerToken> docEndedListeners = new HashSet();
    private ReplicatorStatus status = ReplicatorStatus.INIT;
    private final Set<ConflictResolutionTask> pendingResolutions = new HashSet();
    private final Deque<C4ReplicatorStatus> pendingStatusNotifications = new LinkedList();

    protected abstract C4Replicator createReplicatorForTarget(Endpoint endpoint) throws LiteCoreException;

    protected abstract void handleOffline(ReplicatorActivityLevel replicatorActivityLevel, boolean z);

    class ConflictResolutionTask implements Runnable {
        private final AtomicBoolean cancelled = new AtomicBoolean(false);
        private final Database db;
        private final ReplicatedDocument rDoc;
        private final ConflictResolver resolver;

        ConflictResolutionTask(Database database, ConflictResolver conflictResolver, ReplicatedDocument replicatedDocument) {
            this.db = database;
            this.resolver = conflictResolver;
            this.rDoc = replicatedDocument;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.cancelled.get()) {
                return;
            }
            this.db.resolveReplicationConflict(this.resolver, this.rDoc, this);
        }

        public void cancel() {
            this.cancelled.set(true);
        }

        public boolean isCancelled() {
            return this.cancelled.get();
        }

        public void onResolved(CouchbaseLiteException couchbaseLiteException) {
            this.rDoc.setError(couchbaseLiteException);
            AbstractReplicator.this.onConflictResolved(this, this.rDoc);
        }
    }

    static class ReplicatorCookieStore implements CBLCookieStore {
        private final Database db;

        ReplicatorCookieStore(Database database) {
            this.db = database;
        }

        @Override // com.couchbase.lite.internal.replicator.CBLCookieStore
        public void setCookies(URI uri, List<String> list, boolean z) {
            this.db.setCookies(uri, list, z);
        }

        @Override // com.couchbase.lite.internal.replicator.CBLCookieStore
        public String getCookies(URI uri) {
            String cookies;
            synchronized (this.db.getDbLock()) {
                cookies = !this.db.isOpenLocked() ? null : this.db.getCookies(uri);
            }
            return cookies;
        }
    }

    static boolean isStopped(C4ReplicatorStatus c4ReplicatorStatus) {
        return c4ReplicatorStatus.getActivityLevel() == 0;
    }

    static boolean isOffline(C4ReplicatorStatus c4ReplicatorStatus) {
        return c4ReplicatorStatus.getActivityLevel() == 1;
    }

    protected AbstractReplicator(ReplicatorConfiguration replicatorConfiguration) {
        Preconditions.assertNotNull(replicatorConfiguration, "config");
        this.config = new ImmutableReplicatorConfiguration(replicatorConfiguration);
        this.socketFactory = new SocketFactory(replicatorConfiguration, new ReplicatorCookieStore(getDatabase()), new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda9
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                this.f$0.setServerCertificates((List) obj);
            }
        });
    }

    public void start() {
        start(false);
    }

    public void start(boolean z) {
        LogDomain logDomain = LOG_DOMAIN;
        com.couchbase.lite.internal.logging.Log.i(logDomain, "Replicator(%s) starting: %s", getId(), this);
        getDatabase().addActiveReplicator(this);
        try {
            C4Replicator orCreateC4Replicator = getOrCreateC4Replicator();
            synchronized (getReplicatorLock()) {
                try {
                    orCreateC4Replicator.start(z);
                    C4ReplicatorStatus status = orCreateC4Replicator.getStatus();
                    if (status == null) {
                        status = new C4ReplicatorStatus(0, 1, 10);
                    }
                    dispatchStatusChange(orCreateC4Replicator, updateStatus(status));
                } catch (Throwable th) {
                    throw th;
                }
            }
            com.couchbase.lite.internal.logging.Log.d(logDomain, "Replicator(%s) started: %s", getId(), this);
        } catch (LiteCoreException e) {
            throw new CouchbaseLiteError("Failed to create replicator", e);
        }
    }

    public void stop() {
        HashSet hashSet;
        C4Replicator c4Replicator = getC4Replicator();
        com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "Replicator(%s) stopped: %s", getId(), this);
        if (c4Replicator == null) {
            return;
        }
        synchronized (getReplicatorLock()) {
            hashSet = new HashSet(this.pendingResolutions);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((ConflictResolutionTask) it.next()).cancel();
        }
        c4Replicator.stop();
    }

    public ReplicatorConfiguration getConfig() {
        return new ReplicatorConfiguration(this.config);
    }

    public ReplicatorStatus getStatus() {
        ReplicatorStatus replicatorStatus;
        synchronized (getReplicatorLock()) {
            replicatorStatus = new ReplicatorStatus(this.status);
        }
        return replicatorStatus;
    }

    public List<Certificate> getServerCertificates() {
        List<Certificate> list = this.serverCertificates.get();
        if (list == null || list.isEmpty()) {
            return null;
        }
        return new ArrayList(list);
    }

    @Deprecated
    public Set<String> getPendingDocumentIds() throws CouchbaseLiteException {
        return getPendingDocIds("_default", "_default");
    }

    public Set<String> getPendingDocumentIds(Collection collection) throws CouchbaseLiteException {
        return getPendingDocIds(collection.getScope().getName(), collection.getName());
    }

    @Deprecated
    public boolean isDocumentPending(String str) throws CouchbaseLiteException {
        return isDocPending(str, "_default", "_default");
    }

    public boolean isDocumentPending(String str, Collection collection) throws CouchbaseLiteException {
        return isDocPending(str, collection.getScope().getName(), collection.getName());
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(ReplicatorChangeListener replicatorChangeListener) {
        Preconditions.assertNotNull(replicatorChangeListener, "listener");
        return addChangeListener((Executor) null, replicatorChangeListener);
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(Executor executor, ReplicatorChangeListener replicatorChangeListener) {
        Preconditions.assertNotNull(replicatorChangeListener, "listener");
        ReplicatorChangeListenerToken replicatorChangeListenerToken = new ReplicatorChangeListenerToken(executor, replicatorChangeListener, new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                this.f$0.removeReplicationListener((ListenerToken) obj);
            }
        });
        synchronized (getReplicatorLock()) {
            this.changeListeners.add(replicatorChangeListenerToken);
        }
        return replicatorChangeListenerToken;
    }

    public ListenerToken addDocumentReplicationListener(DocumentReplicationListener documentReplicationListener) {
        Preconditions.assertNotNull(documentReplicationListener, "listener");
        return addDocumentReplicationListener(null, documentReplicationListener);
    }

    public ListenerToken addDocumentReplicationListener(Executor executor, DocumentReplicationListener documentReplicationListener) {
        Preconditions.assertNotNull(documentReplicationListener, "listener");
        DocumentReplicationListenerToken documentReplicationListenerToken = new DocumentReplicationListenerToken(executor, documentReplicationListener, new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                this.f$0.removeDocumentReplicationListener((ListenerToken) obj);
            }
        });
        synchronized (getReplicatorLock()) {
            this.docEndedListeners.add(documentReplicationListenerToken);
            setProgressLevel();
        }
        return documentReplicationListenerToken;
    }

    @Deprecated
    public void removeChangeListener(ListenerToken listenerToken) {
        Preconditions.assertNotNull(listenerToken, C4Replicator.REPLICATOR_AUTH_TOKEN);
        synchronized (getReplicatorLock()) {
            try {
                if (listenerToken instanceof ReplicatorChangeListenerToken) {
                    removeReplicationListener(listenerToken);
                } else {
                    if (listenerToken instanceof DocumentReplicationListenerToken) {
                        removeDocumentReplicationListener(listenerToken);
                        return;
                    }
                    throw new IllegalArgumentException("unexpected token: " + listenerToken);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ReplicatorStatus replicatorStatus;
        synchronized (getReplicatorLock()) {
            try {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                ReplicatorActivityLevel activityLevel = this.status.getActivityLevel();
                ReplicatorActivityLevel replicatorActivityLevel = ReplicatorActivityLevel.STOPPED;
                HashSet hashSet = null;
                if (activityLevel != replicatorActivityLevel) {
                    HashSet hashSet2 = new HashSet(this.changeListeners);
                    replicatorStatus = new ReplicatorStatus(replicatorActivityLevel, this.status.getProgress(), null);
                    this.status = replicatorStatus;
                    hashSet = hashSet2;
                } else {
                    replicatorStatus = null;
                }
                closeC4Replicator();
                com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "Replicator(%s) closed: %s", getId(), this);
                if (hashSet == null || hashSet.isEmpty()) {
                    return;
                }
                postChange(true, new ReplicatorChange((Replicator) this, replicatorStatus), hashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isClosed() {
        boolean z;
        synchronized (getReplicatorLock()) {
            z = this.closed;
        }
        return z;
    }

    public String toString() {
        if (this.desc == null) {
            this.desc = description();
        }
        return this.desc + " $" + getC4Replicator();
    }

    protected final C4Replicator getLocalC4Replicator(Database database) throws LiteCoreException {
        return getDatabase().createLocalReplicator(this.config.getCollectionConfigs(), database, this.config.getType(), this.config.isContinuous(), this.config.getConnectionOptions(), new AbstractReplicator$$ExternalSyntheticLambda2(this), new AbstractReplicator$$ExternalSyntheticLambda3(this), (Replicator) this);
    }

    protected final C4Replicator getRemoteC4Replicator(URI uri) throws LiteCoreException {
        int iMax = Math.max(0, uri.getPort());
        Deque<String> dequeSplitPath = splitPath(uri.getPath());
        return getDatabase().createRemoteReplicator(this.config.getCollectionConfigs(), uri.getScheme(), uri.getHost(), iMax, "/" + StringUtils.join("/", dequeSplitPath), dequeSplitPath.size() <= 0 ? "" : dequeSplitPath.removeLast(), MessageFraming.NO_FRAMING, this.config.getType(), this.config.isContinuous(), this.config.getConnectionOptions(), new AbstractReplicator$$ExternalSyntheticLambda2(this), new AbstractReplicator$$ExternalSyntheticLambda3(this), (Replicator) this, this.socketFactory);
    }

    protected final C4Replicator getMessageC4Replicator(MessageFraming messageFraming) throws LiteCoreException {
        return getDatabase().createRemoteReplicator(this.config.getCollectionConfigs(), C4Replicator.MESSAGE_SCHEME, null, 0, null, null, messageFraming, this.config.getType(), this.config.isContinuous(), this.config.getConnectionOptions(), new AbstractReplicator$$ExternalSyntheticLambda2(this), new AbstractReplicator$$ExternalSyntheticLambda3(this), (Replicator) this, this.socketFactory);
    }

    void dispatchStatusChange(C4Replicator c4Replicator, final C4ReplicatorStatus c4ReplicatorStatus) {
        this.dispatcher.execute(new Runnable() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.statusChanged(c4ReplicatorStatus);
            }
        });
    }

    void dispatchDocumentsEnded(final List<C4DocumentEnded> list, final boolean z) {
        this.dispatcher.execute(new Runnable() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.documentsEnded(list, z);
            }
        });
    }

    CouchbaseLiteException getLastError() {
        return this.lastError;
    }

    ReplicatorActivityLevel getState() {
        ReplicatorActivityLevel activityLevel;
        synchronized (getReplicatorLock()) {
            activityLevel = this.status.getActivityLevel();
        }
        return activityLevel;
    }

    void onConflictResolved(ConflictResolutionTask conflictResolutionTask, ReplicatedDocument replicatedDocument) {
        ArrayList<C4ReplicatorStatus> arrayList;
        boolean zIsCancelled = conflictResolutionTask.isCancelled();
        com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "%s: conflict resolution %s: %s", replicatedDocument.getError(), getId(), zIsCancelled ? "cancelled" : "completed", replicatedDocument.getID());
        synchronized (getReplicatorLock()) {
            try {
                this.pendingResolutions.remove(conflictResolutionTask);
                if (this.pendingResolutions.isEmpty()) {
                    arrayList = new ArrayList(this.pendingStatusNotifications);
                    this.pendingStatusNotifications.clear();
                } else {
                    arrayList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!zIsCancelled) {
            notifyDocumentEnded(false, Arrays.asList(replicatedDocument));
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (final C4ReplicatorStatus c4ReplicatorStatus : arrayList) {
            this.dispatcher.execute(new Runnable() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.statusChanged(c4ReplicatorStatus);
                }
            });
        }
    }

    void notifyDocumentEnded(boolean z, List<ReplicatedDocument> list) {
        HashSet hashSet;
        DocumentReplication documentReplication = new DocumentReplication((Replicator) this, z, list);
        com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "%s: document ended: %s", getId(), documentReplication);
        synchronized (getReplicatorLock()) {
            hashSet = new HashSet(this.docEndedListeners);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((DocumentReplicationListenerToken) it.next()).postChange(documentReplication);
        }
    }

    SocketFactory getSocketFactory() {
        return this.socketFactory;
    }

    int getListenerCount() {
        int size;
        synchronized (getReplicatorLock()) {
            size = this.changeListeners.size() + this.docEndedListeners.size();
        }
        return size;
    }

    int getDocEndListenerCount() {
        int size;
        synchronized (getReplicatorLock()) {
            size = this.docEndedListeners.size();
        }
        return size;
    }

    int getReplicatorListenerCount() {
        int size;
        synchronized (getReplicatorLock()) {
            size = this.changeListeners.size();
        }
        return size;
    }

    void runTaskConcurrently(Runnable runnable) {
        this.concurrentExecutor.execute(runnable);
    }

    private Set<String> getPendingDocIds(String str, String str2) throws CouchbaseLiteException {
        if (this.config.getType().equals(ReplicatorType.PULL)) {
            throw new CouchbaseLiteException("PullOnlyPendingDocIDs", CBLError.Domain.CBLITE, 19);
        }
        verifyCollection(str, str2);
        try {
            return Collections.unmodifiableSet(getOrCreateC4Replicator().getPendingDocIDs(str, str2));
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Failed fetching pending documentIds");
        }
    }

    private boolean isDocPending(String str, String str2, String str3) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str, "document ID");
        if (this.config.getType().equals(ReplicatorType.PULL)) {
            throw new CouchbaseLiteException("PullOnlyPendingDocIDs", CBLError.Domain.CBLITE, 19);
        }
        verifyCollection(str2, str3);
        try {
            return getOrCreateC4Replicator().isDocumentPending(str, str2, str3);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Failed getting document pending status");
        }
    }

    private void verifyCollection(final String str, final String str2) {
        if (Fn.firstOrNull(this.config.getCollectionConfigs().keySet(), new Fn.Predicate() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.Predicate
            public final boolean test(Object obj) {
                return AbstractReplicator.$r8$lambda$yHG9PN6w5KEd8zNo694nk6llQXY(str, str2, (Collection) obj);
            }
        }) != null) {
            return;
        }
        throw new IllegalArgumentException("This replicator is not replicating the collection " + str + "." + str2);
    }

    public static /* synthetic */ boolean $r8$lambda$yHG9PN6w5KEd8zNo694nk6llQXY(String str, String str2, Collection collection) {
        return str.equals(collection.getScope().getName()) && str2.equals(collection.getName());
    }

    private C4Replicator getOrCreateC4Replicator() throws LiteCoreException {
        synchronized (getDatabase().getDbLock()) {
            if (this.closed) {
                throw new CouchbaseLiteError("Attempt to operate on a closed replicator");
            }
            C4Replicator c4Replicator = getC4Replicator();
            if (c4Replicator != null) {
                c4Replicator.setOptions(FLEncoder.encodeMap(this.config.getConnectionOptions()));
                synchronized (getReplicatorLock()) {
                    setProgressLevel();
                }
                return c4Replicator;
            }
            C4Replicator c4ReplicatorCreateReplicatorForTarget = createReplicatorForTarget(this.config.getTarget());
            synchronized (getReplicatorLock()) {
                setC4Replicator(c4ReplicatorCreateReplicatorForTarget);
                setProgressLevel();
            }
            return c4ReplicatorCreateReplicatorForTarget;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statusChanged(C4ReplicatorStatus c4ReplicatorStatus) {
        synchronized (getReplicatorLock()) {
            try {
                com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "%s: status changed: (%d, %d) @%s", getId(), Integer.valueOf(this.pendingResolutions.size()), Integer.valueOf(this.pendingStatusNotifications.size()), c4ReplicatorStatus);
                if (this.config.isContinuous()) {
                    handleOffline(this.status.getActivityLevel(), !isOffline(c4ReplicatorStatus));
                }
                if (!this.pendingResolutions.isEmpty()) {
                    this.pendingStatusNotifications.add(c4ReplicatorStatus);
                }
                if (this.pendingStatusNotifications.isEmpty()) {
                    updateStatus(c4ReplicatorStatus);
                    postChange(isStopped(c4ReplicatorStatus), new ReplicatorChange((Replicator) this, getStatus()), new HashSet(this.changeListeners));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void postChange(boolean z, final ReplicatorChange replicatorChange, Set<ReplicatorChangeListenerToken> set) {
        if (z) {
            getDatabase().removeActiveReplicator(this);
        }
        Fn.forAll(set, new Fn.Consumer() { // from class: com.couchbase.lite.AbstractReplicator$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((ReplicatorChangeListenerToken) obj).postChange(replicatorChange);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void documentsEnded(List<C4DocumentEnded> list, boolean z) {
        com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "%s: documents ended: %d", getId(), Integer.valueOf(list.size()));
        ArrayList arrayList = new ArrayList();
        for (C4DocumentEnded c4DocumentEnded : list) {
            if (c4DocumentEnded.docId == null) {
                com.couchbase.lite.internal.logging.Log.d(LOG_DOMAIN, "%s: DocId is null in document end: ", getId(), c4DocumentEnded);
            } else {
                ReplicationCollection binding = ReplicationCollection.getBinding(c4DocumentEnded.token);
                if (binding == null) {
                    com.couchbase.lite.internal.logging.Log.d(LOG_DOMAIN, "%s: No collection for document end: ", getId(), c4DocumentEnded);
                } else {
                    int errorCode = c4DocumentEnded.getErrorCode();
                    CouchbaseLiteException couchbaseLiteException = errorCode == 0 ? null : CouchbaseLiteException.toCouchbaseLiteException(c4DocumentEnded.getErrorDomain(), errorCode, c4DocumentEnded.getErrorInfo());
                    ReplicatedDocument replicatedDocument = new ReplicatedDocument(binding.scope, binding.name, c4DocumentEnded.docId, c4DocumentEnded.flags, couchbaseLiteException);
                    if (z || !CouchbaseLiteException.isConflict(couchbaseLiteException)) {
                        arrayList.add(replicatedDocument);
                    } else {
                        queueConflictResolution(replicatedDocument, binding.getConflictResolver());
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        notifyDocumentEnded(z, arrayList);
    }

    private C4ReplicatorStatus updateStatus(C4ReplicatorStatus c4ReplicatorStatus) {
        ReplicatorStatus replicatorStatus = this.status;
        this.status = new ReplicatorStatus(c4ReplicatorStatus);
        int errorCode = c4ReplicatorStatus.getErrorCode();
        if (errorCode != 0) {
            this.lastError = this.status.getError();
        }
        com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "%s: state changed(%d): %s => %s(%d/%d)", getId(), Integer.valueOf(errorCode), replicatorStatus.getActivityLevel(), this.status.getActivityLevel(), Long.valueOf(c4ReplicatorStatus.getProgressUnitsCompleted()), Long.valueOf(c4ReplicatorStatus.getProgressUnitsTotal()));
        return new C4ReplicatorStatus(c4ReplicatorStatus);
    }

    private void queueConflictResolution(ReplicatedDocument replicatedDocument, ConflictResolver conflictResolver) {
        Database database = getDatabase();
        com.couchbase.lite.internal.logging.Log.i(LOG_DOMAIN, "%s: found conflicting version of '%s.%s.%s#%s'", getId(), database.getName(), replicatedDocument.getScope(), replicatedDocument.getCollection(), replicatedDocument.getID());
        ConflictResolutionTask conflictResolutionTask = new ConflictResolutionTask(database, conflictResolver, replicatedDocument);
        synchronized (getReplicatorLock()) {
            this.pendingResolutions.add(conflictResolutionTask);
            runTaskConcurrently(conflictResolutionTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDocumentReplicationListener(ListenerToken listenerToken) {
        synchronized (getReplicatorLock()) {
            this.docEndedListeners.remove(listenerToken);
            setProgressLevel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeReplicationListener(ListenerToken listenerToken) {
        synchronized (getReplicatorLock()) {
            this.changeListeners.remove(listenerToken);
        }
    }

    private void setProgressLevel() {
        C4Replicator c4Replicator = getC4Replicator();
        if (c4Replicator == null) {
            return;
        }
        try {
            c4Replicator.setProgressLevel(!this.docEndedListeners.isEmpty() ? 1 : 0);
        } catch (LiteCoreException unused) {
            com.couchbase.lite.internal.logging.Log.w(LOG_DOMAIN, "%s: failed setting progress level", getId());
        }
    }

    private Database getDatabase() {
        Database database = this.config.getDatabase();
        if (database != null) {
            return database;
        }
        throw new CouchbaseLiteError("No database in Replicator");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServerCertificates(List<Certificate> list) {
        this.serverCertificates.set(list);
    }

    private String description() {
        return baseDesc() + ", " + getDatabase() + " => " + this.config.getTarget() + "}";
    }

    private String simpleDesc() {
        return baseDesc() + "}";
    }

    private String baseDesc() {
        StringBuilder sb = new StringBuilder();
        sb.append("Replicator{");
        sb.append(ClassUtils.objId(this));
        sb.append("(");
        sb.append(this.config.isPull() ? "<" : "");
        sb.append(this.config.isContinuous() ? "*" : "o");
        sb.append(this.config.isPush() ? ">" : "");
        sb.append(")");
        return sb.toString();
    }

    private Deque<String> splitPath(String str) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (String str2 : str.split("/")) {
            if (str2.length() > 0) {
                arrayDeque.addLast(str2);
            }
        }
        return arrayDeque;
    }
}
