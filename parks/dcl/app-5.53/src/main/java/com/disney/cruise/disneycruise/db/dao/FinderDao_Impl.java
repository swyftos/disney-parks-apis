package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.collection.ArrayMap;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.go.disney.disneycruise.db.converters.DBConverters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FinderDao_Impl implements FinderDao {
    private final RoomDatabase __db;

    public FinderDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<List<FinderVenueInfo>> getFinderVenueList(final List<String> categories, final String dayDate) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT Venue.venueId, Venue.venueName AS name, Venue.area as area, Venue.venuethumbnail_url AS thumbnailUrl, Filter.name as category, ScheduleTime.venueIdDateHashCode, ScheduleTime.date, CASE WHEN UPPER(Venue.venueCategories) LIKE '%THEATRE%' THEN 1 ELSE 0 END AS theatre, CASE WHEN UPPER(Venue.venueCategories) LIKE '%THEATRE%' THEN (SELECT GROUP_CONCAT(time, '|') FROM (SELECT (Showtime.date || ' '|| Showtime.time) as time FROM Showtime WHERE Showtime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND Showtime.venueId = Venue.venueId ORDER BY Showtime.time)) ELSE NULL END AS showtimeList FROM Venue JOIN VenueCategory ON Venue.venueId = VenueCategory.venue_id JOIN ScheduleTime ON ScheduleTime.scheduleTimeVenueId = Venue.venueId JOIN FilterCategory ON FilterCategory.filter_category_id = VenueCategory.venue_category_id JOIN Filter ON Filter.filterId = FilterCategory.filter_id WHERE VenueCategory.venue_category_id IN (");
        int size = categories == null ? 1 : categories.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND ScheduleTime.scheduleTimeActivityId IS NULL AND UPPER(Filter.elements) = 'VENUES' AND Filter.subfilters IS NULL AND ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" GROUP BY Venue.venueId, Filter.name ORDER BY CAST(Filter.displayOrder AS iNTEGER), UPPER(Venue.venueName), STRFTIME('%s', ScheduleTime.startTime)");
        int i = 2;
        int i2 = size + 2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i2);
        roomSQLiteQueryAcquire.bindString(1, dayDate);
        if (categories == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            Iterator<String> it = categories.iterator();
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i, it.next());
                i++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i2, dayDate);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"ScheduleTime", "Showtime", "Venue", "VenueCategory", "FilterCategory", "Filter"}, new Callable<List<FinderVenueInfo>>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<FinderVenueInfo> call() throws Exception {
                ArrayList arrayList;
                FinderDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        ArrayMap arrayMap = new ArrayMap();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                            if (string != null && !arrayMap.containsKey(string)) {
                                arrayMap.put(string, new ArrayList());
                            }
                        }
                        cursorQuery.moveToPosition(-1);
                        FinderDao_Impl.this.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap);
                        ArrayList arrayList2 = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            String string2 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                            if (string2 != null) {
                                arrayList = (ArrayList) arrayMap.get(string2);
                            } else {
                                arrayList = new ArrayList();
                            }
                            FinderVenueInfo finderVenueInfo = new FinderVenueInfo();
                            boolean z = false;
                            finderVenueInfo.setVenueId(cursorQuery.getString(0));
                            finderVenueInfo.setName(cursorQuery.getString(1));
                            finderVenueInfo.setArea(cursorQuery.getString(2));
                            finderVenueInfo.setThumbnailUrl(cursorQuery.getString(3));
                            finderVenueInfo.setCategory(cursorQuery.getString(4));
                            finderVenueInfo.setVenueIdDateHashCode(cursorQuery.getString(5));
                            finderVenueInfo.setDate(cursorQuery.getString(6));
                            if (cursorQuery.getInt(7) != 0) {
                                z = true;
                            }
                            finderVenueInfo.setTheatre(z);
                            finderVenueInfo.setShowtimeList(FinderVenueInfo.showtimeStringListToDateList(cursorQuery.getString(8)));
                            finderVenueInfo.setScheduleTimeList(arrayList);
                            arrayList2.add(finderVenueInfo);
                        }
                        FinderDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        FinderDao_Impl.this.__db.endTransaction();
                        return arrayList2;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FinderDao_Impl.this.__db.endTransaction();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<List<FinderVenueInfo>> getFinderDiningVenueList(final List<String> categories, final String dayDate) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT Venue.venueId, Venue.venueName AS name, Venue.area as area, Venue.venuethumbnail_url AS thumbnailUrl, Filter.name as category, Filter.categories as filterCategories, ScheduleTime.venueIdDateHashCode, ScheduleTime.date, CASE WHEN UPPER(Venue.venueCategories) LIKE '%THEATRE%' THEN 1 ELSE 0 END AS theatre, CASE WHEN UPPER(Venue.venueCategories) LIKE '%THEATRE%' THEN (SELECT GROUP_CONCAT(time, '|') FROM (SELECT (Showtime.date || ' '|| Showtime.time) as time FROM Showtime WHERE Showtime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND Showtime.venueId = Venue.venueId ORDER BY Showtime.time)) ELSE NULL END AS showtimeList FROM Venue JOIN VenueCategory ON Venue.venueId = VenueCategory.venue_id JOIN ScheduleTime ON ScheduleTime.scheduleTimeVenueId = Venue.venueId JOIN FilterCategory ON FilterCategory.filter_category_id = VenueCategory.venue_category_id JOIN Filter ON Filter.filterId = FilterCategory.filter_id WHERE VenueCategory.venue_category_id IN (");
        int size = categories == null ? 1 : categories.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND ScheduleTime.scheduleTimeActivityId IS NULL AND ScheduleTime.scheduleCategories LIKE '%' || VenueCategory.venue_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%' || VenueCategory.venue_category_id || '-%' AND ScheduleTime.scheduleCategories NOT LIKE '%-' || VenueCategory.venue_category_id || '%' AND UPPER(Filter.elements) = 'VENUES' AND Filter.subfilters IS NULL AND ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" GROUP BY Venue.venueId, Filter.name ORDER BY CAST(Filter.displayOrder AS iNTEGER), UPPER(Venue.venueName), STRFTIME('%s', ScheduleTime.startTime)");
        int i = 2;
        int i2 = size + 2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i2);
        roomSQLiteQueryAcquire.bindString(1, dayDate);
        if (categories == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            Iterator<String> it = categories.iterator();
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i, it.next());
                i++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i2, dayDate);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"ScheduleTime", "Showtime", "Venue", "VenueCategory", "FilterCategory", "Filter"}, new Callable<List<FinderVenueInfo>>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.2
            @Override // java.util.concurrent.Callable
            public List<FinderVenueInfo> call() throws Exception {
                ArrayList arrayList;
                FinderDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        ArrayMap arrayMap = new ArrayMap();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.isNull(6) ? null : cursorQuery.getString(6);
                            if (string != null && !arrayMap.containsKey(string)) {
                                arrayMap.put(string, new ArrayList());
                            }
                        }
                        cursorQuery.moveToPosition(-1);
                        FinderDao_Impl.this.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap);
                        ArrayList arrayList2 = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            String string2 = cursorQuery.isNull(6) ? null : cursorQuery.getString(6);
                            if (string2 != null) {
                                arrayList = (ArrayList) arrayMap.get(string2);
                            } else {
                                arrayList = new ArrayList();
                            }
                            FinderVenueInfo finderVenueInfo = new FinderVenueInfo();
                            boolean z = false;
                            finderVenueInfo.setVenueId(cursorQuery.getString(0));
                            finderVenueInfo.setName(cursorQuery.getString(1));
                            finderVenueInfo.setArea(cursorQuery.getString(2));
                            finderVenueInfo.setThumbnailUrl(cursorQuery.getString(3));
                            finderVenueInfo.setCategory(cursorQuery.getString(4));
                            finderVenueInfo.setFilterCategories(DBConverters.stringToStringList(cursorQuery.isNull(5) ? null : cursorQuery.getString(5)));
                            finderVenueInfo.setVenueIdDateHashCode(cursorQuery.getString(6));
                            finderVenueInfo.setDate(cursorQuery.getString(7));
                            if (cursorQuery.getInt(8) != 0) {
                                z = true;
                            }
                            finderVenueInfo.setTheatre(z);
                            finderVenueInfo.setShowtimeList(FinderVenueInfo.showtimeStringListToDateList(cursorQuery.getString(9)));
                            finderVenueInfo.setScheduleTimeList(arrayList);
                            arrayList2.add(finderVenueInfo);
                        }
                        FinderDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        FinderDao_Impl.this.__db.endTransaction();
                        return arrayList2;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FinderDao_Impl.this.__db.endTransaction();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<List<ScheduleElement>> getFinderActivityScheduleListByTypes(final List<String> types, final String dayDate, final String nextDayDate) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT Activity.activityName AS title, Activity.activityName, Activity.activityId, Venue.venueId, Venue.venueName, Venue.area, ScheduleTime.displayDuration, ScheduleTime.displayAgeGroup AS ageGroup, ScheduleTime.favorite, ScheduleTime.date, ScheduleTime.startTime AS startTimeStr, ScheduleTime.endTime AS endTimeStr, ScheduleTime.duration, ScheduleTime.scheduleCategories, ScheduleTime.scheduleTimeId, CASE WHEN ScheduleTime.scheduleCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS mandatoryDrill FROM Activity JOIN ScheduleTime ON ScheduleTime.scheduleTimeActivityId = Activity.activityId JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND ((ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") OR (ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.startTime) < STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00') AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.endTime) <= STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00'))) GROUP BY ScheduleTime.scheduleTimeId ORDER BY STRFTIME(ScheduleTime.date), ScheduleTime.startTime, Upper(Activity.activityName), Upper(Venue.venueName)");
        int i = size + 4;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        roomSQLiteQueryAcquire.bindString(size + 1, dayDate);
        roomSQLiteQueryAcquire.bindString(size + 2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(size + 3, nextDayDate);
        roomSQLiteQueryAcquire.bindString(i, nextDayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"Activity", "ScheduleTime", "Venue"}, new Callable<List<ScheduleElement>>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.3
            @Override // java.util.concurrent.Callable
            public List<ScheduleElement> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ScheduleElement scheduleElement = new ScheduleElement();
                        scheduleElement.setTitle(cursorQuery.getString(0));
                        boolean z = true;
                        scheduleElement.setActivityName(cursorQuery.getString(1));
                        scheduleElement.setActivityId(cursorQuery.getString(2));
                        scheduleElement.setVenueId(cursorQuery.getString(3));
                        scheduleElement.setVenueName(cursorQuery.getString(4));
                        scheduleElement.setArea(cursorQuery.getString(5));
                        scheduleElement.setDisplayDuration(cursorQuery.getString(6));
                        scheduleElement.setAgeGroup(cursorQuery.getString(7));
                        scheduleElement.setFavorite(cursorQuery.getInt(8) != 0);
                        scheduleElement.setDate(cursorQuery.getString(9));
                        scheduleElement.setStartTimeStr(cursorQuery.getString(10));
                        scheduleElement.setEndTimeStr(cursorQuery.getString(11));
                        scheduleElement.setDuration(cursorQuery.getString(12));
                        scheduleElement.setScheduleTimeId(cursorQuery.getString(14));
                        if (cursorQuery.getInt(15) == 0) {
                            z = false;
                        }
                        scheduleElement.setMandatoryDrill(z);
                        arrayList.add(scheduleElement);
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

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<List<ScheduleElement>> getFinderActivityScheduleListWithFavorites(final List<String> filterIds, final List<String> types, final String dayDate, final String nextDayDate) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT Activity.activityName AS title, Activity.activityName, Activity.activityId, Venue.venueId, Venue.venueName, Venue.area, ScheduleTime.displayDuration, ScheduleTime.displayAgeGroup AS ageGroup, ScheduleTime.favorite, ScheduleTime.date, ScheduleTime.startTime AS startTimeStr, ScheduleTime.endTime AS endTimeStr, ScheduleTime.duration, ScheduleTime.scheduleCategories, ScheduleTime.scheduleTimeId, CASE WHEN ScheduleTime.scheduleCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS mandatoryDrill FROM FilterCategory JOIN ScheduleTime ON ScheduleTime.scheduleCategories LIKE '%' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%' || FilterCategory.filter_category_id || '-%' AND ScheduleTime.scheduleCategories NOT LIKE '%-' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%muster-drill%'JOIN Activity ON Activity.activityId = ScheduleTime.scheduleTimeActivityId JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND (FilterCategory.filter_id IN (");
        int size2 = filterIds == null ? 1 : filterIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(") OR ScheduleTime.favorite = 1) AND ((ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") OR (ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.startTime) < STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00') AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.endTime) <= STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00'))) GROUP BY ScheduleTime.scheduleTimeId ORDER BY STRFTIME(ScheduleTime.date), ScheduleTime.startTime, Upper(Activity.activityName), Upper(Venue.venueName)");
        int i = size + 4 + size2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        int i3 = size + 1;
        if (filterIds == null) {
            roomSQLiteQueryAcquire.bindNull(i3);
        } else {
            Iterator<String> it2 = filterIds.iterator();
            int i4 = i3;
            while (it2.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i4, it2.next());
                i4++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i3 + size2, dayDate);
        roomSQLiteQueryAcquire.bindString(size + 2 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(size + 3 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(i, nextDayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"FilterCategory", "ScheduleTime", "Activity", "Venue"}, new Callable<List<ScheduleElement>>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.4
            @Override // java.util.concurrent.Callable
            public List<ScheduleElement> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ScheduleElement scheduleElement = new ScheduleElement();
                        scheduleElement.setTitle(cursorQuery.getString(0));
                        boolean z = true;
                        scheduleElement.setActivityName(cursorQuery.getString(1));
                        scheduleElement.setActivityId(cursorQuery.getString(2));
                        scheduleElement.setVenueId(cursorQuery.getString(3));
                        scheduleElement.setVenueName(cursorQuery.getString(4));
                        scheduleElement.setArea(cursorQuery.getString(5));
                        scheduleElement.setDisplayDuration(cursorQuery.getString(6));
                        scheduleElement.setAgeGroup(cursorQuery.getString(7));
                        scheduleElement.setFavorite(cursorQuery.getInt(8) != 0);
                        scheduleElement.setDate(cursorQuery.getString(9));
                        scheduleElement.setStartTimeStr(cursorQuery.getString(10));
                        scheduleElement.setEndTimeStr(cursorQuery.getString(11));
                        scheduleElement.setDuration(cursorQuery.getString(12));
                        scheduleElement.setScheduleTimeId(cursorQuery.getString(14));
                        if (cursorQuery.getInt(15) == 0) {
                            z = false;
                        }
                        scheduleElement.setMandatoryDrill(z);
                        arrayList.add(scheduleElement);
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

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<List<ScheduleElement>> getFinderActivityScheduleList(final List<String> filterIds, final List<String> types, final String dayDate, final String nextDayDate) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT Activity.activityName AS title, Activity.activityName, Activity.activityId, Venue.venueId, Venue.venueName, Venue.area, ScheduleTime.displayDuration, ScheduleTime.displayAgeGroup AS ageGroup, ScheduleTime.favorite, ScheduleTime.date, ScheduleTime.startTime AS startTimeStr, ScheduleTime.endTime AS endTimeStr, ScheduleTime.duration, ScheduleTime.scheduleCategories, ScheduleTime.scheduleTimeId, CASE WHEN ScheduleTime.scheduleCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS mandatoryDrill FROM FilterCategory JOIN ScheduleTime ON ScheduleTime.scheduleCategories LIKE '%' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%' || FilterCategory.filter_category_id || '-%' AND ScheduleTime.scheduleCategories NOT LIKE '%-' || FilterCategory.filter_category_id || '%' JOIN Activity ON Activity.activityId = ScheduleTime.scheduleTimeActivityId JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND FilterCategory.filter_id IN (");
        int size2 = filterIds == null ? 1 : filterIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(") AND ((ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") OR (ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.startTime) < STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00') AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.endTime) <= STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00'))) GROUP BY ScheduleTime.scheduleTimeId ORDER BY STRFTIME(ScheduleTime.date), ScheduleTime.startTime, Upper(Activity.activityName), Upper(Venue.venueName)");
        int i = size + 4 + size2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        int i3 = size + 1;
        if (filterIds == null) {
            roomSQLiteQueryAcquire.bindNull(i3);
        } else {
            Iterator<String> it2 = filterIds.iterator();
            int i4 = i3;
            while (it2.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i4, it2.next());
                i4++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i3 + size2, dayDate);
        roomSQLiteQueryAcquire.bindString(size + 2 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(size + 3 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(i, nextDayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"FilterCategory", "ScheduleTime", "Activity", "Venue"}, new Callable<List<ScheduleElement>>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.5
            @Override // java.util.concurrent.Callable
            public List<ScheduleElement> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ScheduleElement scheduleElement = new ScheduleElement();
                        scheduleElement.setTitle(cursorQuery.getString(0));
                        boolean z = true;
                        scheduleElement.setActivityName(cursorQuery.getString(1));
                        scheduleElement.setActivityId(cursorQuery.getString(2));
                        scheduleElement.setVenueId(cursorQuery.getString(3));
                        scheduleElement.setVenueName(cursorQuery.getString(4));
                        scheduleElement.setArea(cursorQuery.getString(5));
                        scheduleElement.setDisplayDuration(cursorQuery.getString(6));
                        scheduleElement.setAgeGroup(cursorQuery.getString(7));
                        scheduleElement.setFavorite(cursorQuery.getInt(8) != 0);
                        scheduleElement.setDate(cursorQuery.getString(9));
                        scheduleElement.setStartTimeStr(cursorQuery.getString(10));
                        scheduleElement.setEndTimeStr(cursorQuery.getString(11));
                        scheduleElement.setDuration(cursorQuery.getString(12));
                        scheduleElement.setScheduleTimeId(cursorQuery.getString(14));
                        if (cursorQuery.getInt(15) == 0) {
                            z = false;
                        }
                        scheduleElement.setMandatoryDrill(z);
                        arrayList.add(scheduleElement);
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

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<Integer> getActivityScheduleListCountWithFavorites(final List<String> filterIds, final List<String> types, final String dayDate, final String nextDayDate) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT COUNT(DISTINCT ScheduleTime.scheduleTimeId) FROM FilterCategory JOIN ScheduleTime ON ScheduleTime.scheduleCategories LIKE '%' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%' || FilterCategory.filter_category_id || '-%' AND ScheduleTime.scheduleCategories NOT LIKE '%-' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%muster-drill%'JOIN Activity ON Activity.activityId = ScheduleTime.scheduleTimeActivityId JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND (FilterCategory.filter_id IN (");
        int size2 = filterIds == null ? 1 : filterIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(") OR ScheduleTime.favorite = 1) AND ((ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") OR (ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.startTime) < STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00') AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.endTime) <= STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00')))");
        int i = size + 4 + size2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        int i3 = size + 1;
        if (filterIds == null) {
            roomSQLiteQueryAcquire.bindNull(i3);
        } else {
            Iterator<String> it2 = filterIds.iterator();
            int i4 = i3;
            while (it2.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i4, it2.next());
                i4++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i3 + size2, dayDate);
        roomSQLiteQueryAcquire.bindString(size + 2 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(size + 3 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(i, nextDayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"FilterCategory", "ScheduleTime", "Activity", "Venue"}, new Callable<Integer>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                    }
                    return numValueOf;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<Integer> getActivityScheduleListCount(final List<String> filterIds, final List<String> types, final String dayDate, final String nextDayDate) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT COUNT(DISTINCT ScheduleTime.scheduleTimeId) FROM FilterCategory JOIN ScheduleTime ON ScheduleTime.scheduleCategories LIKE '%' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%' || FilterCategory.filter_category_id || '-%' AND ScheduleTime.scheduleCategories NOT LIKE '%-' || FilterCategory.filter_category_id || '%' JOIN Activity ON Activity.activityId = ScheduleTime.scheduleTimeActivityId JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND FilterCategory.filter_id IN (");
        int size2 = filterIds == null ? 1 : filterIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(") AND ((ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") OR (ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.startTime) < STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00') AND STRFTIME('%s', ScheduleTime.date || ' ' || ScheduleTime.endTime) <= STRFTIME('%s', ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || ' ' || '02:00:00'))) ");
        int i = size + 4 + size2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        int i3 = size + 1;
        if (filterIds == null) {
            roomSQLiteQueryAcquire.bindNull(i3);
        } else {
            Iterator<String> it2 = filterIds.iterator();
            int i4 = i3;
            while (it2.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i4, it2.next());
                i4++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i3 + size2, dayDate);
        roomSQLiteQueryAcquire.bindString(size + 2 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(size + 3 + size2, nextDayDate);
        roomSQLiteQueryAcquire.bindString(i, nextDayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"FilterCategory", "ScheduleTime", "Activity", "Venue"}, new Callable<Integer>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                    }
                    return numValueOf;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<Integer> getFocusPosition(final List<String> types, final String dayDate, final String currentDateTime) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT Count(DISTINCT ScheduleTime.scheduleTimeId) FROM Activity JOIN ScheduleTime ON ScheduleTime.scheduleTimeActivityId = Activity.activityId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND STRFTIME(ScheduleTime.date ||' '|| ScheduleTime.startTime) <= STRFTIME(");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") AND ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        int i = size + 2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        roomSQLiteQueryAcquire.bindString(size + 1, currentDateTime);
        roomSQLiteQueryAcquire.bindString(i, dayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"Activity", "ScheduleTime"}, new Callable<Integer>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                    }
                    return numValueOf;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<Integer> getFilterFocusPosition(final List<String> filterIds, final List<String> types, final String dayDate, final String currentDateTime) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT COUNT(DISTINCT ScheduleTime.scheduleTimeId) FROM FilterCategory JOIN ScheduleTime ON ScheduleTime.scheduleCategories LIKE '%' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%' || FilterCategory.filter_category_id || '-%' AND ScheduleTime.scheduleCategories NOT LIKE '%-' || FilterCategory.filter_category_id || '%' JOIN Activity ON Activity.activityId = ScheduleTime.scheduleTimeActivityId JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND FilterCategory.filter_id IN (");
        int size2 = filterIds == null ? 1 : filterIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(") AND STRFTIME(ScheduleTime.date ||' '|| ScheduleTime.startTime) <= STRFTIME(");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") AND ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        int i = size + 2 + size2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        int i3 = size + 1;
        if (filterIds == null) {
            roomSQLiteQueryAcquire.bindNull(i3);
        } else {
            Iterator<String> it2 = filterIds.iterator();
            int i4 = i3;
            while (it2.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i4, it2.next());
                i4++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i3 + size2, currentDateTime);
        roomSQLiteQueryAcquire.bindString(i, dayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"FilterCategory", "ScheduleTime", "Activity", "Venue"}, new Callable<Integer>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                    }
                    return numValueOf;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDao
    public Flow<Integer> getFilterWithFavoriteFocusPosition(final List<String> filterIds, final List<String> types, final String dayDate, final String currentDateTime) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT COUNT(DISTINCT ScheduleTime.scheduleTimeId) FROM FilterCategory JOIN ScheduleTime ON ScheduleTime.scheduleCategories LIKE '%' || FilterCategory.filter_category_id || '%' AND ScheduleTime.scheduleCategories NOT LIKE '%' || FilterCategory.filter_category_id || '-%' AND ScheduleTime.scheduleCategories NOT LIKE '%-' || FilterCategory.filter_category_id || '%' JOIN Activity ON Activity.activityId = ScheduleTime.scheduleTimeActivityId JOIN Venue ON Venue.venueId = ScheduleTime.scheduleTimeVenueId WHERE Activity.activityType IN (");
        int size = types == null ? 1 : types.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND (FilterCategory.filter_id IN (");
        int size2 = filterIds == null ? 1 : filterIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(") OR ScheduleTime.favorite = 1) AND STRFTIME(ScheduleTime.date ||' '|| ScheduleTime.startTime) <= STRFTIME(");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(") AND ScheduleTime.date = ");
        sbNewStringBuilder.append("?");
        int i = size + 2 + size2;
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i);
        if (types == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            Iterator<String> it = types.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i2, it.next());
                i2++;
            }
        }
        int i3 = size + 1;
        if (filterIds == null) {
            roomSQLiteQueryAcquire.bindNull(i3);
        } else {
            Iterator<String> it2 = filterIds.iterator();
            int i4 = i3;
            while (it2.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i4, it2.next());
                i4++;
            }
        }
        roomSQLiteQueryAcquire.bindString(i3 + size2, currentDateTime);
        roomSQLiteQueryAcquire.bindString(i, dayDate);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"FilterCategory", "ScheduleTime", "Activity", "Venue"}, new Callable<Integer>() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(FinderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                    }
                    return numValueOf;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(final ArrayMap<String, ArrayList<ScheduleTime>> _map) {
        ArrayList arrayList;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            RelationUtil.recursiveFetchArrayMap(_map, true, new Function1() { // from class: com.disney.cruise.disneycruise.db.dao.FinderDao_Impl$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime$0((ArrayMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `scheduleTimeIncrementalId`,`scheduleTimeId`,`scheduleTimeActivityId`,`scheduleTimeVenueId`,`date`,`startTime`,`endTime`,`duration`,`meetingLocation`,`arriveByTime`,`displayDuration`,`displayAgeGroup`,`displayHours`,`displayCategoryName`,`mealPeriod`,`mealPeriodType`,`scheduleCategories`,`menus`,`favorite`,`hasMenu`,`roomService`,`venueIdDateHashCode`,`favoriteFromTravelWith`,`synced`,`isPreAssignedSeating` FROM `ScheduleTime` WHERE `venueIdDateHashCode` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i, (String) it.next());
            i++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "venueIdDateHashCode");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.isNull(columnIndex) ? null : cursorQuery.getString(columnIndex);
                if (string != null && (arrayList = (ArrayList) _map.get(string)) != null) {
                    ScheduleTime scheduleTime = new ScheduleTime();
                    scheduleTime.setIncrementalId(cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0)));
                    scheduleTime.setId(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                    scheduleTime.setActivityId(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                    scheduleTime.setVenueId(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                    scheduleTime.setDate(cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                    scheduleTime.setStartTime(cursorQuery.isNull(5) ? null : cursorQuery.getString(5));
                    scheduleTime.setEndTime(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                    scheduleTime.setDuration(cursorQuery.isNull(7) ? null : cursorQuery.getString(7));
                    scheduleTime.setMeetingLocation(cursorQuery.isNull(8) ? null : cursorQuery.getString(8));
                    scheduleTime.setArriveByTime(cursorQuery.isNull(9) ? null : cursorQuery.getString(9));
                    scheduleTime.setDisplayDuration(cursorQuery.isNull(10) ? null : cursorQuery.getString(10));
                    scheduleTime.setDisplayAgeGroup(cursorQuery.isNull(11) ? null : cursorQuery.getString(11));
                    scheduleTime.setDisplayHours(cursorQuery.isNull(12) ? null : cursorQuery.getString(12));
                    scheduleTime.setDisplayCategoryName(cursorQuery.isNull(13) ? null : cursorQuery.getString(13));
                    scheduleTime.setMealPeriod(cursorQuery.isNull(14) ? null : cursorQuery.getString(14));
                    scheduleTime.setMealPeriodType(cursorQuery.isNull(15) ? null : cursorQuery.getString(15));
                    scheduleTime.setCategories(DBConverters.stringToStringList(cursorQuery.isNull(16) ? null : cursorQuery.getString(16)));
                    scheduleTime.setMenus(DBConverters.stringToStringList(cursorQuery.isNull(17) ? null : cursorQuery.getString(17)));
                    Integer numValueOf = cursorQuery.isNull(18) ? null : Integer.valueOf(cursorQuery.getInt(18));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    scheduleTime.setFavorite(boolValueOf);
                    Integer numValueOf2 = cursorQuery.isNull(19) ? null : Integer.valueOf(cursorQuery.getInt(19));
                    if (numValueOf2 == null) {
                        boolValueOf2 = null;
                    } else {
                        boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                    }
                    scheduleTime.setHasMenu(boolValueOf2);
                    Integer numValueOf3 = cursorQuery.isNull(20) ? null : Integer.valueOf(cursorQuery.getInt(20));
                    if (numValueOf3 == null) {
                        boolValueOf3 = null;
                    } else {
                        boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    scheduleTime.setRoomService(boolValueOf3);
                    scheduleTime.setVenueIdDateHashCode(cursorQuery.isNull(21) ? null : cursorQuery.getString(21));
                    Integer numValueOf4 = cursorQuery.isNull(22) ? null : Integer.valueOf(cursorQuery.getInt(22));
                    if (numValueOf4 == null) {
                        boolValueOf4 = null;
                    } else {
                        boolValueOf4 = Boolean.valueOf(numValueOf4.intValue() != 0);
                    }
                    scheduleTime.setFavoriteFromTravelWith(boolValueOf4);
                    Integer numValueOf5 = cursorQuery.isNull(23) ? null : Integer.valueOf(cursorQuery.getInt(23));
                    if (numValueOf5 == null) {
                        boolValueOf5 = null;
                    } else {
                        boolValueOf5 = Boolean.valueOf(numValueOf5.intValue() != 0);
                    }
                    scheduleTime.setSynced(boolValueOf5);
                    Integer numValueOf6 = cursorQuery.isNull(24) ? null : Integer.valueOf(cursorQuery.getInt(24));
                    if (numValueOf6 == null) {
                        boolValueOf6 = null;
                    } else {
                        boolValueOf6 = Boolean.valueOf(numValueOf6.intValue() != 0);
                    }
                    scheduleTime.setPreAssignedSeating(boolValueOf6);
                    arrayList.add(scheduleTime);
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime$0(ArrayMap arrayMap) {
        __fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap);
        return Unit.INSTANCE;
    }
}
