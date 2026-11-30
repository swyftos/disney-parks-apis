package com.google.android.exoplayer2.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.util.Util;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public final class VersionTable {
    private static final String COLUMN_FEATURE = "feature";
    private static final String COLUMN_INSTANCE_UID = "instance_uid";
    private static final String COLUMN_VERSION = "version";
    public static final int FEATURE_CACHE_CONTENT_METADATA = 1;
    public static final int FEATURE_CACHE_FILE_METADATA = 2;
    public static final int FEATURE_EXTERNAL = 1000;
    public static final int FEATURE_OFFLINE = 0;
    private static final String PRIMARY_KEY = "PRIMARY KEY (feature, instance_uid)";
    private static final String SQL_CREATE_TABLE_IF_NOT_EXISTS = "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))";
    private static final String TABLE_NAME = "ExoPlayerVersions";
    public static final int VERSION_UNSET = -1;
    private static final String WHERE_FEATURE_AND_INSTANCE_UID_EQUALS = "feature = ? AND instance_uid = ?";

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.database");
    }

    private VersionTable() {
    }

    public static void setVersion(SQLiteDatabase sQLiteDatabase, int i, String str, int i2) throws DatabaseIOException {
        try {
            if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                sQLiteDatabase.execSQL(SQL_CREATE_TABLE_IF_NOT_EXISTS);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, SQL_CREATE_TABLE_IF_NOT_EXISTS);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i));
            contentValues.put(COLUMN_INSTANCE_UID, str);
            contentValues.put(COLUMN_VERSION, Integer.valueOf(i2));
            if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                sQLiteDatabase.replaceOrThrow(TABLE_NAME, null, contentValues);
            } else {
                SQLiteInstrumentation.replaceOrThrow(sQLiteDatabase, TABLE_NAME, (String) null, contentValues);
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public static void removeVersion(SQLiteDatabase sQLiteDatabase, int i, String str) throws DatabaseIOException {
        try {
            if (Util.tableExists(sQLiteDatabase, TABLE_NAME)) {
                String[] strArrFeatureAndInstanceUidArguments = featureAndInstanceUidArguments(i, str);
                if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                    sQLiteDatabase.delete(TABLE_NAME, WHERE_FEATURE_AND_INSTANCE_UID_EQUALS, strArrFeatureAndInstanceUidArguments);
                } else {
                    SQLiteInstrumentation.delete(sQLiteDatabase, TABLE_NAME, WHERE_FEATURE_AND_INSTANCE_UID_EQUALS, strArrFeatureAndInstanceUidArguments);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public static int getVersion(SQLiteDatabase sQLiteDatabase, int i, String str) throws DatabaseIOException {
        Cursor cursorQuery;
        try {
            if (!Util.tableExists(sQLiteDatabase, TABLE_NAME)) {
                return -1;
            }
            String[] strArr = {COLUMN_VERSION};
            String[] strArrFeatureAndInstanceUidArguments = featureAndInstanceUidArguments(i, str);
            if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabase.query(TABLE_NAME, strArr, WHERE_FEATURE_AND_INSTANCE_UID_EQUALS, strArrFeatureAndInstanceUidArguments, null, null, null);
            } else {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, TABLE_NAME, strArr, WHERE_FEATURE_AND_INSTANCE_UID_EQUALS, strArrFeatureAndInstanceUidArguments, (String) null, (String) null, (String) null);
            }
            try {
                if (cursorQuery.getCount() == 0) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return -1;
                }
                cursorQuery.moveToNext();
                int i2 = cursorQuery.getInt(0);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return i2;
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
            throw new DatabaseIOException(e);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    private static String[] featureAndInstanceUidArguments(int i, String str) {
        return new String[]{Integer.toString(i), str};
    }
}
