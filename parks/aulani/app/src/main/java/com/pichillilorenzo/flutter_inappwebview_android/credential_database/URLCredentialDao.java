package com.pichillilorenzo.flutter_inappwebview_android.credential_database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.pichillilorenzo.flutter_inappwebview_android.types.URLCredential;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3be4532bace7c55c13e5318bfcf038bc87d143fe8a84a129e2905f9840de62f8 */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class URLCredentialDao {
    CredentialDatabaseHelper credentialDatabaseHelper;
    String[] projection = {"_id", "username", "password", URLCredentialContract.FeedEntry.COLUMN_NAME_PROTECTION_SPACE_ID};

    public URLCredentialDao(CredentialDatabaseHelper credentialDatabaseHelper) {
        this.credentialDatabaseHelper = credentialDatabaseHelper;
    }

    public long delete(URLCredential uRLCredential) {
        String[] strArr = {uRLCredential.getId().toString()};
        SQLiteDatabase writableDatabase = this.credentialDatabaseHelper.getWritableDatabase();
        return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.delete(URLCredentialContract.FeedEntry.TABLE_NAME, "_id = ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, URLCredentialContract.FeedEntry.TABLE_NAME, "_id = ?", strArr);
    }

    public URLCredential find(String str, String str2, Long l) {
        String[] strArr = {str, str2, l.toString()};
        SQLiteDatabase readableDatabase = this.credentialDatabaseHelper.getReadableDatabase();
        String[] strArr2 = this.projection;
        Cursor cursorQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.query(URLCredentialContract.FeedEntry.TABLE_NAME, strArr2, "username = ? AND password = ? AND protection_space_id = ?", strArr, null, null, null) : SQLiteInstrumentation.query(readableDatabase, URLCredentialContract.FeedEntry.TABLE_NAME, strArr2, "username = ? AND password = ? AND protection_space_id = ?", strArr, (String) null, (String) null, (String) null);
        URLCredential uRLCredential = cursorQuery.moveToNext() ? new URLCredential(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("username")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("password")), l) : null;
        cursorQuery.close();
        return uRLCredential;
    }

    public List<URLCredential> getAllByProtectionSpaceId(Long l) {
        String[] strArr = {l.toString()};
        SQLiteDatabase readableDatabase = this.credentialDatabaseHelper.getReadableDatabase();
        String[] strArr2 = this.projection;
        Cursor cursorQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.query(URLCredentialContract.FeedEntry.TABLE_NAME, strArr2, "protection_space_id = ?", strArr, null, null, null) : SQLiteInstrumentation.query(readableDatabase, URLCredentialContract.FeedEntry.TABLE_NAME, strArr2, "protection_space_id = ?", strArr, (String) null, (String) null, (String) null);
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(new URLCredential(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("username")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("password")), l));
        }
        cursorQuery.close();
        return arrayList;
    }

    public long insert(URLCredential uRLCredential) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("username", uRLCredential.getUsername());
        contentValues.put("password", uRLCredential.getPassword());
        contentValues.put(URLCredentialContract.FeedEntry.COLUMN_NAME_PROTECTION_SPACE_ID, uRLCredential.getProtectionSpaceId());
        SQLiteDatabase writableDatabase = this.credentialDatabaseHelper.getWritableDatabase();
        return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.insert(URLCredentialContract.FeedEntry.TABLE_NAME, null, contentValues) : SQLiteInstrumentation.insert(writableDatabase, URLCredentialContract.FeedEntry.TABLE_NAME, (String) null, contentValues);
    }

    public long update(URLCredential uRLCredential) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("username", uRLCredential.getUsername());
        contentValues.put("password", uRLCredential.getPassword());
        String[] strArr = {uRLCredential.getProtectionSpaceId().toString()};
        SQLiteDatabase writableDatabase = this.credentialDatabaseHelper.getWritableDatabase();
        return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.update(URLCredentialContract.FeedEntry.TABLE_NAME, contentValues, "protection_space_id = ?", strArr) : SQLiteInstrumentation.update(writableDatabase, URLCredentialContract.FeedEntry.TABLE_NAME, contentValues, "protection_space_id = ?", strArr);
    }
}
