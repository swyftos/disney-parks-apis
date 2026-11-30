package com.venuenext.vncoredata.data.storage.database;

import android.database.Cursor;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import androidx.room.v0;
import java.util.ArrayList;
import java.util.List;
import k9.g;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class KeyValueDao_Impl implements KeyValueDao {
    private final f0 __db;
    private final i __deletionAdapterOfKeyValue;
    private final k __insertionAdapterOfKeyValue;
    private final v0 __preparedStmtOfDeleteAllEncrypted;

    public KeyValueDao_Impl(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfKeyValue = new k<KeyValue>(f0Var) { // from class: com.venuenext.vncoredata.data.storage.database.KeyValueDao_Impl.1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `KeyValue`(`key`,`value`,`encrypted`,`encryption_data`) VALUES (?,?,?,?)";
            }

            public void bind(g gVar, KeyValue keyValue) {
                if (keyValue.getKey() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, keyValue.getKey());
                }
                if (keyValue.getValue() == null) {
                    gVar.p(2);
                } else {
                    gVar.L(2, keyValue.getValue());
                }
                gVar.d(3, keyValue.isEncrypted() ? 1L : 0L);
                if (keyValue.getEncryptionData() == null) {
                    gVar.p(4);
                } else {
                    gVar.L(4, keyValue.getEncryptionData());
                }
            }
        };
        this.__deletionAdapterOfKeyValue = new i<KeyValue>(f0Var) { // from class: com.venuenext.vncoredata.data.storage.database.KeyValueDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `KeyValue` WHERE `key` = ?";
            }

            public void bind(g gVar, KeyValue keyValue) {
                if (keyValue.getKey() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, keyValue.getKey());
                }
            }
        };
        this.__preparedStmtOfDeleteAllEncrypted = new v0(f0Var) { // from class: com.venuenext.vncoredata.data.storage.database.KeyValueDao_Impl.3
            public String createQuery() {
                return "DELETE FROM KeyValue WHERE `encrypted` = 1";
            }
        };
    }

    @Override // com.venuenext.vncoredata.data.storage.database.KeyValueDao
    public void delete(KeyValue keyValue) {
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfKeyValue.handle(keyValue);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.venuenext.vncoredata.data.storage.database.KeyValueDao
    public void deleteAllEncrypted() {
        g gVarAcquire = this.__preparedStmtOfDeleteAllEncrypted.acquire();
        this.__db.beginTransaction();
        try {
            gVarAcquire.r();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllEncrypted.release(gVarAcquire);
        }
    }

    @Override // com.venuenext.vncoredata.data.storage.database.KeyValueDao
    public List<KeyValue> getAll() {
        r0 r0VarF = r0.f("SELECT * FROM KeyValue", 0);
        Cursor cursorQuery = this.__db.query(r0VarF);
        try {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("key");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("value");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("encrypted");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("encryption_data");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new KeyValue(cursorQuery.getString(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3) != 0, cursorQuery.getString(columnIndexOrThrow4)));
            }
            cursorQuery.close();
            r0VarF.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            r0VarF.release();
            throw th;
        }
    }

    @Override // com.venuenext.vncoredata.data.storage.database.KeyValueDao
    public KeyValue getValue(String str) {
        KeyValue keyValue;
        boolean z = true;
        r0 r0VarF = r0.f("SELECT * FROM KeyValue WHERE `key` is (?)", 1);
        if (str == null) {
            r0VarF.p(1);
        } else {
            r0VarF.L(1, str);
        }
        Cursor cursorQuery = this.__db.query(r0VarF);
        try {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("key");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("value");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("encrypted");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("encryption_data");
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(columnIndexOrThrow);
                String string2 = cursorQuery.getString(columnIndexOrThrow2);
                if (cursorQuery.getInt(columnIndexOrThrow3) == 0) {
                    z = false;
                }
                keyValue = new KeyValue(string, string2, z, cursorQuery.getString(columnIndexOrThrow4));
            } else {
                keyValue = null;
            }
            return keyValue;
        } finally {
            cursorQuery.close();
            r0VarF.release();
        }
    }

    @Override // com.venuenext.vncoredata.data.storage.database.KeyValueDao
    public void insert(KeyValue keyValue) {
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfKeyValue.insert(keyValue);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
