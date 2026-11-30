package com.couchbase.lite;

import com.couchbase.lite.internal.BaseCollection;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.core.C4CollectionObserver;
import com.couchbase.lite.internal.core.C4Document;
import com.couchbase.lite.internal.core.C4DocumentObserver;
import com.couchbase.lite.internal.core.C4Index;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.exec.ExecutionService;
import com.couchbase.lite.internal.fleece.FLDict;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.listener.ChangeListenerToken;
import com.couchbase.lite.internal.listener.Listenable;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class Collection extends BaseCollection implements Listenable<CollectionChange, CollectionChangeListener>, AutoCloseable {
    public static final String DEFAULT_NAME = "_default";
    static final String INDEX_KEY_EXPR = "expr";
    static final String INDEX_KEY_LANG = "lang";
    static final String INDEX_KEY_NAME = "name";
    static final String INDEX_KEY_TYPE = "type";
    static final int MAX_CONFLICT_RESOLUTION_RETRIES = 13;
    private final C4Collection c4Collection;
    private CollectionChangeNotifier collectionChangeNotifier;
    private final Map<String, DocumentChangeNotifier> docChangeNotifiers;
    private final ExecutionService.CloseableExecutor postExecutor;

    /* JADX INFO: renamed from: com.couchbase.lite.Collection$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$couchbase$lite$ConcurrencyControl;

        static {
            int[] iArr = new int[ConcurrencyControl.values().length];
            $SwitchMap$com$couchbase$lite$ConcurrencyControl = iArr;
            try {
                iArr[ConcurrencyControl.FAIL_ON_CONFLICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$couchbase$lite$ConcurrencyControl[ConcurrencyControl.LAST_WRITE_WINS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    Collection(Database database, C4Collection c4Collection) {
        super(database);
        this.docChangeNotifiers = new HashMap();
        this.c4Collection = c4Collection;
        this.postExecutor = CouchbaseLiteInternal.getExecutionService().getSerialExecutor();
    }

    public static /* synthetic */ Object A(Collection collection, MutableDocument mutableDocument, ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        collection.saveLocked(mutableDocument, null, false, concurrencyControl);
        return null;
    }

    public static /* synthetic */ Object B(Collection collection, Document document) throws CouchbaseLiteException {
        collection.prepareDocument(document);
        try {
            collection.purgeLocked(document.getId());
        } catch (CouchbaseLiteException e) {
            if (e.getCode() != 7) {
                throw e;
            }
        }
        document.replaceC4Document(null);
        return null;
    }

    private void assertOpen() throws CouchbaseLiteException {
        if (!this.db.isOpenLocked()) {
            throw new CouchbaseLiteException(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("DBClosedOrCollectionDeleted"), CBLError.Domain.CBLITE, 6);
        }
    }

    private void assertOpenChecked() throws CouchbaseLiteException {
        if (!this.db.isOpenLocked()) {
            throw new CouchbaseLiteException(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("DBClosedOrCollectionDeleted"), CBLError.Domain.CBLITE, 6);
        }
    }

    public static /* synthetic */ Object b(Collection collection, Document document, ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        collection.saveLocked(document, null, true, concurrencyControl);
        return null;
    }

    private void closeCollectionChangeNotifierLocked() {
        CollectionChangeNotifier collectionChangeNotifier = this.collectionChangeNotifier;
        this.collectionChangeNotifier = null;
        if (collectionChangeNotifier != null) {
            collectionChangeNotifier.close();
        }
    }

    static Collection createCollection(Database database, String str, String str2) throws CouchbaseLiteException {
        try {
            return new Collection(database, database.addC4Collection(str, str2));
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    static Collection getCollection(Database database, String str, String str2) throws CouchbaseLiteException {
        try {
            C4Collection c4Collection = database.getC4Collection(str, str2);
            if (c4Collection == null) {
                return null;
            }
            return new Collection(database, c4Collection);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    static Collection getDefaultCollection(Database database) throws CouchbaseLiteException {
        try {
            return new Collection(database, database.getDefaultC4Collection());
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    private C4Collection getOpenC4CollectionLocked() throws CouchbaseLiteException {
        assertOpenChecked();
        return (C4Collection) Preconditions.assertNotNull(this.c4Collection, "c4collection");
    }

    public static /* synthetic */ Date k(Collection collection, String str) throws CouchbaseLiteException {
        collection.getClass();
        try {
            long documentExpiration = collection.c4Collection.getDocumentExpiration(str);
            if (documentExpiration == 0) {
                return null;
            }
            return new Date(documentExpiration);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$getCount$0() {
        return Long.valueOf(!this.db.isOpenLocked() ? 0L : this.c4Collection.getDocumentCount());
    }

    private void prepareDocument(Document document) throws CouchbaseLiteException {
        Collection collection = document.getCollection();
        if (collection == null) {
            document.setCollection(this);
        } else if (!equals(collection)) {
            throw new CouchbaseLiteException("DocumentAnotherDatabase", CBLError.Domain.CBLITE, 9);
        }
    }

    private void purgeLocked(String str) throws CouchbaseLiteException {
        try {
            this.c4Collection.purgeDocument(str);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Purge failed");
        }
    }

    public static /* synthetic */ Object q(Collection collection, String str, Date date) throws CouchbaseLiteException {
        collection.getClass();
        try {
            collection.c4Collection.setDocumentExpiration(str, date == null ? 0L : date.getTime());
            return null;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    public static /* synthetic */ Object s(Collection collection, String str) throws CouchbaseLiteException {
        collection.purgeLocked(str);
        return null;
    }

    private boolean saveConflicted(Document document, boolean z) throws CouchbaseLiteException {
        C4Document c4Document = getC4Document(document.getId());
        if (c4Document == null) {
            return false;
        }
        if (z && c4Document.isDocDeleted()) {
            document.replaceC4Document(c4Document);
            return false;
        }
        saveInTransaction(document, c4Document, z);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f A[PHI: r0
  0x001f: PHI (r0v1 com.couchbase.lite.internal.fleece.FLSliceResult) = (r0v0 com.couchbase.lite.internal.fleece.FLSliceResult), (r0v2 com.couchbase.lite.internal.fleece.FLSliceResult) binds: [B:6:0x000a, B:8:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @SuppressFBWarnings({"RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE"})
    private void saveInTransaction(Document document, C4Document c4Document, boolean z) throws CouchbaseLiteException {
        int i;
        C4Document c4DocumentCreateC4Document;
        FLSliceResult fLSliceResultEncode = null;
        try {
            if (z) {
                i = 1;
            } else {
                try {
                    if (document.isEmpty()) {
                        i = 0;
                    } else {
                        fLSliceResultEncode = document.encode();
                        if (C4Document.dictContainsBlobs(fLSliceResultEncode, this.db.getSharedKeys())) {
                            i = 8;
                        } else {
                            i = 0;
                        }
                    }
                } catch (LiteCoreException e) {
                    throw CouchbaseLiteException.convertException(e);
                }
            }
            if (c4Document == null) {
                c4Document = document.getC4doc();
            }
            if (c4Document != null) {
                c4DocumentCreateC4Document = c4Document.update(fLSliceResultEncode, i);
            } else {
                Collection collection = document.getCollection();
                if (collection == null) {
                    throw new CouchbaseLiteError("Attempt to save document in null collection");
                }
                c4DocumentCreateC4Document = collection.createC4Document(document.getId(), fLSliceResultEncode, i);
            }
            document.replaceC4Document(c4DocumentCreateC4Document);
            if (fLSliceResultEncode != null) {
                fLSliceResultEncode.close();
            }
        } catch (Throwable th) {
            if (0 != 0) {
                fLSliceResultEncode.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleImmediateOnPostExecutor(Runnable runnable) {
        CouchbaseLiteInternal.getExecutionService().postDelayedOnExecutor(0L, this.postExecutor, runnable);
    }

    private <T> T withLock(Fn.Provider<T> provider) {
        T t;
        synchronized (getDbLock()) {
            t = provider.get();
        }
        return t;
    }

    private <T> T withLockAndOpenDb(Fn.ProviderThrows<T, CouchbaseLiteException> providerThrows) throws CouchbaseLiteException {
        T t;
        synchronized (getDbLock()) {
            assertOpen();
            t = providerThrows.get();
        }
        return t;
    }

    public static /* synthetic */ Document y(Collection collection, String str) {
        collection.getClass();
        return Document.getDocumentOrNull(collection, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ListenerToken addCollectionChangeListenerLocked(Executor executor, CollectionChangeListener collectionChangeListener) {
        if (this.collectionChangeNotifier == null) {
            this.collectionChangeNotifier = new CollectionChangeNotifier(this);
            if (isOpenLocked()) {
                try {
                    this.collectionChangeNotifier.start(new m0(this));
                } catch (CouchbaseLiteException e) {
                    com.couchbase.lite.internal.logging.Log.d(LogDomain.LISTENER, "Listener failed", e);
                    return ChangeListenerToken.DUMMY;
                }
            }
        }
        return this.collectionChangeNotifier.addChangeListener(executor, collectionChangeListener, new Fn.Consumer() { // from class: com.couchbase.lite.b0
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                this.a.removeCollectionChangeListener((ListenerToken) obj);
            }
        });
    }

    public ListenerToken addDocumentChangeListener(String str, DocumentChangeListener documentChangeListener) {
        return addDocumentChangeListener(str, null, documentChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ListenerToken addDocumentChangeListenerLocked(String str, Executor executor, DocumentChangeListener documentChangeListener) {
        DocumentChangeNotifier documentChangeNotifier = this.docChangeNotifiers.get(str);
        if (documentChangeNotifier == null) {
            documentChangeNotifier = new DocumentChangeNotifier(this, str);
            this.docChangeNotifiers.put(str, documentChangeNotifier);
            if (isOpenLocked()) {
                try {
                    documentChangeNotifier.start(new m0(this));
                } catch (CouchbaseLiteException e) {
                    com.couchbase.lite.internal.logging.Log.d(LogDomain.LISTENER, "Listener failed", e);
                    return ChangeListenerToken.DUMMY;
                }
            }
        }
        ChangeListenerToken<DocumentChange> changeListenerTokenAddChangeListener = documentChangeNotifier.addChangeListener(executor, documentChangeListener, new Fn.Consumer() { // from class: com.couchbase.lite.c0
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                this.a.removeDocumentChangeListener((ListenerToken) obj);
            }
        });
        changeListenerTokenAddChangeListener.setKey(str);
        return changeListenerTokenAddChangeListener;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (getDbLock()) {
            try {
                closeCollectionChangeNotifierLocked();
                Iterator<DocumentChangeNotifier> it = this.docChangeNotifiers.values().iterator();
                while (it.hasNext()) {
                    it.next().close();
                }
                this.docChangeNotifiers.clear();
                this.c4Collection.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    C4Document createC4Document(String str, FLSliceResult fLSliceResult, int i) throws CouchbaseLiteException {
        C4Document c4DocumentCreateDocument;
        try {
            synchronized (getDbLock()) {
                c4DocumentCreateDocument = this.c4Collection.createDocument(str, fLSliceResult, i);
            }
            return c4DocumentCreateDocument;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Could not create document: " + str);
        }
    }

    C4CollectionObserver createCollectionObserver(Runnable runnable) throws CouchbaseLiteException {
        try {
            return this.c4Collection.createCollectionObserver(runnable);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Invalid collection: it has either been deleted or its database closed");
        }
    }

    C4DocumentObserver createDocumentObserver(String str, Runnable runnable) throws CouchbaseLiteException {
        try {
            return this.c4Collection.createDocumentObserver(str, runnable);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Invalid collection: it has either been deleted or its database closed");
        }
    }

    @Override // com.couchbase.lite.internal.BaseCollection
    protected Document createFilterDocument(String str, String str2, FLDict fLDict) {
        return new Document(this, str, str2, fLDict);
    }

    public void createIndex(String str, IndexConfiguration indexConfiguration) throws CouchbaseLiteException {
        createIndexInternal(str, indexConfiguration);
    }

    void createIndexInternal(String str, AbstractIndex abstractIndex) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str, INDEX_KEY_NAME);
        Preconditions.assertNotNull(abstractIndex, "index");
        synchronized (getDbLock()) {
            try {
                try {
                    abstractIndex.createIndex(str, this.c4Collection);
                } catch (LiteCoreException e) {
                    throw CouchbaseLiteException.convertException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void delete(Document document) throws CouchbaseLiteException {
        delete(document, ConcurrencyControl.LAST_WRITE_WINS);
    }

    public void deleteIndex(String str) throws CouchbaseLiteException {
        try {
            this.c4Collection.deleteIndex(str);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Collection)) {
            return false;
        }
        Collection collection = (Collection) obj;
        return this.db == collection.db && this.c4Collection.getScope().equals(collection.c4Collection.getScope()) && this.c4Collection.getName().equals(collection.c4Collection.getName());
    }

    C4Document getC4Document(String str) throws CouchbaseLiteException {
        C4Document document;
        try {
            synchronized (getDbLock()) {
                document = this.c4Collection.getDocument(str);
            }
            return document;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Failed retrieving document: " + str);
        }
    }

    C4Document getC4DocumentWithRevs(String str) throws CouchbaseLiteException {
        C4Document documentWithRevs;
        try {
            synchronized (getDbLock()) {
                documentWithRevs = this.c4Collection.getDocumentWithRevs(str);
            }
            return documentWithRevs;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Failed retrieving document: " + str);
        }
    }

    C4Index getC4Index(String str) throws CouchbaseLiteException {
        C4Index index;
        try {
            synchronized (getDbLock()) {
                this.db.assertOpenChecked();
                index = this.c4Collection.getIndex(str);
            }
            return index;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    int getCollectionListenerCount() {
        int listenerCount;
        synchronized (getDbLock()) {
            CollectionChangeNotifier collectionChangeNotifier = this.collectionChangeNotifier;
            listenerCount = collectionChangeNotifier == null ? 0 : collectionChangeNotifier.getListenerCount();
        }
        return listenerCount;
    }

    public long getCount() {
        return ((Long) Preconditions.assertNotNull((Long) withLock(new Fn.Provider() { // from class: com.couchbase.lite.a0
            @Override // com.couchbase.lite.internal.utils.Fn.Provider
            public final Object get() {
                return this.a.lambda$getCount$0();
            }
        }), C4Replicator.REPLICATOR_AUTH_TOKEN)).longValue();
    }

    public Database getDatabase() {
        return this.db;
    }

    Object getDbLock() {
        return this.db.getDbLock();
    }

    public Document getDocument(final String str) throws CouchbaseLiteException {
        return (Document) withLockAndOpenDb(new Fn.ProviderThrows() { // from class: com.couchbase.lite.e0
            @Override // com.couchbase.lite.internal.utils.Fn.ProviderThrows
            public final Object get() {
                return Collection.y(this.a, str);
            }
        });
    }

    public Date getDocumentExpiration(final String str) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str, MethodChannelParams.ID);
        return (Date) withLockAndOpenDb(new Fn.ProviderThrows() { // from class: com.couchbase.lite.g0
            @Override // com.couchbase.lite.internal.utils.Fn.ProviderThrows
            public final Object get() {
                return Collection.k(this.a, str);
            }
        });
    }

    public String getFullName() {
        return this.c4Collection.getScope() + "." + this.c4Collection.getName();
    }

    public QueryIndex getIndex(String str) throws CouchbaseLiteException {
        C4Index c4Index = getC4Index(str);
        if (c4Index == null) {
            return null;
        }
        return new QueryIndex(this, str, c4Index);
    }

    List<Map<String, ?>> getIndexInfo() throws CouchbaseLiteException {
        FLValue indexesInfo;
        synchronized (getDbLock()) {
            try {
                indexesInfo = this.c4Collection.getIndexesInfo();
            } catch (LiteCoreException e) {
                throw CouchbaseLiteException.convertException(e);
            }
        }
        ArrayList arrayList = new ArrayList();
        Object objAsObject = indexesInfo.asObject();
        if (objAsObject instanceof List) {
            for (Object obj : (List) objAsObject) {
                if (obj instanceof Map) {
                    arrayList.add((Map) obj);
                }
            }
        }
        return arrayList;
    }

    public Set<String> getIndexes() throws CouchbaseLiteException {
        HashSet hashSet = new HashSet();
        List<Map<String, ?>> indexInfo = getIndexInfo();
        if (!indexInfo.isEmpty()) {
            Iterator<Map<String, ?>> it = indexInfo.iterator();
            while (it.hasNext()) {
                Object obj = it.next().get(INDEX_KEY_NAME);
                if (obj instanceof String) {
                    hashSet.add((String) obj);
                }
            }
        }
        return hashSet;
    }

    public String getName() {
        return this.c4Collection.getName();
    }

    C4Collection getOpenC4Collection() throws CouchbaseLiteException {
        C4Collection openC4CollectionLocked;
        synchronized (getDbLock()) {
            openC4CollectionLocked = getOpenC4CollectionLocked();
        }
        return openC4CollectionLocked;
    }

    public Scope getScope() {
        return new Scope(this.c4Collection.getScope(), this.db);
    }

    public int hashCode() {
        return Objects.hash(this.c4Collection.getScope(), this.c4Collection.getName());
    }

    boolean isDefault() {
        return "_default".equals(getScope().getName()) && "_default".equals(getName());
    }

    boolean isOpenLocked() {
        return this.db.isOpenLocked();
    }

    boolean isValid() {
        return this.c4Collection.isValid();
    }

    public void purge(final Document document) throws CouchbaseLiteException {
        Preconditions.assertNotNull(document, "document");
        if (document.isNewDocument()) {
            throw new CouchbaseLiteException("DocumentNotFound", CBLError.Domain.CBLITE, 7);
        }
        withLockAndOpenDb(new Fn.ProviderThrows() { // from class: com.couchbase.lite.l0
            @Override // com.couchbase.lite.internal.utils.Fn.ProviderThrows
            public final Object get() {
                return Collection.B(this.a, document);
            }
        });
    }

    void removeCollectionChangeListener(ListenerToken listenerToken) {
        if (!(listenerToken instanceof ChangeListenerToken)) {
            com.couchbase.lite.internal.logging.Log.d(LogDomain.DATABASE, "Attempt to remove unrecognized db change listener: " + listenerToken);
            return;
        }
        synchronized (getDbLock()) {
            try {
                CollectionChangeNotifier collectionChangeNotifier = this.collectionChangeNotifier;
                if (collectionChangeNotifier != null && collectionChangeNotifier.removeChangeListener(listenerToken)) {
                    closeCollectionChangeNotifierLocked();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void removeDocumentChangeListener(ListenerToken listenerToken) {
        if (!(listenerToken instanceof ChangeListenerToken)) {
            com.couchbase.lite.internal.logging.Log.d(LogDomain.DATABASE, "Attempt to remove unrecognized doc change listener: " + listenerToken);
            return;
        }
        String key = ((ChangeListenerToken) listenerToken).getKey();
        synchronized (getDbLock()) {
            try {
                DocumentChangeNotifier documentChangeNotifier = this.docChangeNotifiers.get(key);
                if (documentChangeNotifier == null) {
                    return;
                }
                if (documentChangeNotifier.removeChangeListener(listenerToken)) {
                    documentChangeNotifier.close();
                    this.docChangeNotifiers.remove(key);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void save(MutableDocument mutableDocument) throws CouchbaseLiteException {
        save(mutableDocument, ConcurrencyControl.LAST_WRITE_WINS);
    }

    void saveLocked(Document document, Document document2, boolean z, ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        C4Document c4doc;
        Preconditions.assertNotNull(document, "document");
        Preconditions.assertNotNull(concurrencyControl, "concurrencyControl");
        if (z && !document.exists()) {
            throw new CouchbaseLiteException("DeleteDocFailedNotSaved", CBLError.Domain.CBLITE, 7);
        }
        this.db.beginTransaction();
        if (document2 == null) {
            c4doc = null;
        } else {
            try {
                try {
                    c4doc = document2.getC4doc();
                } catch (CouchbaseLiteException e) {
                    if (!CouchbaseLiteException.isConflict(e)) {
                        throw e;
                    }
                    int i = AnonymousClass1.$SwitchMap$com$couchbase$lite$ConcurrencyControl[concurrencyControl.ordinal()];
                    if (i == 1) {
                        throw new CouchbaseLiteException("Conflict", CBLError.Domain.CBLITE, 8);
                    }
                    if (i == 2) {
                        this.db.endTransaction(saveConflicted(document, z));
                        return;
                    } else {
                        throw new CouchbaseLiteException("Unrecognized concurrency control: " + concurrencyControl);
                    }
                }
            } catch (Throwable th) {
                this.db.endTransaction(false);
                throw th;
            }
        }
        saveInTransaction(document, c4doc, z);
        this.db.endTransaction(true);
    }

    boolean saveWithConflictHandler(MutableDocument mutableDocument, ConflictHandler conflictHandler) throws CouchbaseLiteException {
        Document documentWithDeleted = null;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 13) {
                throw new CouchbaseLiteException("Too many attempts to resolve a conflicted document: " + i2, CBLError.Domain.CBLITE, 10);
            }
            synchronized (getDbLock()) {
                try {
                    assertOpen();
                    try {
                        saveLocked(mutableDocument, documentWithDeleted, false, ConcurrencyControl.FAIL_ON_CONFLICT);
                    } catch (CouchbaseLiteException e) {
                        if (!CouchbaseLiteException.isConflict(e)) {
                            throw e;
                        }
                        documentWithDeleted = Document.getDocumentWithDeleted(this, mutableDocument.getId());
                        try {
                            if (!conflictHandler.handle(mutableDocument, documentWithDeleted.isDeleted() ? null : documentWithDeleted)) {
                                return false;
                            }
                            i = i2;
                        } catch (Exception e2) {
                            throw new CouchbaseLiteException("Conflict handler threw an exception", e2, CBLError.Domain.CBLITE, 8);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
    }

    public void setDocumentExpiration(final String str, final Date date) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str, MethodChannelParams.ID);
        withLockAndOpenDb(new Fn.ProviderThrows() { // from class: com.couchbase.lite.j0
            @Override // com.couchbase.lite.internal.utils.Fn.ProviderThrows
            public final Object get() {
                return Collection.q(this.a, str, date);
            }
        });
    }

    public String toString() {
        return this.c4Collection.getDb() + "." + getFullName();
    }

    public ListenerToken addDocumentChangeListener(final String str, final Executor executor, final DocumentChangeListener documentChangeListener) {
        Preconditions.assertNotNull(str, "docId");
        Preconditions.assertNotNull(documentChangeListener, "listener");
        return (ListenerToken) Preconditions.assertNotNull((ListenerToken) withLock(new Fn.Provider() { // from class: com.couchbase.lite.i0
            @Override // com.couchbase.lite.internal.utils.Fn.Provider
            public final Object get() {
                return this.a.addDocumentChangeListenerLocked(str, executor, documentChangeListener);
            }
        }), C4Replicator.REPLICATOR_AUTH_TOKEN);
    }

    public void createIndex(String str, Index index) throws CouchbaseLiteException {
        createIndexInternal(str, index);
    }

    public boolean delete(final Document document, final ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        try {
            prepareDocument(document);
            withLockAndOpenDb(new Fn.ProviderThrows() { // from class: com.couchbase.lite.d0
                @Override // com.couchbase.lite.internal.utils.Fn.ProviderThrows
                public final Object get() {
                    return Collection.b(this.a, document, concurrencyControl);
                }
            });
            return true;
        } catch (CouchbaseLiteException e) {
            if (CouchbaseLiteException.isConflict(e)) {
                return false;
            }
            throw e;
        }
    }

    public boolean save(final MutableDocument mutableDocument, final ConcurrencyControl concurrencyControl) throws CouchbaseLiteException {
        try {
            prepareDocument(mutableDocument);
            withLockAndOpenDb(new Fn.ProviderThrows() { // from class: com.couchbase.lite.k0
                @Override // com.couchbase.lite.internal.utils.Fn.ProviderThrows
                public final Object get() {
                    return Collection.A(this.a, mutableDocument, concurrencyControl);
                }
            });
            return true;
        } catch (CouchbaseLiteException e) {
            if (CouchbaseLiteException.isConflict(e)) {
                return false;
            }
            throw e;
        }
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(CollectionChangeListener collectionChangeListener) {
        return addChangeListener((Executor) null, collectionChangeListener);
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(final Executor executor, final CollectionChangeListener collectionChangeListener) {
        Preconditions.assertNotNull(collectionChangeListener, "listener");
        return (ListenerToken) Preconditions.assertNotNull((ListenerToken) withLock(new Fn.Provider() { // from class: com.couchbase.lite.h0
            @Override // com.couchbase.lite.internal.utils.Fn.Provider
            public final Object get() {
                return this.a.addCollectionChangeListenerLocked(executor, collectionChangeListener);
            }
        }), C4Replicator.REPLICATOR_AUTH_TOKEN);
    }

    public void purge(final String str) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str, MethodChannelParams.ID);
        withLockAndOpenDb(new Fn.ProviderThrows() { // from class: com.couchbase.lite.f0
            @Override // com.couchbase.lite.internal.utils.Fn.ProviderThrows
            public final Object get() {
                return Collection.s(this.a, str);
            }
        });
    }

    public boolean save(MutableDocument mutableDocument, ConflictHandler conflictHandler) throws CouchbaseLiteException {
        Preconditions.assertNotNull(mutableDocument, "document");
        Preconditions.assertNotNull(conflictHandler, "conflictHandler");
        prepareDocument(mutableDocument);
        return saveWithConflictHandler(mutableDocument, conflictHandler);
    }
}
