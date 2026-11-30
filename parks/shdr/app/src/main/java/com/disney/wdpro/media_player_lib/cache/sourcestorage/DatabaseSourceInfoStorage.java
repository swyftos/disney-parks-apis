package com.disney.wdpro.media_player_lib.cache.sourcestorage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.disney.wdpro.media_player_lib.cache.http.Preconditions;
import com.disney.wdpro.media_player_lib.cache.http.SourceInfo;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {
    private static final String[] ALL_COLUMNS = {"_id", "url", SessionDescription.ATTR_LENGTH, "mime"};

    DatabaseSourceInfoStorage(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        Preconditions.checkNotNull(context);
    }

    private ContentValues convert(SourceInfo sourceInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", sourceInfo.url);
        contentValues.put(SessionDescription.ATTR_LENGTH, Long.valueOf(sourceInfo.length));
        contentValues.put("mime", sourceInfo.mime);
        return contentValues;
    }

    private SourceInfo convert(Cursor cursor) {
        return new SourceInfo(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(SessionDescription.ATTR_LENGTH)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    @Override // com.disney.wdpro.media_player_lib.cache.sourcestorage.SourceInfoStorage
    public SourceInfo get(String str) {
        SourceInfo sourceInfoConvert;
        Preconditions.checkNotNull(str);
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = ALL_COLUMNS;
        String[] strArr2 = {str};
        Cursor cursorQuery = readableDatabase == null ? readableDatabase.query("SourceInfo", strArr, "url=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "SourceInfo", strArr, "url=?", strArr2, null, null, null);
        if (cursorQuery != null) {
            try {
                sourceInfoConvert = !cursorQuery.moveToFirst() ? null : convert(cursorQuery);
            } catch (Throwable th) {
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return sourceInfoConvert;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Preconditions.checkNotNull(sQLiteDatabase);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.disney.wdpro.media_player_lib.cache.sourcestorage.SourceInfoStorage
    public void put(String str, SourceInfo sourceInfo) {
        Preconditions.checkAllNotNull(str, sourceInfo);
        boolean z = get(str) != null;
        ContentValues contentValuesConvert = convert(sourceInfo);
        if (!z) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                writableDatabase.insert("SourceInfo", null, contentValuesConvert);
                return;
            } else {
                NBSSQLiteInstrumentation.insert(writableDatabase, "SourceInfo", null, contentValuesConvert);
                return;
            }
        }
        SQLiteDatabase writableDatabase2 = getWritableDatabase();
        String[] strArr = {str};
        if (writableDatabase2 == null) {
            writableDatabase2.update("SourceInfo", contentValuesConvert, "url=?", strArr);
        } else {
            NBSSQLiteInstrumentation.update(writableDatabase2, "SourceInfo", contentValuesConvert, "url=?", strArr);
        }
    }
}
