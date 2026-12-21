package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.braze.models.FeatureFlag;
import com.disney.cruise.disneycruise.db.entities.MusterDrillFlow;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterDrillFlowDao_Impl implements MusterDrillFlowDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<MusterDrillFlow> __insertionAdapterOfMusterDrillFlow;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMusterDrillFlowContent;

    public MusterDrillFlowDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMusterDrillFlow = new EntityInsertionAdapter<MusterDrillFlow>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `MusterDrillFlow` (`id`,`muster_drill_flow`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final MusterDrillFlow entity) {
                statement.bindLong(1, entity.getId());
                if (entity.getCheckInFlow() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getCheckInFlow());
                }
            }
        };
        this.__preparedStmtOfDeleteMusterDrillFlowContent = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao_Impl.2
            public String createQuery() {
                return "DELETE FROM MusterDrillFlow";
            }
        };
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao
    public void insertMusterDrillContent(final MusterDrillFlow musterDrillContent) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMusterDrillFlow.insert(musterDrillContent);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao
    public void deleteMusterDrillFlowContent() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteMusterDrillFlowContent.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteMusterDrillFlowContent.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteMusterDrillFlowContent.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao
    public MusterDrillFlow getMusterDrillFlowContent() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MusterDrillFlow", 0);
        this.__db.assertNotSuspendingTransaction();
        MusterDrillFlow musterDrillFlow = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, FeatureFlag.ID);
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "muster_drill_flow");
            if (cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(columnIndexOrThrow);
                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                    string = cursorQuery.getString(columnIndexOrThrow2);
                }
                musterDrillFlow = new MusterDrillFlow(i, string);
            }
            return musterDrillFlow;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
