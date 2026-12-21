package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.disney.cruise.disneycruise.model.FavoriteLocal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FavoriteDao_Impl implements FavoriteDao {
    private final RoomDatabase __db;

    public FavoriteDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FavoriteDao
    public Flow<List<FavoriteLocal>> getFavoritesWithoutSync() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ScheduleTime.scheduleTimeId AS favoriteId, ScheduleTime.favorite AS myFavorite,  ScheduleTime.synced, Activity.activityName AS favoriteName, Activity.activityId AS typeId, Activity.activityType AS typeName FROM Activity JOIN ScheduleTime ON Activity.activityId = ScheduleTime.scheduleTimeActivityId WHERE synced = 0", 0);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"Activity", "ScheduleTime"}, new Callable<List<FavoriteLocal>>() { // from class: com.disney.cruise.disneycruise.db.dao.FavoriteDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<FavoriteLocal> call() throws Exception {
                FavoriteDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(FavoriteDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                    try {
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(new FavoriteLocal(cursorQuery.getString(0), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getInt(1) != 0, cursorQuery.getInt(2) != 0));
                        }
                        FavoriteDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        FavoriteDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FavoriteDao_Impl.this.__db.endTransaction();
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
