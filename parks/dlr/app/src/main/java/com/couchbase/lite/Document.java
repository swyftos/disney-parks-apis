package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Document;
import com.couchbase.lite.internal.fleece.FLDict;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.fleece.MRoot;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.uxproxy.UXProxyConstants;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class Document implements DictionaryInterface, Iterable<String> {
    private C4Document c4Document;
    private Collection collection;

    @SuppressFBWarnings({"URF_UNREAD_FIELD"})
    private FLDict data;
    private final String id;

    @SuppressFBWarnings({"NP_NONNULL_FIELD_NOT_INITIALIZED_IN_CONSTRUCTOR"})
    private Dictionary internalDict;
    private final Object lock;
    private final boolean mutable;
    private String revId;

    @SuppressFBWarnings({"URF_UNREAD_FIELD"})
    private MRoot root;

    protected Document(Collection collection, String str, C4Document c4Document, boolean z) {
        this.lock = new Object();
        this.collection = collection;
        this.id = (String) Preconditions.assertNotNull(str, MethodChannelParams.ID);
        this.mutable = z;
        setC4Document(c4Document, z);
    }

    static Document getDocumentOrNull(Collection collection, String str) throws CouchbaseLiteException {
        Preconditions.assertNotNull(collection, "collection");
        Preconditions.assertNotEmpty(str, MethodChannelParams.ID);
        C4Document c4Document = collection.getC4Document(str);
        if (c4Document == null || c4Document.isDocDeleted()) {
            return null;
        }
        return new Document(collection, str, c4Document, false);
    }

    static Document getDocumentWithDeleted(Collection collection, String str) throws CouchbaseLiteException {
        Preconditions.assertNotNull(collection, "collection");
        Preconditions.assertNotEmpty(str, MethodChannelParams.ID);
        C4Document c4Document = collection.getC4Document(str);
        if (c4Document != null) {
            return new Document(collection, str, c4Document, false);
        }
        throw new CouchbaseLiteException("Document not found: " + str, CBLError.Domain.CBLITE, 7);
    }

    static Document getDocumentWithRevisions(Collection collection, String str) throws CouchbaseLiteException {
        Preconditions.assertNotNull(collection, "collection");
        Preconditions.assertNotEmpty(str, MethodChannelParams.ID);
        C4Document c4DocumentWithRevs = collection.getC4DocumentWithRevs(str);
        if (c4DocumentWithRevs != null) {
            return new Document(collection, str, c4DocumentWithRevs, false);
        }
        throw new CouchbaseLiteException("Document not found: " + str, CBLError.Domain.CBLITE, 7);
    }

    private void setC4Document(C4Document c4Document, boolean z) {
        synchronized (this.lock) {
            try {
                updateC4DocumentLocked(c4Document);
                setContentLocked((c4Document == null || c4Document.isRevDeleted()) ? null : c4Document.getSelectedBody2(), z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void setContentLocked(FLDict fLDict, boolean z) {
        this.data = fLDict;
        if (fLDict == null) {
            this.internalDict = z ? new MutableDictionary() : new Dictionary();
            this.root = null;
            return;
        }
        Database database = getDatabase();
        if (database == null) {
            throw new CouchbaseLiteError("document has not been saved to a database");
        }
        MRoot mRoot = new MRoot(new DocContext(database, this.c4Document), fLDict.toFLValue(), z);
        this.internalDict = (Dictionary) Preconditions.assertNotNull(mRoot.asNative(), "root dictionary");
        this.root = mRoot;
    }

    private void updateC4DocumentLocked(C4Document c4Document) {
        if (this.c4Document == c4Document) {
            return;
        }
        this.c4Document = c4Document;
        if (c4Document != null) {
            this.revId = null;
        }
    }

    int compareAge(Document document) {
        return Long.compare(getTimestamp(), document.getTimestamp());
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public boolean contains(String str) {
        return getContent().contains(str);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public int count() {
        return getContent().count();
    }

    final FLSliceResult encode() throws LiteCoreException {
        Database database = getDatabase();
        if (database == null) {
            throw new CouchbaseLiteError("encode called with null database");
        }
        FLEncoder sharedFleeceEncoder = database.getSharedFleeceEncoder();
        try {
            sharedFleeceEncoder.setArg(Blob.ENCODER_ARG_DB, getDatabase());
            getContent().encodeTo(sharedFleeceEncoder);
            FLSliceResult fLSliceResultFinish2 = sharedFleeceEncoder.finish2();
            sharedFleeceEncoder.close();
            return fLSliceResultFinish2;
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
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Document)) {
            return false;
        }
        Document document = (Document) obj;
        if (Objects.equals(getDatabase(), document.getDatabase()) && this.id.equals(document.id)) {
            return getContent().equals(document.getContent());
        }
        return false;
    }

    final boolean exists() {
        boolean z;
        synchronized (this.lock) {
            try {
                C4Document c4Document = this.c4Document;
                z = c4Document != null && c4Document.docExists();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Blob getBlob(String str) {
        return getContent().getBlob(str);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public boolean getBoolean(String str) {
        return getContent().getBoolean(str);
    }

    final C4Document getC4doc() {
        C4Document c4Document;
        synchronized (this.lock) {
            c4Document = this.c4Document;
        }
        return c4Document;
    }

    public Collection getCollection() {
        return this.collection;
    }

    protected final Dictionary getContent() {
        Dictionary dictionary;
        synchronized (this.lock) {
            dictionary = this.internalDict;
        }
        return dictionary;
    }

    final Database getDatabase() {
        Database database;
        synchronized (this.lock) {
            Collection collection = this.collection;
            database = collection == null ? null : collection.getDatabase();
        }
        return database;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Date getDate(String str) {
        return getContent().getDate(str);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public double getDouble(String str) {
        return getContent().getDouble(str);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public float getFloat(String str) {
        return getContent().getFloat(str);
    }

    public String getId() {
        return this.id;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public int getInt(String str) {
        return getContent().getInt(str);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public List<String> getKeys() {
        return getContent().getKeys();
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public long getLong(String str) {
        return getContent().getLong(str);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Number getNumber(String str) {
        return getContent().getNumber(str);
    }

    public String getRevisionHistory() throws CouchbaseLiteException {
        synchronized (this.lock) {
            try {
                if (this.c4Document == null) {
                    return null;
                }
                Collection collection = this.collection;
                if (collection == null) {
                    throw new CouchbaseLiteException("Document has no collection");
                }
                try {
                    return this.c4Document.getRevisionHistory(collection.getOpenC4Collection(), 2147483647L, null);
                } catch (LiteCoreException e) {
                    throw CouchbaseLiteException.convertException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getRevisionID() {
        String selectedRevID;
        synchronized (this.lock) {
            try {
                C4Document c4Document = this.c4Document;
                selectedRevID = c4Document == null ? this.revId : c4Document.getSelectedRevID();
            } catch (Throwable th) {
                throw th;
            }
        }
        return selectedRevID;
    }

    public long getSequence() {
        long selectedSequence;
        synchronized (this.lock) {
            C4Document c4Document = this.c4Document;
            selectedSequence = c4Document == null ? 0L : c4Document.getSelectedSequence();
        }
        return selectedSequence;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public String getString(String str) {
        return getContent().getString(str);
    }

    public long getTimestamp() {
        long timestamp;
        synchronized (this.lock) {
            C4Document c4Document = this.c4Document;
            timestamp = c4Document == null ? -1L : c4Document.getTimestamp();
        }
        return timestamp;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Object getValue(String str) {
        return getContent().getValue(str);
    }

    public int hashCode() {
        String path;
        Database database = getDatabase();
        return (((((database == null || (path = database.getPath()) == null) ? 0 : path.hashCode()) * 31) + this.id.hashCode()) * 31) + getContent().hashCode();
    }

    final boolean isDeleted() {
        boolean z;
        synchronized (this.lock) {
            try {
                C4Document c4Document = this.c4Document;
                z = c4Document != null && c4Document.isRevDeleted();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    final boolean isEmpty() {
        return getContent().isEmpty();
    }

    final boolean isMutable() {
        return this.mutable;
    }

    final boolean isNewDocument() {
        return getRevisionID() == null;
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return this.internalDict.iterator();
    }

    final void replaceC4Document(C4Document c4Document) {
        synchronized (this.lock) {
            updateC4DocumentLocked(c4Document);
        }
    }

    final boolean selectConflictingRevision() throws LiteCoreException {
        synchronized (this.lock) {
            boolean zIsRevConflicted = false;
            if (this.c4Document == null) {
                return false;
            }
            while (!zIsRevConflicted) {
                try {
                    this.c4Document.selectNextLeafRevision(true, true);
                    zIsRevConflicted = this.c4Document.isRevConflicted();
                } catch (LiteCoreException e) {
                    if (e.code != 0) {
                        throw e;
                    }
                }
            }
            if (zIsRevConflicted) {
                setC4Document(this.c4Document, isMutable());
            }
            return zIsRevConflicted;
        }
    }

    void setCollection(Collection collection) {
        synchronized (this.lock) {
            this.collection = collection;
        }
    }

    protected final void setContent(Dictionary dictionary) {
        Preconditions.assertNotNull(dictionary, UXProxyConstants.FlowControl.CONTENT_KEY);
        synchronized (this.lock) {
            this.internalDict = dictionary;
        }
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public String toJSON() {
        try {
            synchronized (this.lock) {
                try {
                    C4Document c4Document = this.c4Document;
                    if (c4Document == null) {
                        return null;
                    }
                    return c4Document.bodyAsJSON(true);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (LiteCoreException e) {
            com.couchbase.lite.internal.logging.Log.i(LogDomain.DATABASE, "Failed encoding document as JSON", CouchbaseLiteException.convertException(e));
            return null;
        }
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Map<String, Object> toMap() {
        return getContent().toMap();
    }

    public MutableDocument toMutable() {
        synchronized (this.lock) {
            if (this.revId != null) {
                throw new UnsupportedOperationException("Editing replication filter documents not supported");
            }
        }
        return new MutableDocument(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Document{");
        sb.append(ClassUtils.objId(this));
        sb.append(this.id);
        sb.append('@');
        sb.append(getRevisionID());
        sb.append('(');
        sb.append(isMutable() ? '+' : '.');
        sb.append(isDeleted() ? '?' : '.');
        sb.append("):");
        boolean z = true;
        for (String str : getKeys()) {
            if (z) {
                z = false;
            } else {
                sb.append(',');
            }
            sb.append(str);
            sb.append("=>");
            sb.append(getValue(str));
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Array getArray(String str) {
        return getContent().getArray(str);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Dictionary getDictionary(String str) {
        return getContent().getDictionary(str);
    }

    Document(Collection collection, String str, String str2, FLDict fLDict) {
        this(collection, str, (C4Document) null, false);
        this.revId = str2;
        setContentLocked(fLDict, false);
    }
}
