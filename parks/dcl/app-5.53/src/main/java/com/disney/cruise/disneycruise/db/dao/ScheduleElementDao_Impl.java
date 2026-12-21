package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ScheduleElementDao_Impl implements ScheduleElementDao {
    private final RoomDatabase __db;

    public ScheduleElementDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleElementDao
    public List<ScheduleElement> getByActivityIdAndDate(final String activityId, final String date) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT S.startTime as startTimeStr, S.endTime as endTimeStr, S.date, S.displayDuration, S.duration, S.displayAgeGroup as ageGroup, S.scheduleTimeId, S.scheduleCategories, S.favorite, CAST(CASE WHEN S.scheduleCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS bit) AS mandatoryDrill, V.area, V.venueName as title, A.activityName as activityName, A.activityId as activityId, V.venueName, V.venueId, VD.voyageDay_day as voyageDay FROM ScheduleTime AS S JOIN Activity AS A ON S.scheduleTimeActivityId = A.activityId JOIN Venue AS V ON S.scheduleTimeVenueId = V.venueId JOIN VoyageCalendarDay AS VD ON S.date = VD.voyageDay_date WHERE S.scheduleTimeActivityId = ? AND S.date >= ? AND (A.activityType = 'activity' OR A.activityType = 'character') ORDER BY S.date, S.startTime, LOWER(V.venueName)", 2);
        roomSQLiteQueryAcquire.bindString(1, activityId);
        roomSQLiteQueryAcquire.bindString(2, date);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                ScheduleElement scheduleElement = new ScheduleElement();
                scheduleElement.setStartTimeStr(cursorQuery.getString(0));
                scheduleElement.setEndTimeStr(cursorQuery.getString(1));
                scheduleElement.setDate(cursorQuery.getString(2));
                scheduleElement.setDisplayDuration(cursorQuery.getString(3));
                scheduleElement.setDuration(cursorQuery.getString(4));
                scheduleElement.setAgeGroup(cursorQuery.getString(5));
                scheduleElement.setScheduleTimeId(cursorQuery.getString(6));
                scheduleElement.setFavorite(cursorQuery.getInt(8) != 0);
                scheduleElement.setMandatoryDrill(cursorQuery.getInt(9) != 0);
                scheduleElement.setArea(cursorQuery.getString(10));
                scheduleElement.setTitle(cursorQuery.getString(11));
                scheduleElement.setActivityName(cursorQuery.getString(12));
                scheduleElement.setActivityId(cursorQuery.getString(13));
                scheduleElement.setVenueName(cursorQuery.getString(14));
                scheduleElement.setVenueId(cursorQuery.getString(15));
                scheduleElement.setVoyageDay(cursorQuery.getString(16));
                arrayList.add(scheduleElement);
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

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleElementDao
    public List<ScheduleElement> getByVenueIdAndDate(final String venueId, final String date) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT S.startTime as startTimeStr, S.endTime as endTimeStr, S.date, S.displayDuration, S.duration, S.displayAgeGroup as ageGroup, S.scheduleTimeId, S.scheduleCategories, S.favorite, CAST(CASE WHEN S.scheduleCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS bit) AS mandatoryDrill, V.area, A.activityName as title, A.activityName as activityName, A.activityId as activityId, V.venueName, V.venueId, VD.voyageDay_day as voyageDay FROM ScheduleTime AS S JOIN Activity AS A ON S.scheduleTimeActivityId = A.activityId JOIN Venue AS V ON S.scheduleTimeVenueId = V.venueId JOIN VoyageCalendarDay as VD ON S.date = VD.voyageDay_date WHERE S.scheduleTimeVenueId = ? AND S.date >= ? AND (A.activityType = 'activity' OR A.activityType = 'character') ORDER BY S.date, S.startTime, LOWER(A.activityName)", 2);
        roomSQLiteQueryAcquire.bindString(1, venueId);
        roomSQLiteQueryAcquire.bindString(2, date);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                ScheduleElement scheduleElement = new ScheduleElement();
                scheduleElement.setStartTimeStr(cursorQuery.getString(0));
                scheduleElement.setEndTimeStr(cursorQuery.getString(1));
                scheduleElement.setDate(cursorQuery.getString(2));
                scheduleElement.setDisplayDuration(cursorQuery.getString(3));
                scheduleElement.setDuration(cursorQuery.getString(4));
                scheduleElement.setAgeGroup(cursorQuery.getString(5));
                scheduleElement.setScheduleTimeId(cursorQuery.getString(6));
                scheduleElement.setFavorite(cursorQuery.getInt(8) != 0);
                scheduleElement.setMandatoryDrill(cursorQuery.getInt(9) != 0);
                scheduleElement.setArea(cursorQuery.getString(10));
                scheduleElement.setTitle(cursorQuery.getString(11));
                scheduleElement.setActivityName(cursorQuery.getString(12));
                scheduleElement.setActivityId(cursorQuery.getString(13));
                scheduleElement.setVenueName(cursorQuery.getString(14));
                scheduleElement.setVenueId(cursorQuery.getString(15));
                scheduleElement.setVoyageDay(cursorQuery.getString(16));
                arrayList.add(scheduleElement);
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

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleElementDao
    public int getCountByActivityIdAndDate(final String activityId, final String date) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(S.scheduleTimeActivityId) FROM ScheduleTime AS S JOIN Activity AS A ON S.scheduleTimeActivityId = A.activityId JOIN Venue as V ON S.scheduleTimeVenueId = V.venueId WHERE S.scheduleTimeActivityId = ? AND S.date >= ? AND (A.activityType = 'activity' OR A.activityType = 'character')", 2);
        roomSQLiteQueryAcquire.bindString(1, activityId);
        roomSQLiteQueryAcquire.bindString(2, date);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleElementDao
    public int getCountByVenueIdAndDate(final String venueId, final String date) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(S.scheduleTimeActivityId) FROM ScheduleTime AS S JOIN Activity AS A ON S.scheduleTimeActivityId = A.activityId JOIN Venue as V ON S.scheduleTimeVenueId = V.venueId WHERE S.scheduleTimeVenueId = ? AND S.date >= ? AND (A.activityType = 'activity' OR A.activityType = 'character')", 2);
        roomSQLiteQueryAcquire.bindString(1, venueId);
        roomSQLiteQueryAcquire.bindString(2, date);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
