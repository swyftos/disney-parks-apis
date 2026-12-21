package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.braze.models.FeatureFlag;
import com.disney.cruise.disneycruise.db.entities.MusterDrill;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterDrillContentDao_Impl implements MusterDrillContentDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<MusterDrill> __insertionAdapterOfMusterDrill;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMusterDrillContent;

    public MusterDrillContentDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMusterDrill = new EntityInsertionAdapter<MusterDrill>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `MusterDrill` (`id`,`station_code`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final MusterDrill entity) {
                statement.bindLong(1, entity.getId());
                if (entity.getStationCode() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getStationCode());
                }
            }
        };
        this.__preparedStmtOfDeleteMusterDrillContent = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao_Impl.2
            public String createQuery() {
                return "DELETE FROM MusterDrill";
            }
        };
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao
    public Object insertMusterDrillContent(final MusterDrill musterDrillContent, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                MusterDrillContentDao_Impl.this.__db.beginTransaction();
                try {
                    MusterDrillContentDao_Impl.this.__insertionAdapterOfMusterDrill.insert(musterDrillContent);
                    MusterDrillContentDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    MusterDrillContentDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao
    public Object deleteMusterDrillContent(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = MusterDrillContentDao_Impl.this.__preparedStmtOfDeleteMusterDrillContent.acquire();
                try {
                    MusterDrillContentDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        MusterDrillContentDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        MusterDrillContentDao_Impl.this.__db.endTransaction();
                        MusterDrillContentDao_Impl.this.__preparedStmtOfDeleteMusterDrillContent.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        MusterDrillContentDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    MusterDrillContentDao_Impl.this.__preparedStmtOfDeleteMusterDrillContent.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao
    public Object getMusterDrillContent(final Continuation<? super MusterDrill> $completion) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MusterDrill", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<MusterDrill>() { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public MusterDrill call() throws Exception {
                MusterDrill musterDrill = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(MusterDrillContentDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, FeatureFlag.ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "station_code");
                    if (cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(columnIndexOrThrow);
                        if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        musterDrill = new MusterDrill(i, string);
                    }
                    return musterDrill;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
