package com.go.disney.disneycruise.onboard.folio.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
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
import com.go.disney.disneycruise.onboard.model.folio.FolioConfig;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioConfigDao_Impl extends FolioConfigDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<FolioConfig> __insertionAdapterOfFolioConfig;
    private final SharedSQLiteStatement __preparedStmtOfDeleteConfig;

    public FolioConfigDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfFolioConfig = new EntityInsertionAdapter<FolioConfig>(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `config` (`orderMgmtSystemDisplayOpenOrders`,`id`) VALUES (?,nullif(?, 0))";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement supportSQLiteStatement, FolioConfig folioConfig) {
                Integer numValueOf = folioConfig.getOrderMgmtSystemDisplayOpenOrders() == null ? null : Integer.valueOf(folioConfig.getOrderMgmtSystemDisplayOpenOrders().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, numValueOf.intValue());
                }
                supportSQLiteStatement.bindLong(2, folioConfig.getId());
            }
        };
        this.__preparedStmtOfDeleteConfig = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao_Impl.2
            public String createQuery() {
                return "DELETE FROM Config";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao
    public Object insertConfig(final FolioConfig content, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                FolioConfigDao_Impl.this.__db.beginTransaction();
                try {
                    FolioConfigDao_Impl.this.__insertionAdapterOfFolioConfig.insert(content);
                    FolioConfigDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    FolioConfigDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setConfig$0(FolioConfig folioConfig, Continuation continuation) {
        return super.setConfig(folioConfig, continuation);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao
    public Object setConfig(final FolioConfig config, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao_Impl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$setConfig$0(config, (Continuation) obj);
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao
    public Object deleteConfig(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = FolioConfigDao_Impl.this.__preparedStmtOfDeleteConfig.acquire();
                try {
                    FolioConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        FolioConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        FolioConfigDao_Impl.this.__db.endTransaction();
                        FolioConfigDao_Impl.this.__preparedStmtOfDeleteConfig.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        FolioConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioConfigDao_Impl.this.__preparedStmtOfDeleteConfig.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao
    public LiveData<FolioConfig> getConfig() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Config", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Config"}, true, new Callable<FolioConfig>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FolioConfig call() throws Exception {
                FolioConfigDao_Impl.this.__db.beginTransaction();
                try {
                    FolioConfig folioConfig = null;
                    Boolean boolValueOf = null;
                    Cursor cursorQuery = DBUtil.query(FolioConfigDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "orderMgmtSystemDisplayOpenOrders");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                        if (cursorQuery.moveToFirst()) {
                            Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow));
                            if (numValueOf != null) {
                                boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                            }
                            folioConfig = new FolioConfig(boolValueOf, cursorQuery.getLong(columnIndexOrThrow2));
                        }
                        FolioConfigDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        FolioConfigDao_Impl.this.__db.endTransaction();
                        return folioConfig;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioConfigDao_Impl.this.__db.endTransaction();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao
    public Flow<FolioConfig> getConfigAsFlow() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Config", 0);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"Config"}, new Callable<FolioConfig>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FolioConfig call() throws Exception {
                FolioConfigDao_Impl.this.__db.beginTransaction();
                try {
                    FolioConfig folioConfig = null;
                    Boolean boolValueOf = null;
                    Cursor cursorQuery = DBUtil.query(FolioConfigDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "orderMgmtSystemDisplayOpenOrders");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                        if (cursorQuery.moveToFirst()) {
                            Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow));
                            if (numValueOf != null) {
                                boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                            }
                            folioConfig = new FolioConfig(boolValueOf, cursorQuery.getLong(columnIndexOrThrow2));
                        }
                        FolioConfigDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        FolioConfigDao_Impl.this.__db.endTransaction();
                        return folioConfig;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioConfigDao_Impl.this.__db.endTransaction();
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
