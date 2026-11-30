package com.adobe.marketing.mobile.services;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import com.adobe.marketing.mobile.internal.util.DatabaseProcessing;
import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.internal.util.SQLiteDatabaseHelper;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class SQLiteDataQueue implements DataQueue {
    private static final String TABLE_NAME = "TB_AEP_DATA_ENTITY";
    private static final String TB_KEY_DATA = "data";
    private static final String TB_KEY_TIMESTAMP = "timestamp";
    private static final String TB_KEY_UNIQUE_IDENTIFIER = "uniqueIdentifier";
    private final String LOG_PREFIX;
    private final String databasePath;
    private boolean isClose = false;
    private final Object dbMutex = new Object();

    SQLiteDataQueue(String str, String str2) {
        this.LOG_PREFIX = "SQLiteDataQueue-" + str;
        this.databasePath = str2;
        createTableIfNotExists();
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public boolean add(DataEntity dataEntity) {
        if (dataEntity == null) {
            Log.debug(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "add - Returning false, DataEntity is null.", new Object[0]);
            return false;
        }
        synchronized (this.dbMutex) {
            if (this.isClose) {
                Log.debug(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "add - Returning false, DataQueue is closed.", new Object[0]);
                return false;
            }
            boolean zTryAddEntity = tryAddEntity(dataEntity);
            if (!zTryAddEntity) {
                resetDatabase();
                zTryAddEntity = tryAddEntity(dataEntity);
            }
            return zTryAddEntity;
        }
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public List<DataEntity> peek(final int i) {
        if (i <= 0) {
            Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "peek n - Returning null, n <= 0.", new Object[0]);
            return null;
        }
        final ArrayList<ContentValues> arrayList = new ArrayList();
        synchronized (this.dbMutex) {
            if (this.isClose) {
                Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "peek n - Returning null, DataQueue is closed.", new Object[0]);
                return null;
            }
            SQLiteDatabaseHelper.process(this.databasePath, SQLiteDatabaseHelper.DatabaseOpenMode.READ_ONLY, new DatabaseProcessing() { // from class: com.adobe.marketing.mobile.services.SQLiteDataQueue$$ExternalSyntheticLambda1
                @Override // com.adobe.marketing.mobile.internal.util.DatabaseProcessing
                public final boolean execute(SQLiteDatabase sQLiteDatabase) {
                    return this.f$0.m153x14b6d7c6(i, arrayList, sQLiteDatabase);
                }
            });
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (ContentValues contentValues : arrayList) {
                arrayList2.add(new DataEntity(contentValues.getAsString(TB_KEY_UNIQUE_IDENTIFIER), new Date(contentValues.getAsLong("timestamp").longValue()), contentValues.getAsString("data")));
            }
            Log.trace(ServiceConstants.LOG_TAG, this.LOG_PREFIX, String.format("peek n - Successfully returned %d DataEntities", Integer.valueOf(arrayList2.size())), new Object[0]);
            return arrayList2;
        }
    }

    /* JADX INFO: renamed from: lambda$peek$0$com-adobe-marketing-mobile-services-SQLiteDataQueue, reason: not valid java name */
    /* synthetic */ boolean m153x14b6d7c6(int i, List list, SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            String[] strArr = {"timestamp", TB_KEY_UNIQUE_IDENTIFIER, "data"};
            String strValueOf = String.valueOf(i);
            if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabase.query(TABLE_NAME, strArr, null, null, null, null, "id ASC", strValueOf);
            } else {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, TABLE_NAME, strArr, (String) null, (String[]) null, (String) null, (String) null, "id ASC", strValueOf);
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                        list.add(contentValues);
                    } while (cursorQuery.moveToNext());
                }
                Log.trace(ServiceConstants.LOG_TAG, this.LOG_PREFIX, String.format("query - Successfully read %d rows from table.", Integer.valueOf(list.size())), new Object[0]);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return true;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (SQLiteException e) {
            Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, String.format("query - Error in querying database table. Error: (%s)", e.getLocalizedMessage()), new Object[0]);
            return false;
        }
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public DataEntity peek() {
        List<DataEntity> listPeek = peek(1);
        if (listPeek == null) {
            Log.debug(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "peek - Unable to fetch DataEntity, returning null", new Object[0]);
            return null;
        }
        if (listPeek.isEmpty()) {
            Log.debug(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "peek - 0 DataEntities fetch, returning null", new Object[0]);
            return null;
        }
        Log.trace(ServiceConstants.LOG_TAG, this.LOG_PREFIX, String.format("peek - Successfully returned DataEntity (%s)", listPeek.get(0).toString()), new Object[0]);
        return listPeek.get(0);
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public boolean remove(final int i) {
        if (i <= 0) {
            Log.debug(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "remove n - Returning false, n <= 0", new Object[0]);
            return false;
        }
        synchronized (this.dbMutex) {
            if (this.isClose) {
                Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "remove n - Returning false, DataQueue is closed", new Object[0]);
                return false;
            }
            boolean zProcess = SQLiteDatabaseHelper.process(this.databasePath, SQLiteDatabaseHelper.DatabaseOpenMode.READ_WRITE, new DatabaseProcessing() { // from class: com.adobe.marketing.mobile.services.SQLiteDataQueue$$ExternalSyntheticLambda2
                @Override // com.adobe.marketing.mobile.internal.util.DatabaseProcessing
                public final boolean execute(SQLiteDatabase sQLiteDatabase) {
                    return this.f$0.m154x300eac70(i, sQLiteDatabase);
                }
            });
            if (!zProcess) {
                resetDatabase();
            }
            return zProcess;
        }
    }

    /* JADX INFO: renamed from: lambda$remove$1$com-adobe-marketing-mobile-services-SQLiteDataQueue, reason: not valid java name */
    /* synthetic */ boolean m154x300eac70(int i, SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("DELETE FROM TB_AEP_DATA_ENTITY WHERE id in (SELECT id from TB_AEP_DATA_ENTITY order by id ASC limit " + i + ')');
            try {
                int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete();
                Log.trace(ServiceConstants.LOG_TAG, this.LOG_PREFIX, String.format("remove n - Removed %d DataEntities", Integer.valueOf(iExecuteUpdateDelete)), new Object[0]);
                boolean z = iExecuteUpdateDelete > -1;
                if (sQLiteStatementCompileStatement != null) {
                    sQLiteStatementCompileStatement.close();
                }
                return z;
            } catch (Throwable th) {
                if (sQLiteStatementCompileStatement != null) {
                    try {
                        sQLiteStatementCompileStatement.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteException e) {
            Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, String.format("removeRows - Error in deleting rows from table. Returning 0. Error: (%s)", e.getMessage()), new Object[0]);
            return false;
        }
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public boolean remove() {
        return remove(1);
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public boolean clear() {
        synchronized (this.dbMutex) {
            if (this.isClose) {
                Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "clear - Returning false, DataQueue is closed", new Object[0]);
                return false;
            }
            boolean zClearTable = SQLiteDatabaseHelper.clearTable(this.databasePath, TABLE_NAME);
            Log.trace(ServiceConstants.LOG_TAG, this.LOG_PREFIX, String.format("clear - %s in clearing table", zClearTable ? "Successful" : "Failed"), new Object[0]);
            if (!zClearTable) {
                resetDatabase();
            }
            return true;
        }
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public int count() {
        synchronized (this.dbMutex) {
            if (this.isClose) {
                Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "count - Returning 0, DataQueue is closed", new Object[0]);
                return 0;
            }
            return SQLiteDatabaseHelper.getTableSize(this.databasePath, TABLE_NAME);
        }
    }

    @Override // com.adobe.marketing.mobile.services.DataQueue
    public void close() {
        synchronized (this.dbMutex) {
            this.isClose = true;
        }
    }

    private void createTableIfNotExists() {
        synchronized (this.dbMutex) {
            if (SQLiteDatabaseHelper.createTableIfNotExist(this.databasePath, "CREATE TABLE IF NOT EXISTS TB_AEP_DATA_ENTITY (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT UNIQUE, uniqueIdentifier TEXT NOT NULL UNIQUE, timestamp INTEGER NOT NULL, data TEXT);")) {
                Log.trace(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "createTableIfNotExists - Successfully created/already existed table.", new Object[0]);
            } else {
                Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "createTableIfNotExists - Error creating/accessing table.", new Object[0]);
            }
        }
    }

    private boolean tryAddEntity(final DataEntity dataEntity) {
        return SQLiteDatabaseHelper.process(this.databasePath, SQLiteDatabaseHelper.DatabaseOpenMode.READ_WRITE, new DatabaseProcessing() { // from class: com.adobe.marketing.mobile.services.SQLiteDataQueue$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.internal.util.DatabaseProcessing
            public final boolean execute(SQLiteDatabase sQLiteDatabase) {
                return this.f$0.m155xd6a29256(dataEntity, sQLiteDatabase);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$tryAddEntity$2$com-adobe-marketing-mobile-services-SQLiteDataQueue, reason: not valid java name */
    /* synthetic */ boolean m155xd6a29256(DataEntity dataEntity, SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("INSERT INTO TB_AEP_DATA_ENTITY (uniqueIdentifier, timestamp, data) VALUES (?, ?, ?)");
            try {
                sQLiteStatementCompileStatement.bindString(1, dataEntity.getUniqueIdentifier());
                sQLiteStatementCompileStatement.bindLong(2, dataEntity.getTimestamp().getTime());
                sQLiteStatementCompileStatement.bindString(3, dataEntity.getData() != null ? dataEntity.getData() : "");
                boolean z = sQLiteStatementCompileStatement.executeInsert() >= 0;
                if (sQLiteStatementCompileStatement != null) {
                    sQLiteStatementCompileStatement.close();
                }
                return z;
            } catch (Throwable th) {
                if (sQLiteStatementCompileStatement != null) {
                    try {
                        sQLiteStatementCompileStatement.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            Log.debug(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "add - Returning false: " + e.getLocalizedMessage(), new Object[0]);
            return false;
        }
    }

    private void resetDatabase() {
        Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "resetDatabase - Resetting database (%s) as it is corrupted", this.databasePath);
        try {
            FileUtils.deleteFile(new File(this.databasePath), false);
            createTableIfNotExists();
        } catch (Exception unused) {
            Log.warning(ServiceConstants.LOG_TAG, this.LOG_PREFIX, "resetDatabase - Error resetting database (%s)  ", this.databasePath);
        }
    }
}
