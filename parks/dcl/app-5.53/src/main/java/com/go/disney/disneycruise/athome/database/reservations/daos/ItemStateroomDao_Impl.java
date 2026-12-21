package com.go.disney.disneycruise.athome.database.reservations.daos;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.go.disney.disneycruise.athome.database.reservations.Converters;
import com.go.disney.disneycruise.athome.database.reservations.entities.ItemStateroomEntity;
import com.go.disney.disneycruise.athome.database.reservations.entities.MediasEntity;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ItemStateroomDao_Impl implements ItemStateroomDao {
    private final Converters __converters = new Converters();
    private final RoomDatabase __db;

    public ItemStateroomDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao
    public Object getAllItemStaterooms(final Continuation<? super List<ItemStateroomEntity>> $completion) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT item_stateroom_cabin_category, item_stateroom_deck, item_stateroom_location, item_stateroom_modifiable, item_stateroom_name, item_stateroom_number, item_stateroom_media, standard_finder_thumb, stateroom_detail_hero_media FROM reservation", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<ItemStateroomEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<ItemStateroomEntity> call() throws Exception {
                Boolean boolValueOf;
                MediasEntity mediasEntity;
                Cursor cursorQuery = DBUtil.query(ItemStateroomDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                        boolean z = true;
                        String string2 = cursorQuery.isNull(1) ? null : cursorQuery.getString(1);
                        String string3 = cursorQuery.isNull(2) ? null : cursorQuery.getString(2);
                        Integer numValueOf = cursorQuery.isNull(3) ? null : Integer.valueOf(cursorQuery.getInt(3));
                        if (numValueOf == null) {
                            boolValueOf = null;
                        } else {
                            if (numValueOf.intValue() == 0) {
                                z = false;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        }
                        String string4 = cursorQuery.isNull(4) ? null : cursorQuery.getString(4);
                        String string5 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                        Media mediaStringToMedia = ItemStateroomDao_Impl.this.__converters.stringToMedia(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                        if (cursorQuery.isNull(7) && cursorQuery.isNull(8)) {
                            mediasEntity = null;
                        } else {
                            mediasEntity = new MediasEntity(ItemStateroomDao_Impl.this.__converters.stringToMedia(cursorQuery.isNull(7) ? null : cursorQuery.getString(7)), ItemStateroomDao_Impl.this.__converters.stringToMedia(cursorQuery.isNull(8) ? null : cursorQuery.getString(8)));
                        }
                        arrayList.add(new ItemStateroomEntity(string, string2, string3, boolValueOf, string4, string5, mediaStringToMedia, mediasEntity));
                    }
                    return arrayList;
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
