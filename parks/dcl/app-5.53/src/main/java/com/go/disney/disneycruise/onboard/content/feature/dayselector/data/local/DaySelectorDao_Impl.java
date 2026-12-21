package com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaySelectorDao_Impl implements DaySelectorDao {
    private final RoomDatabase __db;

    public DaySelectorDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao
    public LiveData<List<DaySelectorItem>> getDaySelectorItemsLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT VoyageCalendarDay.voyageDay_id AS voyageDayId, VoyageCalendarDay.voyageDay_day AS voyageDayDay, VoyageCalendarDay.voyageDay_date AS voyageDayDateStr, Port.port_name AS portName, Port.port_hero_image_url AS portHeroImageUrl FROM VoyageCalendarDay JOIN Port ON VoyageCalendarDay.voyageDay_port_id = Port.port_id ORDER BY cast(VoyageCalendarDay.voyageDay_day as unsigned)", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"VoyageCalendarDay", "Port"}, false, new Callable<List<DaySelectorItem>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<DaySelectorItem> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(DaySelectorDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        DaySelectorItem daySelectorItem = new DaySelectorItem();
                        daySelectorItem.setVoyageDayId(cursorQuery.getString(0));
                        daySelectorItem.setVoyageDayDay(cursorQuery.getInt(1));
                        daySelectorItem.setVoyageDayDateStr(cursorQuery.getString(2));
                        daySelectorItem.setPortName(cursorQuery.getString(3));
                        daySelectorItem.setPortHeroImageUrl(cursorQuery.getString(4));
                        arrayList.add(daySelectorItem);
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

    @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao
    public LiveData<DaySelectorItem> getDaySelectorItemLiveData(final String dateStr) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT VoyageCalendarDay.voyageDay_id AS voyageDayId, VoyageCalendarDay.voyageDay_day AS voyageDayDay, VoyageCalendarDay.voyageDay_date AS voyageDayDateStr, Port.port_name AS portName, Port.port_hero_image_url AS portHeroImageUrl FROM VoyageCalendarDay JOIN Port ON VoyageCalendarDay.voyageDay_port_id = Port.port_id WHERE VoyageCalendarDay.voyageDay_date = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, dateStr);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"VoyageCalendarDay", "Port"}, false, new Callable<DaySelectorItem>() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao_Impl.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public DaySelectorItem call() throws Exception {
                DaySelectorItem daySelectorItem = null;
                Cursor cursorQuery = DBUtil.query(DaySelectorDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        daySelectorItem = new DaySelectorItem();
                        daySelectorItem.setVoyageDayId(cursorQuery.getString(0));
                        daySelectorItem.setVoyageDayDay(cursorQuery.getInt(1));
                        daySelectorItem.setVoyageDayDateStr(cursorQuery.getString(2));
                        daySelectorItem.setPortName(cursorQuery.getString(3));
                        daySelectorItem.setPortHeroImageUrl(cursorQuery.getString(4));
                    }
                    return daySelectorItem;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao
    public List<String> getVoyageDays() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT VoyageCalendarDay.voyageDay_date FROM VoyageCalendarDay ORDER BY VoyageCalendarDay.voyageDay_day", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
