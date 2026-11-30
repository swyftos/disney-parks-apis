package com.adobe.marketing.mobile.internal.eventhub.history;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.internal.util.SQLiteDatabaseHelper;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidEventHistoryDatabase.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistoryDatabase;", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistoryDatabase;", "()V", "database", "Landroid/database/sqlite/SQLiteDatabase;", "databaseFile", "Ljava/io/File;", "dbMutex", "", "closeDatabase", "", "delete", "", "hash", "", "from", "to", "insert", "", "timestampMS", "openDatabase", "openOrMigrateEventHistoryDatabaseFile", "query", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AndroidEventHistoryDatabase implements EventHistoryDatabase {
    private static final String COLUMN_HASH = "eventHash";
    private static final String COLUMN_TIMESTAMP = "timestamp";
    private static final String DATABASE_NAME = "com.adobe.module.core.eventhistory";
    private static final String DATABASE_NAME_1X = "EventHistory";
    private static final String LOG_TAG = "AndroidEventHistoryDatabase";
    private static final String QUERY_COUNT = "count";
    private static final int QUERY_COUNT_INDEX = 0;
    private static final String QUERY_NEWEST = "newest";
    private static final int QUERY_NEWEST_INDEX = 2;
    private static final String QUERY_OLDEST = "oldest";
    private static final int QUERY_OLDEST_INDEX = 1;
    private static final String TABLE_NAME = "Events";
    private SQLiteDatabase database;
    private final File databaseFile;
    private final Object dbMutex;

    public AndroidEventHistoryDatabase() throws EventHistoryDatabaseCreationException {
        Object obj = new Object();
        this.dbMutex = obj;
        File fileOpenOrMigrateEventHistoryDatabaseFile = openOrMigrateEventHistoryDatabaseFile();
        this.databaseFile = fileOpenOrMigrateEventHistoryDatabaseFile;
        synchronized (obj) {
            if (!SQLiteDatabaseHelper.createTableIfNotExist(fileOpenOrMigrateEventHistoryDatabaseFile.getPath(), "CREATE TABLE IF NOT EXISTS Events (eventHash INTEGER, timestamp INTEGER);")) {
                throw new EventHistoryDatabaseCreationException("An error occurred while creating the Events table in the Android Event History database.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final File openOrMigrateEventHistoryDatabaseFile() throws EventHistoryDatabaseCreationException {
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            throw new EventHistoryDatabaseCreationException("Failed to create/open database com.adobe.module.core.eventhistory, error message: ApplicationContext is null");
        }
        File databasePath = applicationContext.getDatabasePath(DATABASE_NAME);
        if (databasePath.exists()) {
            Intrinsics.checkNotNullExpressionValue(databasePath, "database");
            return databasePath;
        }
        File applicationCacheDir = ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir();
        if (applicationCacheDir == null) {
            Intrinsics.checkNotNullExpressionValue(databasePath, "database");
            return databasePath;
        }
        try {
            File file = new File(applicationCacheDir, DATABASE_NAME_1X);
            if (file.exists()) {
                Intrinsics.checkNotNullExpressionValue(databasePath, "database");
                FileUtils.moveFile(file, databasePath);
                Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Successfully moved database EventHistory from cache directory to database directory", new Object[0]);
            }
        } catch (Exception unused) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Failed to move database EventHistory from cache directory to database directory", new Object[0]);
        }
        Intrinsics.checkNotNullExpressionValue(databasePath, "database");
        return databasePath;
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistoryDatabase
    public boolean insert(long hash, long timestampMS) {
        long jInsert;
        boolean z;
        synchronized (this.dbMutex) {
            try {
                try {
                    openDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(COLUMN_HASH, Long.valueOf(hash));
                    contentValues.put("timestamp", Long.valueOf(timestampMS));
                    SQLiteDatabase sQLiteDatabase = this.database;
                    if (sQLiteDatabase == null) {
                        jInsert = -1;
                    } else if (sQLiteDatabase instanceof SQLiteDatabase) {
                        jInsert = SQLiteInstrumentation.insert(sQLiteDatabase, TABLE_NAME, (String) null, contentValues);
                    } else {
                        jInsert = sQLiteDatabase.insert(TABLE_NAME, null, contentValues);
                    }
                    z = jInsert > 0;
                    closeDatabase();
                } catch (Exception e) {
                    Log.warning(CoreConstants.LOG_TAG, LOG_TAG, "Failed to insert rows into the table (%s)", e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage());
                    closeDatabase();
                    return false;
                }
            } catch (Throwable th) {
                closeDatabase();
                throw th;
            }
        }
        return z;
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistoryDatabase
    public EventHistoryResult query(long hash, long from, long to) {
        Cursor cursorRawQuery;
        synchronized (this.dbMutex) {
            try {
                try {
                    openDatabase();
                    String[] strArr = {String.valueOf(hash), String.valueOf(from), String.valueOf(to)};
                    SQLiteDatabase sQLiteDatabase = this.database;
                    if (sQLiteDatabase == null) {
                        cursorRawQuery = null;
                    } else if (sQLiteDatabase instanceof SQLiteDatabase) {
                        cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*) as count, min(timestamp) as oldest, max(timestamp) as newest FROM Events WHERE eventHash = ? AND timestamp >= ? AND timestamp <= ?", strArr);
                    } else {
                        cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) as count, min(timestamp) as oldest, max(timestamp) as newest FROM Events WHERE eventHash = ? AND timestamp >= ? AND timestamp <= ?", strArr);
                    }
                    if (cursorRawQuery == null) {
                        EventHistoryResult eventHistoryResult = new EventHistoryResult(-1, null, null, 6, null);
                        closeDatabase();
                        return eventHistoryResult;
                    }
                    Intrinsics.checkNotNullExpressionValue(cursorRawQuery, "database?.rawQuery(rawQu…sult(EVENT_HISTORY_ERROR)");
                    Cursor cursor = cursorRawQuery;
                    try {
                        cursorRawQuery.moveToFirst();
                        int i = cursorRawQuery.getInt(0);
                        if (i == 0) {
                            EventHistoryResult eventHistoryResult2 = new EventHistoryResult(0, null, null, 6, null);
                            CloseableKt.closeFinally(cursor, (Throwable) null);
                            closeDatabase();
                            return eventHistoryResult2;
                        }
                        EventHistoryResult eventHistoryResult3 = new EventHistoryResult(i, Long.valueOf(cursorRawQuery.getLong(1)), Long.valueOf(cursorRawQuery.getLong(2)));
                        CloseableKt.closeFinally(cursor, (Throwable) null);
                        closeDatabase();
                        return eventHistoryResult3;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(cursor, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    Log.warning(CoreConstants.LOG_TAG, LOG_TAG, "Failed to execute query (%s)", e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage());
                    EventHistoryResult eventHistoryResult4 = new EventHistoryResult(-1, null, null, 6, null);
                    closeDatabase();
                    return eventHistoryResult4;
                }
            } catch (Throwable th3) {
                closeDatabase();
                throw th3;
            }
        }
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistoryDatabase
    public int delete(long hash, long from, long to) {
        int iDelete;
        synchronized (this.dbMutex) {
            try {
                try {
                    openDatabase();
                    String[] strArr = {String.valueOf(hash), String.valueOf(from), String.valueOf(to)};
                    SQLiteDatabase sQLiteDatabase = this.database;
                    if (sQLiteDatabase == null) {
                        iDelete = -1;
                    } else if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                        iDelete = sQLiteDatabase.delete(TABLE_NAME, "eventHash = ? AND timestamp >= ? AND timestamp <= ?", strArr);
                    } else {
                        iDelete = SQLiteInstrumentation.delete(sQLiteDatabase, TABLE_NAME, "eventHash = ? AND timestamp >= ? AND timestamp <= ?", strArr);
                    }
                    Log.trace(CoreConstants.LOG_TAG, LOG_TAG, "Count of rows deleted in table Events are " + iDelete, new Object[0]);
                    closeDatabase();
                } catch (Exception e) {
                    Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Failed to delete table rows (%s)", e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage());
                    closeDatabase();
                    return -1;
                }
            } catch (Throwable th) {
                closeDatabase();
                throw th;
            }
        }
        return iDelete;
    }

    private final void openDatabase() {
        this.database = SQLiteDatabaseHelper.openDatabase(this.databaseFile.getPath(), SQLiteDatabaseHelper.DatabaseOpenMode.READ_WRITE);
    }

    private final void closeDatabase() {
        SQLiteDatabaseHelper.closeDatabase(this.database);
        this.database = null;
    }
}
