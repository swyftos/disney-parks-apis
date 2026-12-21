package com.go.disney.disneycruise.athome.database.reservations.daos;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.athome.database.reservations.Converters;
import com.go.disney.disneycruise.athome.database.reservations.entities.ResAssetEntity;
import com.go.disney.disneycruise.athome.model.reservation.Product;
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
public final class ResAssetDao_Impl implements ResAssetDao {
    private final Converters __converters = new Converters();
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<ResAssetEntity> __deletionAdapterOfResAssetEntity;
    private final EntityInsertionAdapter<ResAssetEntity> __insertionAdapterOfResAssetEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAllResAssetEntities;

    public ResAssetDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfResAssetEntity = new EntityInsertionAdapter<ResAssetEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `res_asset` (`id`,`product`,`ship`) VALUES (?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final ResAssetEntity entity) {
                statement.bindString(1, entity.getId());
                String strFromProduct = ResAssetDao_Impl.this.__converters.fromProduct(entity.getProduct());
                if (strFromProduct == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromProduct);
                }
                String strFromResShip = ResAssetDao_Impl.this.__converters.fromResShip(entity.getShip());
                if (strFromResShip == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, strFromResShip);
                }
            }
        };
        this.__deletionAdapterOfResAssetEntity = new EntityDeletionOrUpdateAdapter<ResAssetEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.2
            protected String createQuery() {
                return "DELETE FROM `res_asset` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final ResAssetEntity entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAllResAssetEntities = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.3
            public String createQuery() {
                return "DELETE FROM res_asset";
            }
        };
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao
    public Object addResAssetEntities(final List<ResAssetEntity> resAssetEntities, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ResAssetDao_Impl.this.__db.beginTransaction();
                try {
                    ResAssetDao_Impl.this.__insertionAdapterOfResAssetEntity.insert(resAssetEntities);
                    ResAssetDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ResAssetDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao
    public Object deleteResAssetEntity(final ResAssetEntity resAssetEntity, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.5
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ResAssetDao_Impl.this.__db.beginTransaction();
                try {
                    ResAssetDao_Impl.this.__deletionAdapterOfResAssetEntity.handle(resAssetEntity);
                    ResAssetDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ResAssetDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao
    public Object deleteAllResAssetEntities(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = ResAssetDao_Impl.this.__preparedStmtOfDeleteAllResAssetEntities.acquire();
                try {
                    ResAssetDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        ResAssetDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ResAssetDao_Impl.this.__db.endTransaction();
                        ResAssetDao_Impl.this.__preparedStmtOfDeleteAllResAssetEntities.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        ResAssetDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ResAssetDao_Impl.this.__preparedStmtOfDeleteAllResAssetEntities.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao
    public Flow<ResAssetEntity> getResAssetEntity(final String id) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM res_asset WHERE id= ?", 1);
        roomSQLiteQueryAcquire.bindString(1, id);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"res_asset"}, new Callable<ResAssetEntity>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ResAssetEntity call() throws Exception {
                ResAssetEntity resAssetEntity = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(ResAssetDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "product");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.SHIP);
                    if (cursorQuery.moveToFirst()) {
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        Product productStringToProduct = ResAssetDao_Impl.this.__converters.stringToProduct(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                            string = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        resAssetEntity = new ResAssetEntity(string2, productStringToProduct, ResAssetDao_Impl.this.__converters.stringToResShip(string));
                    }
                    return resAssetEntity;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao
    public Flow<List<ResAssetEntity>> getAllResAssetEntities() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM res_asset", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"res_asset"}, new Callable<List<ResAssetEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl.8
            @Override // java.util.concurrent.Callable
            public List<ResAssetEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ResAssetDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "product");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.SHIP);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new ResAssetEntity(cursorQuery.getString(columnIndexOrThrow), ResAssetDao_Impl.this.__converters.stringToProduct(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2)), ResAssetDao_Impl.this.__converters.stringToResShip(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3))));
                    }
                    return arrayList;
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
