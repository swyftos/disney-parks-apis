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
import com.go.disney.disneycruise.athome.database.reservations.entities.ReservationListLabelsEntity;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListTitle;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class LabelsDao_Impl implements LabelsDao {
    private final Converters __converters = new Converters();
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<ReservationListLabelsEntity> __insertionAdapterOfReservationListLabelsEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteLabels;

    public LabelsDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfReservationListLabelsEntity = new EntityInsertionAdapter<ReservationListLabelsEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `reservation_list_labels` (`id`,`upcomingVoyages`,`pastVoyages`,`addReservationButton`,`noReservationCard`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final ReservationListLabelsEntity entity) {
                statement.bindLong(1, entity.getId());
                String strFromReservationListTitle = LabelsDao_Impl.this.__converters.fromReservationListTitle(entity.getUpcomingVoyages());
                if (strFromReservationListTitle == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromReservationListTitle);
                }
                String strFromReservationListTitle2 = LabelsDao_Impl.this.__converters.fromReservationListTitle(entity.getPastVoyages());
                if (strFromReservationListTitle2 == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, strFromReservationListTitle2);
                }
                String strFromAssemblyButton = LabelsDao_Impl.this.__converters.fromAssemblyButton(entity.getAddReservationButton());
                if (strFromAssemblyButton == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, strFromAssemblyButton);
                }
                String strFromReservationListEmptyCard = LabelsDao_Impl.this.__converters.fromReservationListEmptyCard(entity.getNoReservationCard());
                if (strFromReservationListEmptyCard == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, strFromReservationListEmptyCard);
                }
            }
        };
        this.__preparedStmtOfDeleteLabels = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao_Impl.2
            public String createQuery() {
                return "DELETE FROM reservation_list_labels";
            }
        };
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao
    public Object addLabelsEntities(final ReservationListLabelsEntity labels, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                LabelsDao_Impl.this.__db.beginTransaction();
                try {
                    LabelsDao_Impl.this.__insertionAdapterOfReservationListLabelsEntity.insert(labels);
                    LabelsDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    LabelsDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao
    public Object deleteLabels(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = LabelsDao_Impl.this.__preparedStmtOfDeleteLabels.acquire();
                try {
                    LabelsDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        LabelsDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        LabelsDao_Impl.this.__db.endTransaction();
                        LabelsDao_Impl.this.__preparedStmtOfDeleteLabels.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        LabelsDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    LabelsDao_Impl.this.__preparedStmtOfDeleteLabels.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao
    public Flow<ReservationListLabelsEntity> getAllLabelsEntities() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM reservation_list_labels", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"reservation_list_labels"}, new Callable<ReservationListLabelsEntity>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ReservationListLabelsEntity call() throws Exception {
                ReservationListLabelsEntity reservationListLabelsEntity = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(LabelsDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "upcomingVoyages");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pastVoyages");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "addReservationButton");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "noReservationCard");
                    if (cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(columnIndexOrThrow);
                        ReservationListTitle reservationListTitleStringToReservationListTitle = LabelsDao_Impl.this.__converters.stringToReservationListTitle(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        ReservationListTitle reservationListTitleStringToReservationListTitle2 = LabelsDao_Impl.this.__converters.stringToReservationListTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        AssemblyButtonModel assemblyButtonModelStringToAssemblyButton = LabelsDao_Impl.this.__converters.stringToAssemblyButton(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                            string = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        reservationListLabelsEntity = new ReservationListLabelsEntity(i, reservationListTitleStringToReservationListTitle, reservationListTitleStringToReservationListTitle2, assemblyButtonModelStringToAssemblyButton, LabelsDao_Impl.this.__converters.stringToReservationListEmptyCard(string));
                    }
                    return reservationListLabelsEntity;
                } finally {
                    cursorQuery.close();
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
