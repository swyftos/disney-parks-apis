package com.adobe.marketing.mobile;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Process;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LegacyThirdPartyQueue extends LegacyAbstractHitDatabase {
    protected static final String THIRDPARTY_DB_CREATE_STATEMENT = "CREATE TABLE IF NOT EXISTS HITS (ID INTEGER PRIMARY KEY AUTOINCREMENT, URL TEXT, POSTBODY TEXT, POSTTYPE TEXT, TIMESTAMP INTEGER, TIMEOUT INTEGER)";
    protected static final String THIRDPARTY_FILENAME = "ADBMobile3rdPartyDataCache.sqlite";
    protected static final String THIRDPARTY_LOG_PREFIX = "External Callback";
    protected static final String THIRDPARTY_THREAD_SUFFIX = "third-party";
    private static final int THIRDPARTY_TIMEOUT_COOLDOWN_TIMER = 30;
    private static final int THIRDPARTY_TIMESTAMP_DISABLED_WAIT_THRESHOLD = 60;
    private static final String _hitsNumberOfRowsToReturn = "1";
    private static final String _hitsOrderBy = "ID ASC";
    private static final String _hitsTableName = "HITS";
    private SQLiteStatement _preparedInsertStatement = null;
    private static final String[] _hitsSelectedColumns = {AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID, "URL", "POSTBODY", "POSTTYPE", "TIMESTAMP", "TIMEOUT"};
    private static LegacyThirdPartyQueue _instance = null;
    private static final Object _instanceMutex = new Object();

    protected static LegacyThirdPartyQueue sharedInstance() {
        LegacyThirdPartyQueue legacyThirdPartyQueue;
        synchronized (_instanceMutex) {
            if (_instance == null) {
                _instance = new LegacyThirdPartyQueue();
            }
            legacyThirdPartyQueue = _instance;
        }
        return legacyThirdPartyQueue;
    }

    protected LegacyThirdPartyQueue() {
        this.fileName = fileName();
        this.logPrefix = logPrefix();
        this.dbCreateStatement = THIRDPARTY_DB_CREATE_STATEMENT;
        this.lastHitTimestamp = 0L;
        initDatabaseBacking(new File(LegacyStaticMethods.getCacheDirectory(), this.fileName));
        this.numberOfUnsentHits = getTrackingQueueSize();
    }

    protected void queue(String str, String str2, String str3, long j, long j2) {
        LegacyMobileConfig legacyMobileConfig = LegacyMobileConfig.getInstance();
        if (legacyMobileConfig == null) {
            LegacyStaticMethods.logErrorFormat("%s - Cannot send hit, MobileConfig is null (this really shouldn't happen)", this.logPrefix);
            return;
        }
        if (legacyMobileConfig.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
            LegacyStaticMethods.logDebugFormat("%s - Ignoring hit due to privacy status being opted out", this.logPrefix);
            return;
        }
        synchronized (this.dbMutex) {
            try {
                this._preparedInsertStatement.bindString(1, str);
                if (str2 != null && str2.length() > 0) {
                    this._preparedInsertStatement.bindString(2, str2);
                } else {
                    this._preparedInsertStatement.bindNull(2);
                }
                if (str3 != null && str3.length() > 0) {
                    this._preparedInsertStatement.bindString(3, str3);
                } else {
                    this._preparedInsertStatement.bindNull(3);
                }
                this._preparedInsertStatement.bindLong(4, j);
                this._preparedInsertStatement.bindLong(5, j2);
                this._preparedInsertStatement.execute();
                this.numberOfUnsentHits++;
                this._preparedInsertStatement.clearBindings();
            } catch (SQLException e) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to insert url (%s)", this.logPrefix, str);
                resetDatabase(e);
            } catch (Exception e2) {
                LegacyStaticMethods.logErrorFormat("%s - Unknown error while inserting url (%s)", this.logPrefix, str);
                resetDatabase(e2);
            }
        }
        kick(false);
    }

    protected String threadSuffix() {
        return THIRDPARTY_THREAD_SUFFIX;
    }

    protected String logPrefix() {
        return THIRDPARTY_LOG_PREFIX;
    }

    protected String fileName() {
        return THIRDPARTY_FILENAME;
    }

    @Override // com.adobe.marketing.mobile.LegacyAbstractDatabaseBacking
    protected void prepareStatements() {
        try {
            this._preparedInsertStatement = this.database.compileStatement("INSERT INTO HITS (URL, POSTBODY, POSTTYPE, TIMESTAMP, TIMEOUT) VALUES (?, ?, ?, ?, ?)");
        } catch (SQLException e) {
            LegacyStaticMethods.logErrorFormat("%s - Unable to create database due to a sql error (%s)", this.logPrefix, e.getLocalizedMessage());
        } catch (NullPointerException e2) {
            LegacyStaticMethods.logErrorFormat("%s - Unable to create database due to an invalid path (%s)", this.logPrefix, e2.getLocalizedMessage());
        } catch (Exception e3) {
            LegacyStaticMethods.logErrorFormat("%s - Unable to create database due to an unexpected error (%s)", this.logPrefix, e3.getLocalizedMessage());
        }
    }

    @Override // com.adobe.marketing.mobile.LegacyAbstractHitDatabase
    protected LegacyAbstractHitDatabase.Hit selectOldestHit() {
        LegacyAbstractHitDatabase.Hit hit;
        Throwable th;
        LegacyAbstractHitDatabase.Hit hit2;
        Cursor cursorQuery;
        synchronized (this.dbMutex) {
            Cursor cursor = null;
            hit2 = null;
            Cursor cursor2 = null;
            cursor = null;
            try {
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.database;
                        String[] strArr = _hitsSelectedColumns;
                        if (sQLiteDatabase instanceof SQLiteDatabase) {
                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, _hitsTableName, strArr, (String) null, (String[]) null, (String) null, (String) null, _hitsOrderBy, "1");
                        } else {
                            cursorQuery = sQLiteDatabase.query(_hitsTableName, strArr, null, null, null, null, _hitsOrderBy, "1");
                        }
                        Cursor cursor3 = cursorQuery;
                        try {
                            try {
                                if (cursor3.moveToFirst()) {
                                    hit = new LegacyAbstractHitDatabase.Hit();
                                    try {
                                        hit.identifier = cursor3.getString(0);
                                        hit.urlFragment = cursor3.getString(1);
                                        hit.postBody = cursor3.getString(2);
                                        hit.postType = cursor3.getString(3);
                                        hit.timestamp = cursor3.getLong(4);
                                        hit.timeout = cursor3.getInt(5);
                                        hit2 = hit;
                                    } catch (SQLException e) {
                                        e = e;
                                        cursor = cursor3;
                                        LegacyStaticMethods.logErrorFormat("%s - Unable to read from database (%s)", this.logPrefix, e.getMessage());
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        hit2 = hit;
                                    } catch (Exception e2) {
                                        e = e2;
                                        cursor = cursor3;
                                        LegacyStaticMethods.logErrorFormat("%s - Unknown error reading from database (%s)", this.logPrefix, e.getMessage());
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        hit2 = hit;
                                    }
                                }
                                if (cursor3 != null) {
                                    cursor3.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                    throw th;
                                }
                                throw th;
                            }
                        } catch (SQLException e3) {
                            e = e3;
                            hit = null;
                        } catch (Exception e4) {
                            e = e4;
                            hit = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (SQLException e5) {
                    e = e5;
                    hit = null;
                } catch (Exception e6) {
                    e = e6;
                    hit = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return hit2;
    }

    protected LegacyThirdPartyQueue getWorker() {
        return sharedInstance();
    }

    @Override // com.adobe.marketing.mobile.LegacyAbstractHitDatabase
    protected Runnable workerThread() {
        final LegacyThirdPartyQueue worker = getWorker();
        return new Runnable() { // from class: com.adobe.marketing.mobile.LegacyThirdPartyQueue.1
            @Override // java.lang.Runnable
            public void run() {
                LegacyAbstractHitDatabase.Hit hitSelectOldestHit;
                Process.setThreadPriority(10);
                boolean offlineTrackingEnabled = LegacyMobileConfig.getInstance().getOfflineTrackingEnabled();
                HashMap map = new HashMap();
                map.put("Accept-Language", LegacyStaticMethods.getDefaultAcceptLanguage());
                map.put("User-Agent", LegacyStaticMethods.getDefaultUserAgent());
                while (true) {
                    if (LegacyMobileConfig.getInstance().getPrivacyStatus() != MobilePrivacyStatus.OPT_IN || !LegacyMobileConfig.getInstance().networkConnectivity() || (hitSelectOldestHit = worker.selectOldestHit()) == null || hitSelectOldestHit.urlFragment == null) {
                        break;
                    }
                    if (!offlineTrackingEnabled && hitSelectOldestHit.timestamp < LegacyStaticMethods.getTimeSince1970() - 60) {
                        try {
                            worker.deleteHit(hitSelectOldestHit.identifier);
                        } catch (LegacyAbstractDatabaseBacking.CorruptedDatabaseException e) {
                            worker.resetDatabase(e);
                        }
                    } else {
                        hitSelectOldestHit.postBody = hitSelectOldestHit.postBody != null ? hitSelectOldestHit.postBody : "";
                        hitSelectOldestHit.postType = hitSelectOldestHit.postType != null ? hitSelectOldestHit.postType : "";
                        hitSelectOldestHit.timeout = hitSelectOldestHit.timeout < 2 ? 2000 : hitSelectOldestHit.timeout * 1000;
                        if (LegacyRequestHandler.sendThirdPartyRequest(hitSelectOldestHit.urlFragment, hitSelectOldestHit.postBody, map, hitSelectOldestHit.timeout, hitSelectOldestHit.postType, LegacyThirdPartyQueue.this.logPrefix)) {
                            try {
                                worker.deleteHit(hitSelectOldestHit.identifier);
                                worker.lastHitTimestamp = hitSelectOldestHit.timestamp;
                            } catch (LegacyAbstractDatabaseBacking.CorruptedDatabaseException e2) {
                                worker.resetDatabase(e2);
                            }
                        } else {
                            LegacyStaticMethods.logWarningFormat("%s - Unable to forward hit (%s)", LegacyThirdPartyQueue.this.logPrefix, hitSelectOldestHit.urlFragment);
                            if (LegacyMobileConfig.getInstance().getOfflineTrackingEnabled()) {
                                LegacyStaticMethods.logDebugFormat("%s - Network error, imposing internal cooldown (%d seconds)", LegacyThirdPartyQueue.this.logPrefix, 30L);
                                for (int i = 0; i < 30; i++) {
                                    try {
                                        if (!LegacyMobileConfig.getInstance().networkConnectivity()) {
                                            break;
                                        }
                                        Thread.sleep(1000L);
                                    } catch (Exception e3) {
                                        LegacyStaticMethods.logWarningFormat("%s - Background Thread Interrupted (%s)", LegacyThirdPartyQueue.this.logPrefix, e3.getMessage());
                                    }
                                }
                            } else {
                                try {
                                    worker.deleteHit(hitSelectOldestHit.identifier);
                                } catch (LegacyAbstractDatabaseBacking.CorruptedDatabaseException e4) {
                                    worker.resetDatabase(e4);
                                }
                            }
                        }
                    }
                }
                worker.bgThreadActive = false;
            }
        };
    }
}
