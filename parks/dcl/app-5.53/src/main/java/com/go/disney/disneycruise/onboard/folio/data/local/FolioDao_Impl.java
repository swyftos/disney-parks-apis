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
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioDao_Impl extends FolioDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<Folio> __insertionAdapterOfFolio;
    private final SharedSQLiteStatement __preparedStmtOfDeleteFolio;

    public FolioDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfFolio = new EntityInsertionAdapter<Folio>(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `folio` (`totalBalance`,`totalCharges`,`totalPayments`,`id`) VALUES (?,?,?,nullif(?, 0))";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final Folio entity) {
                if (entity.getTotalBalance() == null) {
                    statement.bindNull(1);
                } else {
                    statement.bindDouble(1, entity.getTotalBalance().doubleValue());
                }
                if (entity.getTotalCharges() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindDouble(2, entity.getTotalCharges().doubleValue());
                }
                if (entity.getTotalPayments() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindDouble(3, entity.getTotalPayments().doubleValue());
                }
                statement.bindLong(4, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteFolio = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioDao_Impl.2
            public String createQuery() {
                return "DELETE FROM Folio";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioDao
    public Object insertFolio(final Folio folio, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                FolioDao_Impl.this.__db.beginTransaction();
                try {
                    FolioDao_Impl.this.__insertionAdapterOfFolio.insert(folio);
                    FolioDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    FolioDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setFolio$0(Folio folio, Continuation continuation) {
        return super.setFolio(folio, continuation);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioDao
    public Object setFolio(final Folio folio, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioDao_Impl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$setFolio$0(folio, (Continuation) obj);
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioDao
    public Object deleteFolio(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = FolioDao_Impl.this.__preparedStmtOfDeleteFolio.acquire();
                try {
                    FolioDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        FolioDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        FolioDao_Impl.this.__db.endTransaction();
                        FolioDao_Impl.this.__preparedStmtOfDeleteFolio.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        FolioDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioDao_Impl.this.__preparedStmtOfDeleteFolio.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioDao
    public Flow<Folio> getFolio() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Folio", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"Folio"}, new Callable<Folio>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Folio call() throws Exception {
                Folio folio = null;
                Double dValueOf = null;
                Cursor cursorQuery = DBUtil.query(FolioDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalBalance");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalCharges");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalPayments");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    if (cursorQuery.moveToFirst()) {
                        Folio folio2 = new Folio();
                        folio2.setTotalBalance(cursorQuery.isNull(columnIndexOrThrow) ? null : Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow)));
                        folio2.setTotalCharges(cursorQuery.isNull(columnIndexOrThrow2) ? null : Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow2)));
                        if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                            dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow3));
                        }
                        folio2.setTotalPayments(dValueOf);
                        folio2.setId(cursorQuery.getLong(columnIndexOrThrow4));
                        folio = folio2;
                    }
                    return folio;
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
