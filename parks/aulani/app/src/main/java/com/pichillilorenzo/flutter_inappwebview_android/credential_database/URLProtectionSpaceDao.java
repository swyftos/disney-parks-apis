package com.pichillilorenzo.flutter_inappwebview_android.credential_database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.pichillilorenzo.flutter_inappwebview_android.types.URLProtectionSpace;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3be4532bace7c55c13e5318bfcf038bc87d143fe8a84a129e2905f9840de62f8 */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class URLProtectionSpaceDao {
    CredentialDatabaseHelper credentialDatabaseHelper;
    String[] projection = {"_id", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_REALM, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT};

    public URLProtectionSpaceDao(CredentialDatabaseHelper credentialDatabaseHelper) {
        this.credentialDatabaseHelper = credentialDatabaseHelper;
    }

    public long delete(URLProtectionSpace uRLProtectionSpace) {
        String[] strArr = {uRLProtectionSpace.getId().toString()};
        SQLiteDatabase writableDatabase = this.credentialDatabaseHelper.getWritableDatabase();
        return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.delete(URLProtectionSpaceContract.FeedEntry.TABLE_NAME, "_id = ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, URLProtectionSpaceContract.FeedEntry.TABLE_NAME, "_id = ?", strArr);
    }

    public URLProtectionSpace find(String str, String str2, String str3, Integer num) {
        SQLiteDatabase readableDatabase = this.credentialDatabaseHelper.getReadableDatabase();
        String[] strArr = {str, str2, str3, num.toString()};
        String[] strArr2 = this.projection;
        Cursor cursorQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.query(URLProtectionSpaceContract.FeedEntry.TABLE_NAME, strArr2, "host = ? AND protocol = ? AND realm = ? AND port = ?", strArr, null, null, null) : SQLiteInstrumentation.query(readableDatabase, URLProtectionSpaceContract.FeedEntry.TABLE_NAME, strArr2, "host = ? AND protocol = ? AND realm = ? AND port = ?", strArr, (String) null, (String) null, (String) null);
        URLProtectionSpace uRLProtectionSpace = cursorQuery.moveToNext() ? new URLProtectionSpace(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST)), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL)), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_REALM)), cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT))) : null;
        cursorQuery.close();
        return uRLProtectionSpace;
    }

    public List<URLProtectionSpace> getAll() {
        SQLiteDatabase readableDatabase = this.credentialDatabaseHelper.getReadableDatabase();
        String[] strArr = this.projection;
        Cursor cursorQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.query(URLProtectionSpaceContract.FeedEntry.TABLE_NAME, strArr, null, null, null, null, null) : SQLiteInstrumentation.query(readableDatabase, URLProtectionSpaceContract.FeedEntry.TABLE_NAME, strArr, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(new URLProtectionSpace(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST)), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL)), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_REALM)), cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT))));
        }
        cursorQuery.close();
        return arrayList;
    }

    public long insert(URLProtectionSpace uRLProtectionSpace) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, uRLProtectionSpace.getHost());
        contentValues.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, uRLProtectionSpace.getProtocol());
        contentValues.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_REALM, uRLProtectionSpace.getRealm());
        contentValues.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, Integer.valueOf(uRLProtectionSpace.getPort()));
        SQLiteDatabase writableDatabase = this.credentialDatabaseHelper.getWritableDatabase();
        return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.insert(URLProtectionSpaceContract.FeedEntry.TABLE_NAME, null, contentValues) : SQLiteInstrumentation.insert(writableDatabase, URLProtectionSpaceContract.FeedEntry.TABLE_NAME, (String) null, contentValues);
    }
}
