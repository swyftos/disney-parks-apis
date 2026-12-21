package com.go.disney.disneycruise.onboard.folio.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConverters;
import com.go.disney.disneycruise.onboard.model.folio.FolioPayment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioPaymentListDao_Impl extends FolioPaymentListDao {
    private final RoomDatabase __db;
    private final FolioConverters __folioConverters = new FolioConverters();
    private final EntityInsertionAdapter<FolioPayment> __insertionAdapterOfFolioPayment;
    private final SharedSQLiteStatement __preparedStmtOfDeletePaymentList;

    public FolioPaymentListDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfFolioPayment = new EntityInsertionAdapter<FolioPayment>(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `PaymentList` (`id`,`paymentId`,`description`,`type`,`amount`,`date`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final FolioPayment entity) {
                statement.bindLong(1, entity.getId());
                if (entity.getPaymentId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getPaymentId());
                }
                if (entity.getDescription() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getDescription());
                }
                if (entity.getType() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getType());
                }
                if (entity.getAmount() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindDouble(5, entity.getAmount().doubleValue());
                }
                Long lDateToTimestamp = FolioPaymentListDao_Impl.this.__folioConverters.dateToTimestamp(entity.getDate());
                if (lDateToTimestamp == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindLong(6, lDateToTimestamp.longValue());
                }
            }
        };
        this.__preparedStmtOfDeletePaymentList = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao_Impl.2
            public String createQuery() {
                return "DELETE FROM PaymentList";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao
    public Object insertPaymentList(final List<FolioPayment> paymentList, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                FolioPaymentListDao_Impl.this.__db.beginTransaction();
                try {
                    FolioPaymentListDao_Impl.this.__insertionAdapterOfFolioPayment.insert(paymentList);
                    FolioPaymentListDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    FolioPaymentListDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setPaymentList$0(List list, Continuation continuation) {
        return super.setPaymentList(list, continuation);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao
    public Object setPaymentList(final List<FolioPayment> paymentList, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao_Impl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$setPaymentList$0(paymentList, (Continuation) obj);
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao
    public void deletePaymentList() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeletePaymentList.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeletePaymentList.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeletePaymentList.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao
    public Flow<List<FolioPayment>> getPaymentList() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM PaymentList ORDER BY id ASC", 0);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"PaymentList"}, new Callable<List<FolioPayment>>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao_Impl.4
            @Override // java.util.concurrent.Callable
            public List<FolioPayment> call() throws Exception {
                FolioPaymentListDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(FolioPaymentListDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "paymentId");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "description");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "amount");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, WebConstants.DATE);
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(new FolioPayment(cursorQuery.getInt(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow5)), FolioPaymentListDao_Impl.this.__folioConverters.fromTimestamp(cursorQuery.isNull(columnIndexOrThrow6) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow6)))));
                        }
                        FolioPaymentListDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        FolioPaymentListDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioPaymentListDao_Impl.this.__db.endTransaction();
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
