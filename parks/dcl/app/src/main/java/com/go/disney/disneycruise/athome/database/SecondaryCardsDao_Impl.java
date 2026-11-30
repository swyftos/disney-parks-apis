package com.go.disney.disneycruise.athome.database;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SecondaryCardsDao_Impl implements SecondaryCardsDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<SecondaryCardEntity> __insertionAdapterOfSecondaryCardEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteConfirmationNumber;

    public SecondaryCardsDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfSecondaryCardEntity = new EntityInsertionAdapter<SecondaryCardEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.SecondaryCardsDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `secondary_cards_ack_status` (`id`,`stateroomConfirmationNumber`,`cardType`) VALUES (nullif(?, 0),?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final SecondaryCardEntity entity) {
                statement.bindLong(1, entity.getId());
                statement.bindString(2, entity.getStateroomConfirmationNumber());
                statement.bindLong(3, entity.getCardType());
            }
        };
        this.__preparedStmtOfDeleteConfirmationNumber = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.athome.database.SecondaryCardsDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM secondary_cards_ack_status where stateroomConfirmationNumber = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.athome.database.SecondaryCardsDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM secondary_cards_ack_status";
            }
        };
    }

    @Override // com.go.disney.disneycruise.athome.database.SecondaryCardsDao
    public void putCard(final SecondaryCardEntity card) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfSecondaryCardEntity.insert(card);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.athome.database.SecondaryCardsDao
    public void deleteConfirmationNumber(final String stateroomConfirmationNumber) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteConfirmationNumber.acquire();
        supportSQLiteStatementAcquire.bindString(1, stateroomConfirmationNumber);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteConfirmationNumber.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteConfirmationNumber.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.athome.database.SecondaryCardsDao
    public void deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteAll.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.athome.database.SecondaryCardsDao
    public List<Integer> getCardsListByID(final String confirmationID) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT cardType FROM secondary_cards_ack_status where stateroomConfirmationNumber = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, confirmationID);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0)));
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
