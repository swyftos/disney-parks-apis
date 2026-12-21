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
import com.go.disney.disneycruise.athome.database.reservations.entities.LinkJourneyEntity;
import com.go.disney.disneycruise.athome.model.reservation.ResMap;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class LinksDao_Impl implements LinksDao {
    private final Converters __converters = new Converters();
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<LinkJourneyEntity> __insertionAdapterOfLinkJourneyEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAllLinksEntities;

    public LinksDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfLinkJourneyEntity = new EntityInsertionAdapter<LinkJourneyEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `links_journey` (`id`,`resMap`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final LinkJourneyEntity entity) {
                statement.bindString(1, entity.getId());
                String strFromResMap = LinksDao_Impl.this.__converters.fromResMap(entity.getResMap());
                if (strFromResMap == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromResMap);
                }
            }
        };
        this.__preparedStmtOfDeleteAllLinksEntities = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao_Impl.2
            public String createQuery() {
                return "DELETE FROM links_journey";
            }
        };
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao
    public Object addLinkEntities(final List<LinkJourneyEntity> linksEntities, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                LinksDao_Impl.this.__db.beginTransaction();
                try {
                    LinksDao_Impl.this.__insertionAdapterOfLinkJourneyEntity.insert(linksEntities);
                    LinksDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    LinksDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao
    public Object deleteAllLinksEntities(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = LinksDao_Impl.this.__preparedStmtOfDeleteAllLinksEntities.acquire();
                try {
                    LinksDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        LinksDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        LinksDao_Impl.this.__db.endTransaction();
                        LinksDao_Impl.this.__preparedStmtOfDeleteAllLinksEntities.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        LinksDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    LinksDao_Impl.this.__preparedStmtOfDeleteAllLinksEntities.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao
    public Flow<List<LinkJourneyEntity>> getAllLinksEntities() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM links_journey", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"links_journey"}, new Callable<List<LinkJourneyEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao_Impl.5
            @Override // java.util.concurrent.Callable
            public List<LinkJourneyEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(LinksDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resMap");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        ResMap resMapStringToResMap = LinksDao_Impl.this.__converters.stringToResMap(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        if (resMapStringToResMap == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.go.disney.disneycruise.athome.model.reservation.ResMap', but it was NULL.");
                        }
                        arrayList.add(new LinkJourneyEntity(string, resMapStringToResMap));
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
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
