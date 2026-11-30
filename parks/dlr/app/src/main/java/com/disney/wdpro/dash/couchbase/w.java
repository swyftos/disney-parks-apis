package com.disney.wdpro.dash.couchbase;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.couchbase.lite.BasicAuthenticator;
import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionChange;
import com.couchbase.lite.CollectionChangeListener;
import com.couchbase.lite.CollectionConfiguration;
import com.couchbase.lite.ConcurrencyControl;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.Database;
import com.couchbase.lite.DatabaseConfiguration;
import com.couchbase.lite.Document;
import com.couchbase.lite.DocumentFlag;
import com.couchbase.lite.DocumentReplication;
import com.couchbase.lite.DocumentReplicationListener;
import com.couchbase.lite.EncryptionKey;
import com.couchbase.lite.ListenerToken;
import com.couchbase.lite.MutableDocument;
import com.couchbase.lite.ReplicatedDocument;
import com.couchbase.lite.Replicator;
import com.couchbase.lite.ReplicatorActivityLevel;
import com.couchbase.lite.ReplicatorChange;
import com.couchbase.lite.ReplicatorChangeListener;
import com.couchbase.lite.ReplicatorConfiguration;
import com.couchbase.lite.ReplicatorType;
import com.couchbase.lite.SessionAuthenticator;
import com.couchbase.lite.URLEndpoint;
import com.disney.wdpro.commercecheckout.ui.utils.PriceUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.newrelic.agent.android.NewRelic;
import java.net.URI;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class w implements z, com.disney.wdpro.dash.couchbase.session_sync.h {
    public static final String CL_EXP = "clExp";
    private static final int EXPIRATION_MSG = 1;
    private static final int MAXIMUM_OPEN_ATTEMPTS = 2;
    private static final int REPLICATION_OFFLINE_MSG = 2;
    private static final int REPLICATION_READY_MSG = 3;
    private static volatile Consumer<Replicator> testReplicatorChangeObserver;
    private final c builder;
    private final Map<i.a, i> cbChannels;
    private Database cbDatabase;
    private ListenerToken collectionChangeListenerToken;
    private final h collectionChangeManager;
    private final Executor documentReplicationExecutor;
    private final Executor executors;
    private final Handler handler;
    private boolean isDBCorrupted;
    private final AtomicBoolean isRunning;
    private Set<ListenerToken> listenerTokens;
    private final List<g> listeners;
    private final ObjectMapper objectMapper;
    private final AtomicBoolean pendingRecreate;
    private final e preReplicationTask;
    private Replicator pullReplicator;
    private volatile com.disney.wdpro.dash.couchbase.session_sync.d replicationCapture;
    private final Object replicatorLock;
    private f syncState;
    private ListenerToken token;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                w wVar = w.this;
                wVar.o0(wVar.cbDatabase);
            } else if (i == 2) {
                w.this.R();
            } else {
                if (i != 3) {
                    return;
                }
                w.this.S();
            }
        }
    }

    class b extends TypeReference<Map<String, Object>> {
        b() {
        }
    }

    public static class c {
        private boolean bidirectionalDb;
        private final Context context;
        private boolean continuousReplication;
        private final com.disney.wdpro.analytics.o crashHelper;
        private String dbName;
        private boolean deleteIfExisting;
        private String destination;
        private String encryptionPassword;
        private j environment;
        private String language;
        private boolean metrics;
        private int offlineQueryUpdateInMillis;
        private e preReplicationTask;
        private boolean preloadDB;
        private String region;
        private com.disney.wdpro.dash.dash_secure.f0 sessionProvider;
        private String sessionUrl;
        private boolean startReplicationImmediately;
        private String syncGatewayPass;
        private String syncGatewayUrl;
        private String syncGatewayUser;
        private com.disney.wdpro.commons.x time;
        private boolean withExpirationListener;
        private List<? extends i> channels = new ArrayList();
        private String syncGatewayDBSuffix = "";
        private Set<n> collectionChangeListeners = new HashSet();

        public c(Context context, com.disney.wdpro.analytics.o oVar) {
            this.context = context;
            this.crashHelper = oVar;
        }

        static /* bridge */ /* synthetic */ e n(c cVar) {
            cVar.getClass();
            return null;
        }

        public c A() {
            this.continuousReplication = true;
            return this;
        }

        public c B(String str) {
            this.dbName = str;
            return this;
        }

        public c C(Set<n> set) {
            this.collectionChangeListeners = set;
            return this;
        }

        public c D(String str) {
            this.destination = str;
            return this;
        }

        public c E(String str) {
            this.encryptionPassword = str;
            return this;
        }

        public c F() {
            this.withExpirationListener = true;
            return this;
        }

        public c G(String str, String str2) {
            if (str == null || str2 == null) {
                throw new IllegalArgumentException("Language or region cannot be null");
            }
            this.language = str;
            this.region = str2;
            return this;
        }

        public c H() {
            this.metrics = true;
            return this;
        }

        public c I(int i) {
            this.offlineQueryUpdateInMillis = i;
            return this;
        }

        public c J() {
            this.preloadDB = true;
            return this;
        }

        public c K(com.disney.wdpro.dash.dash_secure.f0 f0Var) {
            this.sessionProvider = f0Var;
            return this;
        }

        public c L(String str) {
            this.sessionUrl = str;
            return this;
        }

        public c M(String str) {
            this.syncGatewayDBSuffix = str;
            return this;
        }

        public c N(String str) {
            this.syncGatewayPass = str;
            return this;
        }

        public c O(String str) {
            this.syncGatewayUrl = str;
            return this;
        }

        public c P(String str) {
            this.syncGatewayUser = str;
            return this;
        }

        public c Q(com.disney.wdpro.commons.x xVar) {
            this.time = xVar;
            return this;
        }

        public c x() {
            this.bidirectionalDb = true;
            return this;
        }

        public w y() {
            return new w(this);
        }

        public c z(List<? extends i> list) {
            this.channels = list;
            return this;
        }
    }

    private final class d implements ReplicatorChangeListener {
        private final String databaseName;
        private final List<g> listeners;
        private final boolean withMetrics;

        private void a(f fVar) {
            List<g> list = this.listeners;
            if (list != null) {
                Iterator<g> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(fVar);
                }
            }
        }

        private d(String str, boolean z, List<g> list) {
            this.databaseName = str;
            this.withMetrics = z;
            this.listeners = list;
        }

        public void changed(ReplicatorChange replicatorChange) {
            f fVar;
            ReplicatorActivityLevel activityLevel = replicatorChange.getStatus().getActivityLevel();
            replicatorChange.getStatus().getError();
            activityLevel.name();
            w.b0(replicatorChange.getReplicator());
            if (w.this.replicationCapture != null) {
                w.this.replicationCapture.b(replicatorChange);
            }
            if (ReplicatorActivityLevel.OFFLINE == activityLevel) {
                fVar = f.OFFLINE;
                w.this.handler.sendMessage(w.this.handler.obtainMessage(2));
            } else if (ReplicatorActivityLevel.IDLE == activityLevel) {
                f fVar2 = f.READY;
                w.this.handler.sendMessage(w.this.handler.obtainMessage(3));
                if (this.withMetrics) {
                    NewRelic.recordMetric(this.databaseName, "Replication", replicatorChange.getStatus().getProgress().getCompleted());
                }
                fVar = fVar2;
            } else if (ReplicatorActivityLevel.BUSY == activityLevel || ReplicatorActivityLevel.CONNECTING == activityLevel) {
                fVar = f.SYNCYING;
                if (w.this.pendingRecreate.get()) {
                    w.this.l0();
                }
            } else {
                ReplicatorActivityLevel replicatorActivityLevel = ReplicatorActivityLevel.STOPPED;
                if (replicatorActivityLevel == activityLevel && replicatorChange.getStatus().getError() != null) {
                    fVar = f.FAILED;
                    if (w.this.pendingRecreate.getAndSet(false)) {
                        w.this.B();
                    }
                } else if (replicatorActivityLevel == activityLevel) {
                    fVar = f.STOPPED;
                    if (w.this.pendingRecreate.getAndSet(false)) {
                        w.this.B();
                    }
                } else {
                    fVar = null;
                }
            }
            w.this.syncState = fVar;
            a(fVar);
        }
    }

    public interface e {
    }

    public enum f {
        OFFLINE,
        READY,
        SYNCYING,
        STOPPED,
        FAILED
    }

    public interface g {
        void a(f fVar);
    }

    private String A(String str) {
        if (this.builder.language == null) {
            return str;
        }
        return str + PriceUtils.RADIX_POINT + this.builder.language + "_" + this.builder.region;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        try {
            ListenerToken listenerToken = this.collectionChangeListenerToken;
            if (listenerToken != null) {
                listenerToken.remove();
                this.collectionChangeListenerToken = null;
            }
            this.cbDatabase.delete();
            boolean andSet = this.isRunning.getAndSet(false);
            this.pullReplicator = null;
            d0();
            if (andSet) {
                k0();
            }
        } catch (CouchbaseLiteException unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.couchbase.lite.CouchbaseLiteException */
    private void Q(Collection collection, Document document, String str) throws CouchbaseLiteException {
        if (document != null) {
            if (document.contains(CL_EXP)) {
                i0(collection, str, document.getInt(CL_EXP));
            } else {
                I();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        try {
            if (this.cbDatabase != null && !T()) {
                if (com.disney.wdpro.dash.util.f.b(this.cbDatabase) && this.cbDatabase.getDefaultCollection() != null && this.cbDatabase.getDefaultCollection().getDocument(com.disney.wdpro.dash.g.EXPIRATION_DOCUMENT) == null) {
                    o0(this.cbDatabase);
                    j0();
                    return;
                }
                return;
            }
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to handleExpirationOnOffline, DB is corrupted or null"));
        } catch (IllegalStateException | CouchbaseLiteException e2) {
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to get document Handle expiration offline. DB is closed ", e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        Document document;
        try {
            if (this.cbDatabase.getPath() != null && this.cbDatabase.getDefaultCollection().getCount() != 0) {
                if (this.cbDatabase.getDefaultCollection() == null || (document = this.cbDatabase.getDefaultCollection().getDocument(com.disney.wdpro.dash.g.EXPIRATION_DOCUMENT)) == null) {
                    return;
                }
                z();
                this.cbDatabase.getDefaultCollection().delete(document);
                return;
            }
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to handleExpirationOnReady, DB is closed"));
        } catch (CouchbaseLiteException | IllegalStateException e2) {
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to get document Handle expiration ready DB.", e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(CollectionChange collectionChange) {
        Iterator it = this.builder.collectionChangeListeners.iterator();
        while (it.hasNext()) {
            ((n) it.next()).collectionChanged(collectionChange.getDocumentIDs());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Thread W(Runnable runnable) {
        return new Thread(runnable, "dash-doc-replication-" + I());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.couchbase.lite.CouchbaseLiteException */
    public /* synthetic */ void X(DocumentReplication documentReplication) throws CouchbaseLiteException {
        String.format("DASH - Replication type: %s for db %s", documentReplication.isPush() ? "push" : "pull", I());
        Iterator it = documentReplication.getDocuments().iterator();
        while (it.hasNext()) {
            e0((ReplicatedDocument) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(CollectionChange collectionChange) {
        this.collectionChangeManager.collectionChanged(collectionChange.getDocumentIDs());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    public /* synthetic */ void Z() {
        Replicator replicator;
        if (T()) {
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to startSynchronization, DB is corrupted"));
            return;
        }
        synchronized (this.replicatorLock) {
            try {
                if (this.isRunning.get()) {
                    return;
                }
                Database database = this.cbDatabase;
                if (database == null || database.getPath() == null) {
                    d0();
                }
                if (this.cbDatabase != null) {
                    m0();
                    Replicator replicatorX = x();
                    this.pullReplicator = replicatorX;
                    if (replicatorX != null) {
                        this.isRunning.set(true);
                        replicator = this.pullReplicator;
                    } else {
                        replicator = null;
                    }
                } else {
                    replicator = null;
                }
                if (replicator != null) {
                    replicator.start();
                    I();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a0(String str, ReplicatedDocument replicatedDocument) {
        CouchbaseLiteException error = replicatedDocument.getError();
        if (error != null) {
            error.getMessage();
            I();
        } else if (replicatedDocument.getFlags().contains(DocumentFlag.DELETED)) {
            I();
        } else {
            I();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b0(Replicator replicator) {
        Consumer<Replicator> consumer = testReplicatorChangeObserver;
        if (consumer == null || replicator == null) {
            return;
        }
        consumer.accept(replicator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(final DocumentReplication documentReplication) {
        try {
            if (this.replicationCapture != null) {
                this.replicationCapture.a(documentReplication);
            }
        } catch (Throwable unused) {
            I();
        }
        if (this.builder.withExpirationListener) {
            this.executors.execute(new Runnable() { // from class: com.disney.wdpro.dash.couchbase.v
                /* JADX INFO: Thrown type has an unknown type hierarchy: com.couchbase.lite.CouchbaseLiteException */
                @Override // java.lang.Runnable
                public final void run() throws CouchbaseLiteException {
                    this.a.X(documentReplication);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.couchbase.lite.CouchbaseLiteException */
    private void e0(ReplicatedDocument replicatedDocument) throws CouchbaseLiteException {
        String id = replicatedDocument.getID();
        String.format("DASH - Replication doc ID: %s for db %s", id, I());
        try {
            Database databaseH = H();
            if (databaseH != null && com.disney.wdpro.dash.util.f.b(databaseH)) {
                Collection defaultCollection = databaseH.getDefaultCollection();
                if (defaultCollection != null) {
                    Q(defaultCollection, defaultCollection.getDocument(id), id);
                    a0(id, replicatedDocument);
                    return;
                }
                return;
            }
            new IllegalArgumentException("Closed DB");
            I();
        } catch (Exception unused) {
            I();
        }
    }

    private void g0() {
        Collection collectionA;
        Database database = this.cbDatabase;
        if (database == null || !com.disney.wdpro.dash.util.f.b(database) || (collectionA = com.disney.wdpro.dash.util.g.a(this.cbDatabase)) == null) {
            return;
        }
        try {
            ListenerToken listenerToken = this.collectionChangeListenerToken;
            if (listenerToken != null) {
                listenerToken.remove();
                this.collectionChangeListenerToken = null;
            }
            this.collectionChangeListenerToken = collectionA.addChangeListener(new CollectionChangeListener() { // from class: com.disney.wdpro.dash.couchbase.s
                public final void changed(Object obj) {
                    this.a.Y((CollectionChange) obj);
                }
            });
            I();
        } catch (Exception unused) {
            I();
        }
    }

    public static /* synthetic */ void j(ListenerToken listenerToken) {
        if (listenerToken != null) {
            listenerToken.remove();
        }
    }

    private void j0() {
        if (this.builder.offlineQueryUpdateInMillis <= 0 || this.handler.hasMessages(1)) {
            return;
        }
        Handler handler = this.handler;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.builder.offlineQueryUpdateInMillis);
    }

    private void m0() {
        if (this.pullReplicator == null) {
            return;
        }
        ListenerToken listenerToken = this.token;
        if (listenerToken != null) {
            listenerToken.remove();
            this.token = null;
        }
        y();
        this.pullReplicator.stop();
        this.pullReplicator = null;
        this.isRunning.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(Database database) {
        MutableDocument mutable;
        if (this.cbDatabase == null || T()) {
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to upsertExpirationDocument, DB is corrupted or null"));
            return;
        }
        try {
            long count = database.getDefaultCollection().getCount();
            String path = database.getPath();
            if (path != null && count != 0) {
                if (database.getDefaultCollection() == null) {
                    this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to upsertExpirationDocument, Collection for DB is null"));
                    return;
                }
                Document document = database.getDefaultCollection().getDocument(com.disney.wdpro.dash.g.EXPIRATION_DOCUMENT);
                if (document != null) {
                    mutable = document.toMutable();
                } else {
                    MutableDocument mutableDocument = new MutableDocument(com.disney.wdpro.dash.g.EXPIRATION_DOCUMENT);
                    mutableDocument.setDate(com.disney.wdpro.dash.g.LAST_OFFLINE_TRANSITION, new Date());
                    mutable = mutableDocument;
                }
                mutable.setDate(com.disney.wdpro.dash.g.LAST_UPDATE, new Date());
                if (database.getDefaultCollection() != null) {
                    database.getDefaultCollection().save(mutable);
                    return;
                } else {
                    this.builder.crashHelper.recordHandledException(new IllegalStateException("DASH - Error trying to save document, data is not available"));
                    return;
                }
            }
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to upsertExpirationDocument, DB is closed? path=" + path + " count=" + count));
        } catch (CouchbaseLiteException unused) {
        }
    }

    private Replicator x() {
        final w wVar;
        Replicator replicator = null;
        if (!E()) {
            new Throwable("DASH - App is in background, not starting replication");
            return null;
        }
        try {
            String str = this.builder.syncGatewayUrl;
            nm.b.a(str);
            try {
                if (this.cbDatabase == null || T() || !com.disney.wdpro.dash.util.f.b(this.cbDatabase)) {
                    this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to buildReplicator, DB is corrupted"));
                    return null;
                }
                ReplicatorConfiguration replicatorConfiguration = new ReplicatorConfiguration(new URLEndpoint(new URI(str)));
                Collection collectionA = com.disney.wdpro.dash.util.g.a(this.cbDatabase);
                if (collectionA == null) {
                    new Throwable("DASH - Error trying to buildReplicator, Collection is null");
                    return null;
                }
                CollectionConfiguration collectionConfiguration = replicatorConfiguration.getCollectionConfiguration(collectionA);
                if (collectionConfiguration == null) {
                    collectionConfiguration = new CollectionConfiguration();
                }
                replicatorConfiguration.setContinuous(this.builder.continuousReplication);
                collectionConfiguration.setConflictResolver(new f0());
                replicatorConfiguration.setType(this.builder.bidirectionalDb ? ReplicatorType.PUSH_AND_PULL : ReplicatorType.PULL);
                ArrayList arrayList = new ArrayList();
                for (i iVar : this.builder.channels) {
                    arrayList.add(N(iVar));
                    N(iVar);
                    I();
                }
                collectionConfiguration.setChannels(arrayList);
                if (this.builder.sessionProvider != null) {
                    String strA = this.builder.sessionProvider.a();
                    if (strA == null) {
                        return null;
                    }
                    replicatorConfiguration.setAuthenticator(new SessionAuthenticator(strA));
                } else {
                    if (this.builder.syncGatewayUser == null || this.builder.syncGatewayPass == null) {
                        throw new IllegalArgumentException("User and Password should not be null");
                    }
                    replicatorConfiguration.setAuthenticator(new BasicAuthenticator(this.builder.syncGatewayUser, this.builder.syncGatewayPass.toCharArray()));
                }
                replicatorConfiguration.addCollection(collectionA, collectionConfiguration);
                Replicator replicator2 = new Replicator(replicatorConfiguration);
                try {
                    if (!this.builder.collectionChangeListeners.isEmpty()) {
                        y();
                        this.listenerTokens.add(collectionA.addChangeListener(new CollectionChangeListener() { // from class: com.disney.wdpro.dash.couchbase.t
                            public final void changed(Object obj) {
                                this.a.V((CollectionChange) obj);
                            }
                        }));
                    }
                } catch (Exception unused) {
                }
                try {
                    wVar = this;
                    try {
                        replicator2.addChangeListener(new d(I(), this.builder.metrics, this.listeners));
                        ListenerToken listenerToken = wVar.token;
                        if (listenerToken != null) {
                            listenerToken.remove();
                        }
                        wVar.token = replicator2.addDocumentReplicationListener(wVar.documentReplicationExecutor, new DocumentReplicationListener() { // from class: com.disney.wdpro.dash.couchbase.u
                            public final void replication(DocumentReplication documentReplication) {
                                this.a.c0(documentReplication);
                            }
                        });
                        if (!wVar.builder.startReplicationImmediately) {
                            return replicator2;
                        }
                        wVar.I();
                        replicator2.start();
                        return replicator2;
                    } catch (Exception unused2) {
                        replicator = replicator2;
                        wVar.I();
                        return replicator;
                    }
                } catch (Exception unused3) {
                    wVar = this;
                }
            } catch (Exception unused4) {
            }
        } catch (Exception unused5) {
            wVar = this;
        }
    }

    private void y() {
        this.listenerTokens.forEach(new Consumer() { // from class: com.disney.wdpro.dash.couchbase.p
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w.j((ListenerToken) obj);
            }
        });
        this.listenerTokens = new HashSet();
    }

    private void z() {
        if (this.builder.offlineQueryUpdateInMillis > 0) {
            this.handler.removeMessages(1);
        }
    }

    public void C() {
        try {
            synchronized (this.replicatorLock) {
                try {
                    ListenerToken listenerToken = this.collectionChangeListenerToken;
                    if (listenerToken != null) {
                        listenerToken.remove();
                        this.collectionChangeListenerToken = null;
                    }
                    this.cbDatabase.delete();
                    this.isRunning.set(false);
                    this.pullReplicator = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (CouchbaseLiteException unused) {
        }
    }

    public i D(final String str) {
        return this.cbChannels.values().stream().filter(new Predicate() { // from class: com.disney.wdpro.dash.couchbase.r
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((i) obj).isChannelNameEqualsTo(str);
            }
        }).findFirst().orElse(null);
    }

    public boolean E() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        int i = runningAppProcessInfo.importance;
        return i == 100 || i == 200;
    }

    public i F(i.a aVar) {
        return this.cbChannels.get(aVar);
    }

    public h G() {
        return this.collectionChangeManager;
    }

    public Database H() {
        return this.cbDatabase;
    }

    public String I() {
        return A(this.builder.dbName) + this.builder.syncGatewayDBSuffix;
    }

    public String J() {
        return this.builder.destination != null ? this.builder.destination : "";
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    public String K(String str, String str2) {
        for (i iVar : this.cbChannels.values()) {
            if (iVar.getSimplifiedName().equalsIgnoreCase(str)) {
                if (iVar == null) {
                    return null;
                }
                return getDocumentMetaId(str2, iVar);
            }
        }
        iVar = null;
        if (iVar == null) {
            return null;
        }
        return getDocumentMetaId(str2, iVar);
    }

    public String L(String str, String str2, i iVar) {
        return str + PriceUtils.RADIX_POINT + N(iVar) + PriceUtils.RADIX_POINT + str2;
    }

    public boolean M() {
        return this.isRunning.get();
    }

    public String N(i iVar) {
        return iVar.isMultiLanguage() ? A(iVar.getCompleteName()) : iVar.getCompleteName();
    }

    public f O() {
        return this.syncState;
    }

    public int P() {
        return this.builder.offlineQueryUpdateInMillis;
    }

    public boolean T() {
        return this.isDBCorrupted;
    }

    public Boolean U() {
        Database database = this.cbDatabase;
        return Boolean.valueOf((database == null || !com.disney.wdpro.dash.util.f.b(database) || this.isDBCorrupted) ? false : true);
    }

    @Override // com.disney.wdpro.dash.couchbase.session_sync.h
    public String a(String str) {
        Collection defaultCollection;
        Document document;
        String string;
        if (str != null && !str.isEmpty()) {
            try {
                Database databaseH = H();
                if (databaseH != null && com.disney.wdpro.dash.util.f.b(databaseH) && (defaultCollection = databaseH.getDefaultCollection()) != null && (document = defaultCollection.getDocument(str)) != null && (string = document.getString("Correlation-Id")) != null) {
                    return string;
                }
            } catch (Exception unused) {
            }
        }
        return "000000";
    }

    @Override // com.disney.wdpro.dash.couchbase.z
    public Map<String, Object> b(String str) {
        return a0.c(this, str);
    }

    @Override // com.disney.wdpro.dash.couchbase.session_sync.h
    public String c() {
        return I();
    }

    @Override // com.disney.wdpro.dash.couchbase.z
    public zm0.i<Map<String, Object>> d(String str) {
        return a0.b(this, str);
    }

    public void d0() {
        boolean zA = false;
        for (int i = 0; i < 2; i++) {
            try {
                String strI = I();
                DatabaseConfiguration databaseConfiguration = new DatabaseConfiguration();
                if (this.builder.encryptionPassword != null) {
                    databaseConfiguration.setEncryptionKey(new EncryptionKey(this.builder.encryptionPassword));
                }
                if (this.builder.preloadDB || i > 0) {
                    zA = nm.a.a(this.builder.context, strI, strI, databaseConfiguration);
                }
                if (this.builder.deleteIfExisting && Database.exists(strI, this.builder.context.getFilesDir())) {
                    Database.delete(strI, this.builder.context.getFilesDir());
                }
                Database database = new Database(strI, databaseConfiguration);
                this.cbDatabase = database;
                database.toString();
                g0();
                return;
            } catch (Exception e2) {
                if (i != 0) {
                    this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to re-configure the DB. Was preloaded DB copied?--> " + zA, e2));
                    this.isDBCorrupted = true;
                    return;
                }
                if (!nm.a.c(I(), this.builder.context)) {
                    this.builder.crashHelper.recordHandledException(new Exception("DASH - Unable to remove Corrupted DB at directory: " + this.cbDatabase.getPath(), e2));
                    this.isDBCorrupted = true;
                    return;
                }
            }
        }
    }

    public void f0() {
        Replicator replicator = this.pullReplicator;
        if (replicator == null || replicator.getStatus() == null) {
            B();
            return;
        }
        if (ReplicatorActivityLevel.STOPPED == this.pullReplicator.getStatus().getActivityLevel()) {
            B();
        } else {
            this.pendingRecreate.set(true);
            l0();
        }
    }

    @Override // com.disney.wdpro.dash.couchbase.z
    public <T> com.disney.wdpro.dash.g<T> getDocument(String str, Class<T> cls, b0<T> b0Var) {
        return a0.a(this, str, cls, b0Var);
    }

    @Override // com.disney.wdpro.dash.couchbase.z
    public String getDocumentMetaId(String str, i iVar) {
        return N(iVar) + PriceUtils.RADIX_POINT + str;
    }

    public void h0(com.disney.wdpro.dash.couchbase.session_sync.n nVar, com.disney.wdpro.dash.couchbase.session_sync.k kVar) {
        this.replicationCapture = new com.disney.wdpro.dash.couchbase.session_sync.d(this, nVar, kVar);
    }

    public void i0(Collection collection, String str, int i) throws CouchbaseLiteException {
        if (collection == null) {
            I();
        } else {
            collection.setDocumentExpiration(str, new Date(((long) i) * 1000));
            I();
        }
    }

    public void k0() {
        this.executors.execute(new Runnable() { // from class: com.disney.wdpro.dash.couchbase.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Z();
            }
        });
    }

    public void l0() {
        synchronized (this.replicatorLock) {
            m0();
        }
    }

    public void n0() {
        this.replicationCapture = null;
    }

    public boolean p0(String str, Map<String, Object> map) {
        Database databaseH = H();
        try {
            Collection defaultCollection = databaseH.getDefaultCollection();
            if (defaultCollection == null) {
                String unused = this.builder.dbName;
                return false;
            }
            MutableDocument document = defaultCollection.getDocument(str);
            if (document == null) {
                document = new MutableDocument(str);
            }
            MutableDocument mutable = document.toMutable();
            Map map2 = (Map) this.objectMapper.convertValue(map, new b());
            for (String str2 : map2.keySet()) {
                mutable.setValue(str2, map2.get(str2));
            }
            return databaseH.getDefaultCollection().save(mutable, ConcurrencyControl.LAST_WRITE_WINS);
        } catch (Exception e2) {
            String unused2 = this.builder.dbName;
            e2.getMessage();
            return false;
        }
    }

    public void w(g gVar) {
        this.listeners.add(gVar);
    }

    private w(c cVar) {
        this.objectMapper = new ObjectMapper();
        this.isDBCorrupted = false;
        this.listeners = new ArrayList();
        this.cbChannels = new HashMap();
        this.listenerTokens = new HashSet();
        this.executors = Executors.newCachedThreadPool();
        this.replicatorLock = new Object();
        this.collectionChangeManager = new h();
        this.builder = cVar;
        c.n(cVar);
        this.documentReplicationExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.disney.wdpro.dash.couchbase.q
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return this.a.W(runnable);
            }
        });
        HandlerThread handlerThread = new HandlerThread("dbOperationsThread");
        handlerThread.start();
        this.handler = new a(handlerThread.getLooper());
        d0();
        for (i iVar : cVar.channels) {
            if (iVar.getBaseName() != null) {
                this.cbChannels.put(iVar.getBaseName(), iVar);
            }
        }
        this.replicationCapture = null;
        this.isRunning = new AtomicBoolean(false);
        this.pendingRecreate = new AtomicBoolean(false);
    }
}
