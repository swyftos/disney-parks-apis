package com.disney.wdpro.mblecore.data.storage;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class TokenDao_Impl implements TokenDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<MbleTokenEntity> __deletionAdapterOfMbleTokenEntity;
    private final EntityInsertionAdapter<MbleTokenEntity> __insertionAdapterOfMbleTokenEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<MbleTokenEntity> __updateAdapterOfMbleTokenEntity;

    public TokenDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMbleTokenEntity = new EntityInsertionAdapter<MbleTokenEntity>(__db) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `MbleTokenEntity` (`token_id`,`is_used`,`expirationTTL`,`dropTTL`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, MbleTokenEntity mbleTokenEntity) {
                if (mbleTokenEntity.getToken() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, mbleTokenEntity.getToken());
                }
                supportSQLiteStatement.bindLong(2, mbleTokenEntity.getIsUsed() ? 1L : 0L);
                supportSQLiteStatement.bindLong(3, mbleTokenEntity.getExpirationTTL());
                supportSQLiteStatement.bindLong(4, mbleTokenEntity.getDropTTL());
            }
        };
        this.__deletionAdapterOfMbleTokenEntity = new EntityDeletionOrUpdateAdapter<MbleTokenEntity>(__db) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `MbleTokenEntity` WHERE `token_id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, MbleTokenEntity value) {
                if (value.getToken() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getToken());
                }
            }
        };
        this.__updateAdapterOfMbleTokenEntity = new EntityDeletionOrUpdateAdapter<MbleTokenEntity>(__db) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `MbleTokenEntity` SET `token_id` = ?,`is_used` = ?,`expirationTTL` = ?,`dropTTL` = ? WHERE `token_id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, MbleTokenEntity mbleTokenEntity) {
                if (mbleTokenEntity.getToken() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, mbleTokenEntity.getToken());
                }
                supportSQLiteStatement.bindLong(2, mbleTokenEntity.getIsUsed() ? 1L : 0L);
                supportSQLiteStatement.bindLong(3, mbleTokenEntity.getExpirationTTL());
                supportSQLiteStatement.bindLong(4, mbleTokenEntity.getDropTTL());
                if (mbleTokenEntity.getToken() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, mbleTokenEntity.getToken());
                }
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM MbleTokenEntity";
            }
        };
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void insertAll(final List<MbleTokenEntity> mbleTokenList) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMbleTokenEntity.insert(mbleTokenList);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void deleteOne(final MbleTokenEntity mbleTokenEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfMbleTokenEntity.handle(mbleTokenEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void update(final MbleTokenEntity mbleTokenEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfMbleTokenEntity.handle(mbleTokenEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void updateAll(final List<MbleTokenEntity> mbleTokenEntityList) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfMbleTokenEntity.handleMultiple(mbleTokenEntityList);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public List<MbleTokenEntity> getAll() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MbleTokenEntity", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "token_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_used");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expirationTTL");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dropTTL");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new MbleTokenEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.getInt(columnIndexOrThrow2) != 0, cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public List<MbleTokenEntity> loadAllUnusedIds() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MbleTokenEntity WHERE is_used = 0", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "token_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_used");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expirationTTL");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dropTTL");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new MbleTokenEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.getInt(columnIndexOrThrow2) != 0, cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
