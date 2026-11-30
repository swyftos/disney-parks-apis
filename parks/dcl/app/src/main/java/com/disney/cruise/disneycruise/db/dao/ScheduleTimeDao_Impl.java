package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.db.converters.DBConverters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class ScheduleTimeDao_Impl implements ScheduleTimeDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<ScheduleTime> __deletionAdapterOfScheduleTime;
    private final EntityInsertionAdapter<ScheduleTime> __insertionAdapterOfScheduleTime;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfUpdateAsFavorite;
    private final SharedSQLiteStatement __preparedStmtOfUpdateFavoriteSynced;
    private final EntityDeletionOrUpdateAdapter<ScheduleTime> __updateAdapterOfScheduleTime;

    public ScheduleTimeDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfScheduleTime = new EntityInsertionAdapter<ScheduleTime>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `ScheduleTime` (`scheduleTimeIncrementalId`,`scheduleTimeId`,`scheduleTimeActivityId`,`scheduleTimeVenueId`,`date`,`startTime`,`endTime`,`duration`,`meetingLocation`,`arriveByTime`,`displayDuration`,`displayAgeGroup`,`displayHours`,`displayCategoryName`,`mealPeriod`,`mealPeriodType`,`scheduleCategories`,`menus`,`favorite`,`hasMenu`,`roomService`,`venueIdDateHashCode`,`favoriteFromTravelWith`,`synced`,`isPreAssignedSeating`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ScheduleTime scheduleTime) {
                if (scheduleTime.getIncrementalId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, scheduleTime.getIncrementalId().intValue());
                }
                if (scheduleTime.getId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, scheduleTime.getId());
                }
                if (scheduleTime.getActivityId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, scheduleTime.getActivityId());
                }
                if (scheduleTime.getVenueId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, scheduleTime.getVenueId());
                }
                if (scheduleTime.getDate() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, scheduleTime.getDate());
                }
                if (scheduleTime.getStartTime() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, scheduleTime.getStartTime());
                }
                if (scheduleTime.getEndTime() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, scheduleTime.getEndTime());
                }
                if (scheduleTime.getDuration() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, scheduleTime.getDuration());
                }
                if (scheduleTime.getMeetingLocation() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, scheduleTime.getMeetingLocation());
                }
                if (scheduleTime.getArriveByTime() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, scheduleTime.getArriveByTime());
                }
                if (scheduleTime.getDisplayDuration() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, scheduleTime.getDisplayDuration());
                }
                if (scheduleTime.getDisplayAgeGroup() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, scheduleTime.getDisplayAgeGroup());
                }
                if (scheduleTime.getDisplayHours() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, scheduleTime.getDisplayHours());
                }
                if (scheduleTime.getDisplayCategoryName() == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, scheduleTime.getDisplayCategoryName());
                }
                if (scheduleTime.getMealPeriod() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, scheduleTime.getMealPeriod());
                }
                if (scheduleTime.getMealPeriodType() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, scheduleTime.getMealPeriodType());
                }
                String strStringListToString = DBConverters.stringListToString(scheduleTime.getCategories());
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindString(17, strStringListToString);
                }
                String strStringListToString2 = DBConverters.stringListToString(scheduleTime.getMenus());
                if (strStringListToString2 == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, strStringListToString2);
                }
                Integer numValueOf = scheduleTime.isFavorite() == null ? null : Integer.valueOf(scheduleTime.isFavorite().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(19);
                } else {
                    supportSQLiteStatement.bindLong(19, numValueOf.intValue());
                }
                Integer numValueOf2 = scheduleTime.hasMenu() == null ? null : Integer.valueOf(scheduleTime.hasMenu().booleanValue() ? 1 : 0);
                if (numValueOf2 == null) {
                    supportSQLiteStatement.bindNull(20);
                } else {
                    supportSQLiteStatement.bindLong(20, numValueOf2.intValue());
                }
                Integer numValueOf3 = scheduleTime.isRoomService() == null ? null : Integer.valueOf(scheduleTime.isRoomService().booleanValue() ? 1 : 0);
                if (numValueOf3 == null) {
                    supportSQLiteStatement.bindNull(21);
                } else {
                    supportSQLiteStatement.bindLong(21, numValueOf3.intValue());
                }
                if (scheduleTime.getVenueIdDateHashCode() == null) {
                    supportSQLiteStatement.bindNull(22);
                } else {
                    supportSQLiteStatement.bindString(22, scheduleTime.getVenueIdDateHashCode());
                }
                Integer numValueOf4 = scheduleTime.getFavoriteFromTravelWith() == null ? null : Integer.valueOf(scheduleTime.getFavoriteFromTravelWith().booleanValue() ? 1 : 0);
                if (numValueOf4 == null) {
                    supportSQLiteStatement.bindNull(23);
                } else {
                    supportSQLiteStatement.bindLong(23, numValueOf4.intValue());
                }
                Integer numValueOf5 = scheduleTime.getSynced() == null ? null : Integer.valueOf(scheduleTime.getSynced().booleanValue() ? 1 : 0);
                if (numValueOf5 == null) {
                    supportSQLiteStatement.bindNull(24);
                } else {
                    supportSQLiteStatement.bindLong(24, numValueOf5.intValue());
                }
                Integer numValueOf6 = scheduleTime.getPreAssignedSeating() != null ? Integer.valueOf(scheduleTime.getPreAssignedSeating().booleanValue() ? 1 : 0) : null;
                if (numValueOf6 == null) {
                    supportSQLiteStatement.bindNull(25);
                } else {
                    supportSQLiteStatement.bindLong(25, numValueOf6.intValue());
                }
            }
        };
        this.__deletionAdapterOfScheduleTime = new EntityDeletionOrUpdateAdapter<ScheduleTime>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `ScheduleTime` WHERE `scheduleTimeIncrementalId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final ScheduleTime entity) {
                if (entity.getIncrementalId() == null) {
                    statement.bindNull(1);
                } else {
                    statement.bindLong(1, entity.getIncrementalId().intValue());
                }
            }
        };
        this.__updateAdapterOfScheduleTime = new EntityDeletionOrUpdateAdapter<ScheduleTime>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `ScheduleTime` SET `scheduleTimeIncrementalId` = ?,`scheduleTimeId` = ?,`scheduleTimeActivityId` = ?,`scheduleTimeVenueId` = ?,`date` = ?,`startTime` = ?,`endTime` = ?,`duration` = ?,`meetingLocation` = ?,`arriveByTime` = ?,`displayDuration` = ?,`displayAgeGroup` = ?,`displayHours` = ?,`displayCategoryName` = ?,`mealPeriod` = ?,`mealPeriodType` = ?,`scheduleCategories` = ?,`menus` = ?,`favorite` = ?,`hasMenu` = ?,`roomService` = ?,`venueIdDateHashCode` = ?,`favoriteFromTravelWith` = ?,`synced` = ?,`isPreAssignedSeating` = ? WHERE `scheduleTimeIncrementalId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ScheduleTime scheduleTime) {
                if (scheduleTime.getIncrementalId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, scheduleTime.getIncrementalId().intValue());
                }
                if (scheduleTime.getId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, scheduleTime.getId());
                }
                if (scheduleTime.getActivityId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, scheduleTime.getActivityId());
                }
                if (scheduleTime.getVenueId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, scheduleTime.getVenueId());
                }
                if (scheduleTime.getDate() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, scheduleTime.getDate());
                }
                if (scheduleTime.getStartTime() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, scheduleTime.getStartTime());
                }
                if (scheduleTime.getEndTime() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, scheduleTime.getEndTime());
                }
                if (scheduleTime.getDuration() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, scheduleTime.getDuration());
                }
                if (scheduleTime.getMeetingLocation() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, scheduleTime.getMeetingLocation());
                }
                if (scheduleTime.getArriveByTime() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, scheduleTime.getArriveByTime());
                }
                if (scheduleTime.getDisplayDuration() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, scheduleTime.getDisplayDuration());
                }
                if (scheduleTime.getDisplayAgeGroup() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, scheduleTime.getDisplayAgeGroup());
                }
                if (scheduleTime.getDisplayHours() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, scheduleTime.getDisplayHours());
                }
                if (scheduleTime.getDisplayCategoryName() == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, scheduleTime.getDisplayCategoryName());
                }
                if (scheduleTime.getMealPeriod() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, scheduleTime.getMealPeriod());
                }
                if (scheduleTime.getMealPeriodType() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, scheduleTime.getMealPeriodType());
                }
                String strStringListToString = DBConverters.stringListToString(scheduleTime.getCategories());
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindString(17, strStringListToString);
                }
                String strStringListToString2 = DBConverters.stringListToString(scheduleTime.getMenus());
                if (strStringListToString2 == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, strStringListToString2);
                }
                Integer numValueOf = scheduleTime.isFavorite() == null ? null : Integer.valueOf(scheduleTime.isFavorite().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(19);
                } else {
                    supportSQLiteStatement.bindLong(19, numValueOf.intValue());
                }
                Integer numValueOf2 = scheduleTime.hasMenu() == null ? null : Integer.valueOf(scheduleTime.hasMenu().booleanValue() ? 1 : 0);
                if (numValueOf2 == null) {
                    supportSQLiteStatement.bindNull(20);
                } else {
                    supportSQLiteStatement.bindLong(20, numValueOf2.intValue());
                }
                Integer numValueOf3 = scheduleTime.isRoomService() == null ? null : Integer.valueOf(scheduleTime.isRoomService().booleanValue() ? 1 : 0);
                if (numValueOf3 == null) {
                    supportSQLiteStatement.bindNull(21);
                } else {
                    supportSQLiteStatement.bindLong(21, numValueOf3.intValue());
                }
                if (scheduleTime.getVenueIdDateHashCode() == null) {
                    supportSQLiteStatement.bindNull(22);
                } else {
                    supportSQLiteStatement.bindString(22, scheduleTime.getVenueIdDateHashCode());
                }
                Integer numValueOf4 = scheduleTime.getFavoriteFromTravelWith() == null ? null : Integer.valueOf(scheduleTime.getFavoriteFromTravelWith().booleanValue() ? 1 : 0);
                if (numValueOf4 == null) {
                    supportSQLiteStatement.bindNull(23);
                } else {
                    supportSQLiteStatement.bindLong(23, numValueOf4.intValue());
                }
                Integer numValueOf5 = scheduleTime.getSynced() == null ? null : Integer.valueOf(scheduleTime.getSynced().booleanValue() ? 1 : 0);
                if (numValueOf5 == null) {
                    supportSQLiteStatement.bindNull(24);
                } else {
                    supportSQLiteStatement.bindLong(24, numValueOf5.intValue());
                }
                Integer numValueOf6 = scheduleTime.getPreAssignedSeating() != null ? Integer.valueOf(scheduleTime.getPreAssignedSeating().booleanValue() ? 1 : 0) : null;
                if (numValueOf6 == null) {
                    supportSQLiteStatement.bindNull(25);
                } else {
                    supportSQLiteStatement.bindLong(25, numValueOf6.intValue());
                }
                if (scheduleTime.getIncrementalId() == null) {
                    supportSQLiteStatement.bindNull(26);
                } else {
                    supportSQLiteStatement.bindLong(26, scheduleTime.getIncrementalId().intValue());
                }
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ScheduleTime";
            }
        };
        this.__preparedStmtOfUpdateAsFavorite = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ScheduleTime SET favorite = ?, synced = 0 WHERE scheduleTimeId = ?";
            }
        };
        this.__preparedStmtOfUpdateFavoriteSynced = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ScheduleTime SET synced= ? WHERE scheduleTimeId= ?";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<ScheduleTime> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfScheduleTime.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public void updateAsFavorite(String str, boolean z) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateAsFavorite.acquire();
        supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
        supportSQLiteStatementAcquire.bindString(2, str);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateAsFavorite.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateAsFavorite.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public void updateFavoriteSynced(String str, boolean z) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateFavoriteSynced.acquire();
        supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
        supportSQLiteStatementAcquire.bindString(2, str);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateFavoriteSynced.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateFavoriteSynced.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public List<VenueOperatingHours> getVenueOperatingHoursByVenueIdAndDate(final String venueId, final String date) {
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ScheduleTime.scheduleTimeId, ScheduleTime.displayHours, ScheduleTime.date,ScheduleTime.startTime,ScheduleTime.endTime,ScheduleTime.mealPeriod, ScheduleTime.mealPeriodType, ScheduleTime.menus, ScheduleTime.isPreAssignedSeating, CASE WHEN UPPER(ScheduleTime.mealPeriod) LIKE '%Room Service%' THEN 1 ELSE 0 END AS roomService, CASE WHEN Venue.mainDining = 1 OR Venue.roomService = 1 THEN ScheduleTime.mealPeriod ELSE ScheduleTime.mealPeriodType END AS mealPeriodName, CASE WHEN UPPER(Venue.venueType) LIKE '%DINING%' THEN 1 ELSE 0 END AS diningVenue, CASE WHEN UPPER(Venue.venueCategories) LIKE '%THEATRE%' THEN 1 ELSE 0 END AS theatre FROM ScheduleTime JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE ScheduleTime.scheduleTimeVenueId = ? AND date = ? AND ScheduleTime.scheduleTimeActivityId IS NULL AND ScheduleTime.displayHours IS NOT NULL ORDER BY ScheduleTime.startTime", 2);
        roomSQLiteQueryAcquire.bindString(1, venueId);
        roomSQLiteQueryAcquire.bindString(2, date);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                VenueOperatingHours venueOperatingHours = new VenueOperatingHours();
                venueOperatingHours.setScheduleTimeId(cursorQuery.getString(0));
                venueOperatingHours.setDisplayHours(cursorQuery.getString(1));
                venueOperatingHours.setDate(cursorQuery.getString(2));
                venueOperatingHours.setStartTime(cursorQuery.getString(3));
                venueOperatingHours.setEndTime(cursorQuery.getString(4));
                venueOperatingHours.setMealPeriod(cursorQuery.getString(5));
                venueOperatingHours.setMealPeriodType(cursorQuery.getString(6));
                venueOperatingHours.setMenus(DBConverters.stringToStringList(cursorQuery.isNull(7) ? null : cursorQuery.getString(7)));
                venueOperatingHours.setPreAssignedSeating(cursorQuery.getInt(8) != 0);
                Integer numValueOf = cursorQuery.isNull(9) ? null : Integer.valueOf(cursorQuery.getInt(9));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                venueOperatingHours.setRoomService(boolValueOf);
                venueOperatingHours.setMealPeriodName(cursorQuery.getString(10));
                venueOperatingHours.setDiningVenue(cursorQuery.getInt(11) != 0);
                venueOperatingHours.setTheatre(cursorQuery.getInt(12) != 0);
                arrayList.add(venueOperatingHours);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public LiveData<List<VenueOperatingHours>> getVenueOperatingHoursByVenueIdAndDateLiveData(final String venueId, final String date) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ScheduleTime.displayHours, ScheduleTime.date,ScheduleTime.startTime,ScheduleTime.endTime,ScheduleTime.mealPeriod, ScheduleTime.mealPeriodType, ScheduleTime.menus, ScheduleTime.isPreAssignedSeating, CASE WHEN Venue.mainDining = 1 OR Venue.roomService = 1 THEN ScheduleTime.mealPeriod ELSE ScheduleTime.mealPeriodType END AS mealPeriodName, CASE WHEN UPPER(Venue.venueType) LIKE '%DINING%' THEN 1 ELSE 0 END AS diningVenue, CASE WHEN UPPER(Venue.venueCategories) LIKE '%THEATRE%' THEN 1 ELSE 0 END AS theatre FROM ScheduleTime JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE ScheduleTime.scheduleTimeVenueId = ? AND date = ? AND ScheduleTime.scheduleTimeActivityId IS NULL AND ScheduleTime.displayHours IS NOT NULL ORDER BY ScheduleTime.startTime", 2);
        roomSQLiteQueryAcquire.bindString(1, venueId);
        roomSQLiteQueryAcquire.bindString(2, date);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"ScheduleTime", "Venue"}, false, new Callable<List<VenueOperatingHours>>() { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl.7
            @Override // java.util.concurrent.Callable
            public List<VenueOperatingHours> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ScheduleTimeDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        VenueOperatingHours venueOperatingHours = new VenueOperatingHours();
                        venueOperatingHours.setDisplayHours(cursorQuery.getString(0));
                        boolean z = true;
                        venueOperatingHours.setDate(cursorQuery.getString(1));
                        venueOperatingHours.setStartTime(cursorQuery.getString(2));
                        venueOperatingHours.setEndTime(cursorQuery.getString(3));
                        venueOperatingHours.setMealPeriod(cursorQuery.getString(4));
                        venueOperatingHours.setMealPeriodType(cursorQuery.getString(5));
                        venueOperatingHours.setMenus(DBConverters.stringToStringList(cursorQuery.isNull(6) ? null : cursorQuery.getString(6)));
                        venueOperatingHours.setPreAssignedSeating(cursorQuery.getInt(7) != 0);
                        venueOperatingHours.setMealPeriodName(cursorQuery.getString(8));
                        venueOperatingHours.setDiningVenue(cursorQuery.getInt(9) != 0);
                        if (cursorQuery.getInt(10) == 0) {
                            z = false;
                        }
                        venueOperatingHours.setTheatre(z);
                        arrayList.add(venueOperatingHours);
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

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public ScheduleTime getById(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT scheduleTimeId, scheduleTimeVenueId FROM ScheduleTime WHERE scheduleTimeId = ? LIMIT 1", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        this.__db.assertNotSuspendingTransaction();
        ScheduleTime scheduleTime = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                ScheduleTime scheduleTime2 = new ScheduleTime();
                scheduleTime2.setId(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                if (!cursorQuery.isNull(1)) {
                    string = cursorQuery.getString(1);
                }
                scheduleTime2.setVenueId(string);
                scheduleTime = scheduleTime2;
            }
            return scheduleTime;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public String getScheduleTimeIdById(final String id) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT scheduleTimeId FROM ScheduleTime WHERE scheduleTimeId = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, id);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public ScheduleTime showMenuByVenueIdDate(String str, String str2) {
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ScheduleTime.scheduleTimeId, CASE WHEN menus IS NOT NULL THEN 1 ELSE 0 END AS hasMenu, CASE WHEN UPPER(ScheduleTime.mealPeriod) LIKE '%Room Service%' THEN 1 ELSE 0 END AS roomService FROM ScheduleTime WHERE ScheduleTime.scheduleTimeVenueId = ? AND ScheduleTime.date = ? AND (UPPER(ScheduleTime.mealPeriodType) LIKE '%DINNER%'OR UPPER(ScheduleTime.mealPeriod) LIKE '%Room Service%')", 2);
        boolean z = true;
        roomSQLiteQueryAcquire.bindString(1, str);
        roomSQLiteQueryAcquire.bindString(2, str2);
        this.__db.assertNotSuspendingTransaction();
        ScheduleTime scheduleTime = null;
        Boolean boolValueOf2 = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                ScheduleTime scheduleTime2 = new ScheduleTime();
                scheduleTime2.setId(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                Integer numValueOf = cursorQuery.isNull(1) ? null : Integer.valueOf(cursorQuery.getInt(1));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                scheduleTime2.setHasMenu(boolValueOf);
                Integer numValueOf2 = cursorQuery.isNull(2) ? null : Integer.valueOf(cursorQuery.getInt(2));
                if (numValueOf2 != null) {
                    if (numValueOf2.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf2 = Boolean.valueOf(z);
                }
                scheduleTime2.setRoomService(boolValueOf2);
                scheduleTime = scheduleTime2;
            }
            return scheduleTime;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao
    public void updateAsFavorite(final List<String> ids) {
        this.__db.assertNotSuspendingTransaction();
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("UPDATE ScheduleTime SET favorite = 1 WHERE scheduleTimeId IN (");
        StringUtil.appendPlaceholders(sbNewStringBuilder, ids == null ? 1 : ids.size());
        sbNewStringBuilder.append(")");
        SupportSQLiteStatement supportSQLiteStatementCompileStatement = this.__db.compileStatement(sbNewStringBuilder.toString());
        if (ids == null) {
            supportSQLiteStatementCompileStatement.bindNull(1);
        } else {
            Iterator<String> it = ids.iterator();
            int i = 1;
            while (it.hasNext()) {
                supportSQLiteStatementCompileStatement.bindString(i, it.next());
                i++;
            }
        }
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementCompileStatement.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
