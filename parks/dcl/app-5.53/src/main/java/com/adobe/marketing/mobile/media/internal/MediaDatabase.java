package com.adobe.marketing.mobile.media.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class MediaDatabase {
    private static final String LOG_TAG = "MediaDatabase";
    private static final String MEDIA_TABLE_NAME = "MEDIAHITS";
    private static final String TB_KEY_DATA = "data";
    private static final String TB_KEY_ID = "id";
    private static final String TB_KEY_SESSION_ID = "sessionId";
    private final Object dbMutex;
    private final File dbPath;

    MediaDatabase(String str) {
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("Context is null");
        }
        File databasePath = applicationContext.getDatabasePath(str);
        this.dbPath = databasePath;
        File parentFile = databasePath.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        this.dbMutex = new Object();
        createTableIfNotExist();
    }

    Set<String> getSessionIDs() {
        Cursor cursorQuery;
        HashSet hashSet = new HashSet();
        synchronized (this.dbMutex) {
            SQLiteDatabase sQLiteDatabase = null;
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseOpenDatabase = openDatabase();
                        try {
                            String[] strArr = {"sessionId"};
                            if (sQLiteDatabaseOpenDatabase != null) {
                                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseOpenDatabase, true, MEDIA_TABLE_NAME, strArr, (String) null, (String[]) null, (String) null, (String) null, (String) null, (String) null);
                            } else {
                                cursorQuery = sQLiteDatabaseOpenDatabase.query(true, MEDIA_TABLE_NAME, strArr, null, null, null, null, null, null);
                            }
                            boolean zMoveToFirst = cursorQuery.moveToFirst();
                            if (zMoveToFirst) {
                                do {
                                    ContentValues contentValues = new ContentValues();
                                    DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                                    hashSet.add(contentValues.getAsString("sessionId"));
                                    zMoveToFirst = cursorQuery.moveToNext();
                                } while (zMoveToFirst);
                            }
                            closeDatabase(sQLiteDatabaseOpenDatabase);
                            sQLiteDatabase = zMoveToFirst;
                        } catch (SQLiteException e) {
                            e = e;
                            sQLiteDatabase2 = sQLiteDatabaseOpenDatabase;
                            Log.warning("Media", LOG_TAG, "Error getting session ids from table (%s). Error: (%s)", MEDIA_TABLE_NAME, e.getLocalizedMessage());
                            closeDatabase(sQLiteDatabase2);
                            sQLiteDatabase = sQLiteDatabase2;
                        } catch (Throwable th) {
                            th = th;
                            sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                            closeDatabase(sQLiteDatabase);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return hashSet;
    }

    List<String> getHits(String str) {
        Throwable th;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        synchronized (this.dbMutex) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseOpenDatabase = openDatabase();
                        try {
                            String[] strArr = {TB_KEY_DATA};
                            String[] strArr2 = {str};
                            if (sQLiteDatabaseOpenDatabase != null) {
                                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseOpenDatabase, MEDIA_TABLE_NAME, strArr, "sessionId= ?", strArr2, (String) null, (String) null, "id ASC");
                            } else {
                                cursorQuery = sQLiteDatabaseOpenDatabase.query(MEDIA_TABLE_NAME, strArr, "sessionId= ?", strArr2, null, null, "id ASC");
                            }
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    ContentValues contentValues = new ContentValues();
                                    DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                                    arrayList.add(contentValues.getAsString(TB_KEY_DATA));
                                } while (cursorQuery.moveToNext());
                            }
                            closeDatabase(sQLiteDatabaseOpenDatabase);
                        } catch (SQLiteException e) {
                            sQLiteException = e;
                            sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                            Log.warning("Media", LOG_TAG, "Error getting session ids from table (%s). Error: (%s)", MEDIA_TABLE_NAME, sQLiteException.getLocalizedMessage());
                            closeDatabase(sQLiteDatabase);
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                            closeDatabase(sQLiteDatabase);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                } catch (SQLiteException e2) {
                    sQLiteException = e2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return arrayList;
    }

    boolean persistHit(String str, String str2) {
        boolean z;
        synchronized (this.dbMutex) {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
            try {
                try {
                    sQLiteDatabaseOpenDatabase = openDatabase();
                    SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabaseOpenDatabase.compileStatement("INSERT INTO MEDIAHITS (sessionId,data) VALUES (?, ?)");
                    sQLiteStatementCompileStatement.bindString(1, str);
                    sQLiteStatementCompileStatement.bindString(2, str2);
                    z = sQLiteStatementCompileStatement.executeInsert() >= 0;
                    closeDatabase(sQLiteDatabaseOpenDatabase);
                } catch (SQLiteException e) {
                    Log.warning("Media", LOG_TAG, "Error getting session ids from table (%s). Error: (%s)", MEDIA_TABLE_NAME, e.getLocalizedMessage());
                    closeDatabase(sQLiteDatabaseOpenDatabase);
                    return false;
                }
            } catch (Throwable th) {
                closeDatabase(null);
                throw th;
            }
        }
        return z;
    }

    boolean deleteHits(String str) {
        boolean z;
        int iDelete;
        synchronized (this.dbMutex) {
            z = false;
            SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
            try {
                sQLiteDatabaseOpenDatabase = openDatabase();
                String[] strArr = {str};
                if (sQLiteDatabaseOpenDatabase != null) {
                    iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseOpenDatabase, MEDIA_TABLE_NAME, "sessionId = ?", strArr);
                } else {
                    iDelete = sQLiteDatabaseOpenDatabase.delete(MEDIA_TABLE_NAME, "sessionId = ?", strArr);
                }
                if (iDelete > 0) {
                    z = true;
                }
            } catch (SQLiteException e) {
                Log.warning("Media", LOG_TAG, "Error clearing table (%s). Error: (%s)", MEDIA_TABLE_NAME, e.getLocalizedMessage());
            } finally {
                closeDatabase(null);
            }
        }
        return z;
    }

    boolean deleteAllHits() {
        Throwable th;
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        SQLiteException e;
        boolean z;
        synchronized (this.dbMutex) {
            try {
                try {
                    try {
                        sQLiteDatabaseOpenDatabase = openDatabase();
                        try {
                            if (sQLiteDatabaseOpenDatabase == null) {
                                sQLiteDatabaseOpenDatabase.delete(MEDIA_TABLE_NAME, null, null);
                            } else {
                                SQLiteInstrumentation.delete(sQLiteDatabaseOpenDatabase, MEDIA_TABLE_NAME, (String) null, (String[]) null);
                            }
                            closeDatabase(sQLiteDatabaseOpenDatabase);
                            z = true;
                        } catch (SQLiteException e2) {
                            e = e2;
                            Log.warning("Media", LOG_TAG, "Error clearing table (%s). Error: (%s)", MEDIA_TABLE_NAME, e.getLocalizedMessage());
                            closeDatabase(sQLiteDatabaseOpenDatabase);
                            z = false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeDatabase(null);
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    sQLiteDatabaseOpenDatabase = null;
                    e = e3;
                } catch (Throwable th3) {
                    th = th3;
                    closeDatabase(null);
                    throw th;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return z;
    }

    private boolean createTableIfNotExist() {
        try {
            try {
                SQLiteDatabase sQLiteDatabaseOpenDatabase = openDatabase();
                if (sQLiteDatabaseOpenDatabase == null) {
                    sQLiteDatabaseOpenDatabase.execSQL("CREATE TABLE MEDIAHITS(id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT UNIQUE,sessionId TEXT NOT NULL,data TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseOpenDatabase, "CREATE TABLE MEDIAHITS(id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT UNIQUE,sessionId TEXT NOT NULL,data TEXT)");
                }
                closeDatabase(sQLiteDatabaseOpenDatabase);
                return true;
            } catch (SQLiteException e) {
                Log.warning("Media", LOG_TAG, "createTableIfNotExists - Error in creating/accessing table. Error: (%s)", e.getMessage());
                closeDatabase(null);
                return false;
            }
        } catch (Throwable th) {
            closeDatabase(null);
            throw th;
        }
    }

    private SQLiteDatabase openDatabase() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(this.dbPath.getPath(), null, 268435472);
        Log.trace("Media", LOG_TAG, "openDatabase - Successfully opened the database at path (%s)", this.dbPath.getPath());
        return sQLiteDatabaseOpenDatabase;
    }

    private void closeDatabase(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            Log.debug("Media", LOG_TAG, "closeDatabase - Unable to close database, database passed is null.", new Object[0]);
        } else {
            sQLiteDatabase.close();
            Log.trace("Media", LOG_TAG, "closeDatabase - Successfully closed the database.", new Object[0]);
        }
    }
}
