package com.go.disney.disneycruise.onboard.content.feature.deckplans.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeckPlansDao_Impl implements DeckPlansDao {
    private final RoomDatabase __db;

    public DeckPlansDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.deckplans.data.local.DeckPlansDao
    public LiveData<List<ShipDeck>> getDeckPlansLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ShipDeck ORDER BY deck_number ASC", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"ShipDeck"}, false, new Callable<List<ShipDeck>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.deckplans.data.local.DeckPlansDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<ShipDeck> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(DeckPlansDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "deck_number");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "deck_image_url");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ShipDeck shipDeck = new ShipDeck();
                        shipDeck.setNumber(cursorQuery.getInt(columnIndexOrThrow));
                        shipDeck.setImageUrl(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        arrayList.add(shipDeck);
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
