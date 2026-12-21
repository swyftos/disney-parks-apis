package com.disney.wdpro.dash.couchbase;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.couchbase.lite.AbstractDatabase;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.DatabaseConfiguration;
import com.couchbase.lite.Document;
import com.couchbase.lite.EncryptionKey;
import com.couchbase.lite.ListenerToken;
import com.couchbase.lite.MutableDocument;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.dash.couchbase.utils.CopyUtils;
import com.disney.wdpro.dash.util.CBUtilsKt;
import com.disney.wdpro.dlog.DLog;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Database {
    private final Builder builder;
    private final Map<CouchBaseChannel.BaseChannelName, CouchBaseChannel> cbChannels;
    private com.couchbase.lite.Database cbDatabase;
    private final Executor executors;
    private final Handler handler;
    private boolean isDBCorrupted;
    private final AtomicBoolean isRunning;
    private Set<ListenerToken> listenerTokens;
    private final List<Object> listeners;
    private final AtomicBoolean pendingRecreate;

    public interface PreReplicationTask {
    }

    private Database(Builder builder) {
        this.isDBCorrupted = false;
        this.listeners = new ArrayList();
        this.cbChannels = new HashMap();
        this.listenerTokens = new HashSet();
        this.executors = Executors.newCachedThreadPool();
        this.builder = builder;
        Builder.m1118$$Nest$fgetpreReplicationTask(builder);
        HandlerThread handlerThread = new HandlerThread("dbOperationsThread");
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper()) { // from class: com.disney.wdpro.dash.couchbase.Database.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    Database database = Database.this;
                    database.upsertExpirationDocument(database.cbDatabase);
                } else if (i == 2) {
                    Database.this.handleExpirationOnOffline();
                } else {
                    if (i != 3) {
                        return;
                    }
                    Database.this.handleExpirationOnReady();
                }
            }
        };
        open();
        for (CouchBaseChannel couchBaseChannel : builder.channels) {
            if (couchBaseChannel.getBaseName() != null) {
                this.cbChannels.put(couchBaseChannel.getBaseName(), couchBaseChannel);
            }
        }
        this.isRunning = new AtomicBoolean(false);
        this.pendingRecreate = new AtomicBoolean(false);
    }

    public com.couchbase.lite.Database getDatabase() {
        return this.cbDatabase;
    }

    public boolean isDBCorrupted() {
        return this.isDBCorrupted;
    }

    public String getNameForChannel(CouchBaseChannel couchBaseChannel) {
        if (couchBaseChannel.isMultiLanguage()) {
            return concatLocale(couchBaseChannel.getCompleteName());
        }
        return couchBaseChannel.getCompleteName();
    }

    private String concatLocale(String str) {
        if (this.builder.language == null) {
            return str;
        }
        return str + "." + this.builder.language + "_" + this.builder.region;
    }

    public CouchBaseChannel getCBChannelByName(CouchBaseChannel.BaseChannelName baseChannelName) {
        return this.cbChannels.get(baseChannelName);
    }

    public <T> Result<T> getDocument(String str, Class<T> cls, DocumentDeserializer<T> documentDeserializer) {
        return DocumentDatabaseKt.getDocumentKt(this, str, cls, documentDeserializer);
    }

    public String getDocumentMetaId(String str, CouchBaseChannel couchBaseChannel) {
        return getNameForChannel(couchBaseChannel) + "." + str;
    }

    public String getDbName() {
        return concatLocale(this.builder.dbName) + this.builder.syncGatewayDBSuffix;
    }

    public void open() {
        boolean zCopyCouchbaseDatabase = false;
        for (int i = 0; i < 2; i++) {
            try {
                String dbName = getDbName();
                DatabaseConfiguration databaseConfiguration = new DatabaseConfiguration();
                if (this.builder.encryptionPassword != null) {
                    databaseConfiguration.setEncryptionKey(new EncryptionKey(this.builder.encryptionPassword));
                }
                if (this.builder.preloadDB || i > 0) {
                    zCopyCouchbaseDatabase = CopyUtils.copyCouchbaseDatabase(this.builder.context, dbName, dbName, databaseConfiguration);
                }
                if (this.builder.deleteIfExisting && AbstractDatabase.exists(dbName, this.builder.context.getFilesDir())) {
                    AbstractDatabase.delete(dbName, this.builder.context.getFilesDir());
                }
                com.couchbase.lite.Database database = new com.couchbase.lite.Database(dbName, databaseConfiguration);
                this.cbDatabase = database;
                DLog.v("DASH - Database %s is %s ", dbName, database.toString());
                return;
            } catch (Exception e) {
                DLog.e(e, "DASH - Error trying to open the DB. Was preloaded DB copied?--> " + zCopyCouchbaseDatabase, new Object[0]);
                if (i == 0) {
                    DLog.i(e, "DASH - Retry preloading the DB.", new Object[0]);
                    if (!CopyUtils.removeCorruptedDB(getDbName(), this.builder.context)) {
                        DLog.e(e, "DASH - Unable to remove Corrupted DB directory.", new Object[0]);
                        this.builder.crashHelper.recordHandledException(new Exception("DASH - Unable to remove Corrupted DB at directory: " + this.cbDatabase.getPath(), e));
                        this.isDBCorrupted = true;
                        return;
                    }
                } else {
                    DLog.e(e, "DASH - Error trying to re-configure the DB. Exiting", new Object[0]);
                    this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to re-configure the DB. Was preloaded DB copied?--> " + zCopyCouchbaseDatabase, e));
                    this.isDBCorrupted = true;
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upsertExpirationDocument(com.couchbase.lite.Database database) {
        MutableDocument mutable;
        if (this.cbDatabase == null || isDBCorrupted()) {
            DLog.e("DASH - Error trying to upsertExpirationDocument, DB is corrupted or null", new Object[0]);
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to upsertExpirationDocument, DB is corrupted or null"));
            return;
        }
        try {
            long count = database.getDefaultCollection().getCount();
            String path = database.getPath();
            if (path != null && count != 0) {
                if (database.getDefaultCollection() != null) {
                    Document document = database.getDefaultCollection().getDocument("doc_expiration");
                    if (document != null) {
                        mutable = document.toMutable();
                    } else {
                        MutableDocument mutableDocument = new MutableDocument("doc_expiration");
                        mutableDocument.setDate("lastOfflineTransition", new Date());
                        mutable = mutableDocument;
                    }
                    mutable.setDate("lastUpdate", new Date());
                    if (database.getDefaultCollection() != null) {
                        database.getDefaultCollection().save(mutable);
                        return;
                    } else {
                        DLog.e("DASH - Error trying to save document, data is not available", new Object[0]);
                        this.builder.crashHelper.recordHandledException(new IllegalStateException("DASH - Error trying to save document, data is not available"));
                        return;
                    }
                }
                DLog.e("DASH - Error trying to upsertExpirationDocument, Collection for DB is null", new Object[0]);
                this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to upsertExpirationDocument, Collection for DB is null"));
                return;
            }
            String str = "DASH - Error trying to upsertExpirationDocument, DB is closed? path=" + path + " count=" + count;
            DLog.e(str, new Object[0]);
            this.builder.crashHelper.recordHandledException(new Exception(str));
        } catch (CouchbaseLiteException e) {
            DLog.e(e, "DASH - Error trying to save expiration document", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleExpirationOnOffline() {
        try {
            if (this.cbDatabase != null && !isDBCorrupted()) {
                if (CBUtilsKt.isOpenForOperations(this.cbDatabase) && this.cbDatabase.getDefaultCollection() != null && this.cbDatabase.getDefaultCollection().getDocument("doc_expiration") == null) {
                    upsertExpirationDocument(this.cbDatabase);
                    startExpirationTimer();
                    return;
                }
                return;
            }
            DLog.e("DASH - Error trying to handleExpirationOnOffline, DB is corrupted or null", new Object[0]);
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to handleExpirationOnOffline, DB is corrupted or null"));
        } catch (CouchbaseLiteException | IllegalStateException e) {
            DLog.e(e, "DASH - Error trying to purge expiration document", new Object[0]);
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to get document Handle expiration offline. DB is closed ", e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleExpirationOnReady() {
        Document document;
        try {
            if (this.cbDatabase.getPath() != null && this.cbDatabase.getDefaultCollection().getCount() != 0) {
                if (this.cbDatabase.getDefaultCollection() == null || (document = this.cbDatabase.getDefaultCollection().getDocument("doc_expiration")) == null) {
                    return;
                }
                clearExpirationTimer();
                this.cbDatabase.getDefaultCollection().delete(document);
                return;
            }
            DLog.e("DASH - Error trying to handleExpirationOnReady, DB is closed", new Object[0]);
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to handleExpirationOnReady, DB is closed"));
        } catch (CouchbaseLiteException | IllegalStateException e) {
            DLog.e(e, "DASH - Error trying to purge expiration document", new Object[0]);
            this.builder.crashHelper.recordHandledException(new Exception("DASH - Error trying to get document Handle expiration ready DB.", e));
        }
    }

    private void startExpirationTimer() {
        if (this.builder.offlineQueryUpdateInMillis <= 0 || this.handler.hasMessages(1)) {
            return;
        }
        Handler handler = this.handler;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.builder.offlineQueryUpdateInMillis);
    }

    private void clearExpirationTimer() {
        if (this.builder.offlineQueryUpdateInMillis > 0) {
            this.handler.removeMessages(1);
        }
    }

    public static class Builder {
        private final Context context;
        private final CrashHelper crashHelper;
        private String dbName;
        private boolean deleteIfExisting;
        private String encryptionPassword;
        private String language;
        private int offlineQueryUpdateInMillis;
        private boolean preloadDB;
        private String region;
        private List<? extends CouchBaseChannel> channels = new ArrayList();
        private String syncGatewayDBSuffix = "";
        private Set<Object> collectionChangeListeners = new HashSet();

        /* JADX INFO: renamed from: -$$Nest$fgetpreReplicationTask, reason: not valid java name */
        static /* bridge */ /* synthetic */ PreReplicationTask m1118$$Nest$fgetpreReplicationTask(Builder builder) {
            builder.getClass();
            return null;
        }

        public Builder(Context context, CrashHelper crashHelper) {
            this.context = context;
            this.crashHelper = crashHelper;
        }

        public Builder withChannels(List<? extends CouchBaseChannel> list) {
            this.channels = list;
            return this;
        }

        public Builder withDBName(String str) {
            this.dbName = str;
            return this;
        }

        public Database build() {
            return new Database(this);
        }
    }
}
