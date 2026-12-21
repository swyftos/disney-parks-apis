package com.go.disney.disneycruise.athome.database.reservations.daos;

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
import com.go.disney.disneycruise.athome.database.reservations.Converters;
import com.go.disney.disneycruise.athome.database.reservations.entities.PastVoyageItemEntity;
import com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PastVoyageItemDao_Impl implements PastVoyageItemDao {
    private final Converters __converters = new Converters();
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<PastVoyageItemEntity> __insertionAdapterOfPastVoyageItemEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAllPastVoyageItemEntities;

    public PastVoyageItemDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfPastVoyageItemEntity = new EntityInsertionAdapter<PastVoyageItemEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `pastVoyages` (`id`,`confirmation_number`,`start_date`,`end_date`,`stateroom`,`ship`,`selected`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement supportSQLiteStatement, PastVoyageItemEntity pastVoyageItemEntity) {
                supportSQLiteStatement.bindLong(1, pastVoyageItemEntity.getId());
                if (pastVoyageItemEntity.getConfirmationNumber() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, pastVoyageItemEntity.getConfirmationNumber());
                }
                if (pastVoyageItemEntity.getStartDate() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, pastVoyageItemEntity.getStartDate());
                }
                if (pastVoyageItemEntity.getEndDate() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, pastVoyageItemEntity.getEndDate());
                }
                if (pastVoyageItemEntity.getStateroom() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, pastVoyageItemEntity.getStateroom());
                }
                String strFromResShip = PastVoyageItemDao_Impl.this.__converters.fromResShip(pastVoyageItemEntity.getShip());
                if (strFromResShip == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, strFromResShip);
                }
                supportSQLiteStatement.bindLong(7, pastVoyageItemEntity.getSelected() ? 1L : 0L);
            }
        };
        this.__preparedStmtOfDeleteAllPastVoyageItemEntities = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao_Impl.2
            public String createQuery() {
                return "DELETE FROM pastVoyages";
            }
        };
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao
    public Object addPastVoyageItemEntities(final List<PastVoyageItemEntity> pastVoyage, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                PastVoyageItemDao_Impl.this.__db.beginTransaction();
                try {
                    PastVoyageItemDao_Impl.this.__insertionAdapterOfPastVoyageItemEntity.insert(pastVoyage);
                    PastVoyageItemDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    PastVoyageItemDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao
    public Object deleteAllPastVoyageItemEntities(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = PastVoyageItemDao_Impl.this.__preparedStmtOfDeleteAllPastVoyageItemEntities.acquire();
                try {
                    PastVoyageItemDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        PastVoyageItemDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        PastVoyageItemDao_Impl.this.__db.endTransaction();
                        PastVoyageItemDao_Impl.this.__preparedStmtOfDeleteAllPastVoyageItemEntities.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        PastVoyageItemDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    PastVoyageItemDao_Impl.this.__preparedStmtOfDeleteAllPastVoyageItemEntities.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao
    public Flow<List<PastVoyageItemEntity>> getAllPastVoyageItemEntities() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pastVoyages", 0);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"pastVoyages"}, new Callable<List<PastVoyageItemEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao_Impl.5
            @Override // java.util.concurrent.Callable
            public List<PastVoyageItemEntity> call() throws Exception {
                PastVoyageItemDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(PastVoyageItemDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ProhibitedItemsDetailsFragment.ARG_CONFIRMATION_NUMBER);
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "start_date");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "end_date");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stateroom");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.SHIP);
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selected");
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            int i = cursorQuery.getInt(columnIndexOrThrow);
                            String string = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            String string2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                            String string4 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                            ResShip resShipStringToResShip = PastVoyageItemDao_Impl.this.__converters.stringToResShip(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                            if (resShipStringToResShip == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.go.disney.disneycruise.athome.model.reservation.ResShip', but it was NULL.");
                            }
                            arrayList.add(new PastVoyageItemEntity(i, string, string2, string3, string4, resShipStringToResShip, cursorQuery.getInt(columnIndexOrThrow7) != 0));
                        }
                        PastVoyageItemDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        PastVoyageItemDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    PastVoyageItemDao_Impl.this.__db.endTransaction();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
