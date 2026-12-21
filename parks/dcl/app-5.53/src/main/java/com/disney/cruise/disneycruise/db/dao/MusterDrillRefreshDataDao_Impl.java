package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.braze.models.FeatureFlag;
import com.disney.cruise.disneycruise.db.entities.RefreshData;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterDrillRefreshDataDao_Impl implements MusterDrillRefreshDataDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<RefreshData> __insertionAdapterOfRefreshData;

    public MusterDrillRefreshDataDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfRefreshData = new EntityInsertionAdapter<RefreshData>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `RefreshData` (`id`,`refresh`,`refreshDashboard`) VALUES (?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement supportSQLiteStatement, RefreshData refreshData) {
                supportSQLiteStatement.bindLong(1, refreshData.getId());
                Integer numValueOf = refreshData.getRefreshLanding() == null ? null : Integer.valueOf(refreshData.getRefreshLanding().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindLong(2, numValueOf.intValue());
                }
                Integer numValueOf2 = refreshData.getRefreshDashboard() != null ? Integer.valueOf(refreshData.getRefreshDashboard().booleanValue() ? 1 : 0) : null;
                if (numValueOf2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindLong(3, numValueOf2.intValue());
                }
            }
        };
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao
    public Object insertRefreshData(final RefreshData musterDrillContent, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao_Impl.2
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                MusterDrillRefreshDataDao_Impl.this.__db.beginTransaction();
                try {
                    MusterDrillRefreshDataDao_Impl.this.__insertionAdapterOfRefreshData.insert(musterDrillContent);
                    MusterDrillRefreshDataDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    MusterDrillRefreshDataDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao
    public Object getRefreshData(final Continuation<? super RefreshData> $completion) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM RefreshData", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<RefreshData>() { // from class: com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao_Impl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public RefreshData call() throws Exception {
                Boolean boolValueOf;
                RefreshData refreshData = null;
                Boolean boolValueOf2 = null;
                Cursor cursorQuery = DBUtil.query(MusterDrillRefreshDataDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, FeatureFlag.ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "refresh");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "refreshDashboard");
                    if (cursorQuery.moveToFirst()) {
                        RefreshData refreshData2 = new RefreshData();
                        refreshData2.setId(cursorQuery.getInt(columnIndexOrThrow));
                        Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow2) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow2));
                        if (numValueOf == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        refreshData2.setRefreshLanding(boolValueOf);
                        Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow3));
                        if (numValueOf2 != null) {
                            boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                        }
                        refreshData2.setRefreshDashboard(boolValueOf2);
                        refreshData = refreshData2;
                    }
                    return refreshData;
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
