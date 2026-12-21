package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Query;
import com.couchbase.lite.internal.core.C4QueryEnumerator;
import com.couchbase.lite.internal.core.C4QueryObserver;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.listener.ChangeListenerToken;
import com.couchbase.lite.internal.listener.Listenable;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
abstract class AbstractQuery implements Listenable<QueryChange, QueryChangeListener>, Query {
    protected static final LogDomain DOMAIN = LogDomain.QUERY;
    private C4Query c4query;
    private Map<String, Integer> columnNames;
    private final LiveQueries liveQueries = new LiveQueries(new Runnable() { // from class: com.couchbase.lite.AbstractQuery$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.registerLiveQuery();
        }
    }, new Runnable() { // from class: com.couchbase.lite.AbstractQuery$$ExternalSyntheticLambda4
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.unregisterLiveQuery();
        }
    });
    private final Object lock = new Object();
    private Parameters parameters;

    protected abstract AbstractDatabase getDatabase();

    protected abstract C4Query prepQueryLocked(AbstractDatabase abstractDatabase) throws CouchbaseLiteException;

    AbstractQuery() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class LiveQueries {
        private final Map<ListenerToken, C4QueryObserver> liveQueries = new HashMap();
        private final Runnable onFirst;
        private final Runnable onLast;

        LiveQueries(Runnable runnable, Runnable runnable2) {
            this.onFirst = runnable;
            this.onLast = runnable2;
        }

        public void put(ListenerToken listenerToken, C4QueryObserver c4QueryObserver) {
            synchronized (this.liveQueries) {
                try {
                    if (this.liveQueries.isEmpty()) {
                        this.onFirst.run();
                    }
                    this.liveQueries.put(listenerToken, c4QueryObserver);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void start(ChangeListenerToken<QueryChange> changeListenerToken) {
            synchronized (this.liveQueries) {
                try {
                    C4QueryObserver c4QueryObserver = this.liveQueries.get(changeListenerToken);
                    if (c4QueryObserver != null) {
                        c4QueryObserver.enable();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void remove(ListenerToken listenerToken) {
            synchronized (this.liveQueries) {
                try {
                    C4QueryObserver c4QueryObserverRemove = this.liveQueries.remove(listenerToken);
                    if (c4QueryObserverRemove != null) {
                        c4QueryObserverRemove.close();
                    }
                    if (this.liveQueries.isEmpty()) {
                        this.onLast.run();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public Set<ListenerToken> getTokens() {
            HashSet hashSet;
            synchronized (this.liveQueries) {
                hashSet = new HashSet(this.liveQueries.keySet());
            }
            return hashSet;
        }

        public boolean isLive() {
            boolean z;
            synchronized (this.liveQueries) {
                z = !this.liveQueries.isEmpty();
            }
            return z;
        }

        public boolean isLive(ListenerToken listenerToken) {
            boolean zContainsKey;
            synchronized (this.liveQueries) {
                zContainsKey = this.liveQueries.containsKey(listenerToken);
            }
            return zContainsKey;
        }

        public int liveCount() {
            int size;
            synchronized (this.liveQueries) {
                size = this.liveQueries.size();
            }
            return size;
        }
    }

    @Override // com.couchbase.lite.Query
    public Parameters getParameters() {
        return this.parameters;
    }

    @Override // com.couchbase.lite.Query
    public void setParameters(Parameters parameters) throws CouchbaseLiteException {
        synchronized (this.lock) {
            if (parameters != null) {
                try {
                    parameters = parameters.readonlyCopy();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.parameters = parameters;
            if (parameters == null) {
                return;
            }
            try {
                getC4QueryLocked().setParameters(parameters.encode());
            } catch (LiteCoreException e) {
                throw CouchbaseLiteException.convertException(e, "Failed encoding parameters");
            }
        }
    }

    @Override // com.couchbase.lite.Query
    public ResultSet execute() throws CouchbaseLiteException {
        C4QueryEnumerator c4QueryEnumeratorRun;
        Map<String, Integer> map;
        try {
            if (this.parameters == null) {
                this.parameters = new Parameters();
            }
            FLSliceResult fLSliceResultEncode = this.parameters.encode();
            synchronized (getDbLock()) {
                synchronized (this.lock) {
                    c4QueryEnumeratorRun = getC4QueryLocked().run(fLSliceResultEncode);
                    map = this.columnNames;
                }
            }
            return new ResultSet(this, c4QueryEnumeratorRun, new HashMap(map));
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    @Override // com.couchbase.lite.Query
    public String explain() throws CouchbaseLiteException {
        String strExplain;
        synchronized (getDbLock()) {
            synchronized (this.lock) {
                strExplain = getC4QueryLocked().explain();
                if (strExplain == null) {
                    throw new CouchbaseLiteException("Could not explain query");
                }
            }
        }
        return strExplain;
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(QueryChangeListener queryChangeListener) {
        return addChangeListener((Executor) null, queryChangeListener);
    }

    @Override // com.couchbase.lite.internal.listener.Listenable
    public ListenerToken addChangeListener(Executor executor, QueryChangeListener queryChangeListener) {
        Preconditions.assertNotNull(queryChangeListener, "listener");
        final ChangeListenerToken<QueryChange> changeListenerToken = new ChangeListenerToken<>(queryChangeListener, executor, new Fn.Consumer() { // from class: com.couchbase.lite.AbstractQuery$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                this.f$0.removeListener((ListenerToken) obj);
            }
        });
        this.liveQueries.put(changeListenerToken, getObserver(changeListenerToken));
        if (executor == null) {
            executor = CouchbaseLiteInternal.getExecutionService().getDefaultExecutor();
        }
        executor.execute(new Runnable() { // from class: com.couchbase.lite.AbstractQuery$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractQuery.$r8$lambda$OHSRrfTky_3lAau4izTEHFrZppU(this.f$0, changeListenerToken);
            }
        });
        return changeListenerToken;
    }

    public static /* synthetic */ void $r8$lambda$OHSRrfTky_3lAau4izTEHFrZppU(AbstractQuery abstractQuery, ChangeListenerToken changeListenerToken) {
        synchronized (abstractQuery.getDbLock()) {
            abstractQuery.liveQueries.start(changeListenerToken);
        }
    }

    @Override // com.couchbase.lite.Query
    @Deprecated
    public void removeChangeListener(ListenerToken listenerToken) {
        removeListener(listenerToken);
    }

    boolean isLive(ListenerToken listenerToken) {
        return this.liveQueries.isLive(listenerToken);
    }

    int liveCount() {
        return this.liveQueries.liveCount();
    }

    private C4Query getC4QueryLocked() throws CouchbaseLiteException {
        C4Query c4Query = this.c4query;
        if (c4Query != null) {
            return c4Query;
        }
        AbstractDatabase database = getDatabase();
        if (database == null) {
            throw new CouchbaseLiteException("Attempt to prep query with no database");
        }
        C4Query c4QueryPrepQueryLocked = prepQueryLocked(database);
        int columnCount = c4QueryPrepQueryLocked.getColumnCount();
        HashMap map = new HashMap();
        for (int i = 0; i < columnCount; i++) {
            String columnNameForIndex = c4QueryPrepQueryLocked.getColumnNameForIndex(i);
            if (columnNameForIndex != null) {
                if (map.containsKey(columnNameForIndex)) {
                    throw new CouchbaseLiteException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("DuplicateSelectResultName", columnNameForIndex), CBLError.Domain.CBLITE, 23);
                }
                map.put(columnNameForIndex, Integer.valueOf(i));
            }
        }
        this.columnNames = map;
        this.c4query = c4QueryPrepQueryLocked;
        return c4QueryPrepQueryLocked;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerLiveQuery() {
        AbstractDatabase database = getDatabase();
        if (database == null) {
            return;
        }
        database.registerProcess(new AbstractDatabase.ActiveProcess<AbstractQuery>(this) { // from class: com.couchbase.lite.AbstractQuery.1
            @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
            public boolean isActive() {
                return AbstractQuery.this.liveQueries.isLive();
            }

            @Override // com.couchbase.lite.AbstractDatabase.ActiveProcess
            public void stop() {
                Iterator<ListenerToken> it = AbstractQuery.this.liveQueries.getTokens().iterator();
                while (it.hasNext()) {
                    it.next().remove();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterLiveQuery() {
        AbstractDatabase database = getDatabase();
        if (database != null) {
            database.unregisterProcess(this);
        }
    }

    private C4QueryObserver getObserver(final ChangeListenerToken<QueryChange> changeListenerToken) {
        C4QueryObserver c4QueryObserverCreate;
        synchronized (this.lock) {
            try {
                try {
                    c4QueryObserverCreate = C4QueryObserver.create(getC4QueryLocked(), new C4QueryObserver.QueryChangeCallback() { // from class: com.couchbase.lite.AbstractQuery$$ExternalSyntheticLambda0
                        @Override // com.couchbase.lite.internal.core.C4QueryObserver.QueryChangeCallback
                        public final void onQueryChanged(C4QueryEnumerator c4QueryEnumerator, LiteCoreException liteCoreException) {
                            this.f$0.onQueryChanged(changeListenerToken, c4QueryEnumerator, liteCoreException);
                        }
                    });
                } catch (CouchbaseLiteException e) {
                    throw new CouchbaseLiteError("Failed creating query listener", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4QueryObserverCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeListener(ListenerToken listenerToken) {
        Preconditions.assertNotNull(listenerToken, C4Replicator.REPLICATOR_AUTH_TOKEN);
        this.liveQueries.remove(listenerToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onQueryChanged(ChangeListenerToken<QueryChange> changeListenerToken, C4QueryEnumerator c4QueryEnumerator, LiteCoreException liteCoreException) {
        changeListenerToken.postChange(new QueryChange(this, new ResultSet(this, c4QueryEnumerator, this.columnNames), liteCoreException));
    }

    private Object getDbLock() {
        AbstractDatabase database = getDatabase();
        if (database != null) {
            return database.getDbLock();
        }
        throw new CouchbaseLiteError("Cannot seize DB lock");
    }
}
