package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.collection.ArrayMap;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.db.converters.CtaTypeConverter;
import com.disney.cruise.disneycruise.db.converters.GuestTypeConverter;
import com.disney.cruise.disneycruise.db.converters.ScheduleTypeConverter;
import com.disney.cruise.disneycruise.db.entities.HeroImage;
import com.disney.cruise.disneycruise.db.entities.Icon;
import com.disney.cruise.disneycruise.db.entities.IconContentImage;
import com.disney.cruise.disneycruise.db.entities.Thumbnail;
import com.disney.cruise.disneycruise.model.Activity;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.model.Venue;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.go.disney.disneycruise.db.converters.DBConverters;
import com.go.disney.disneycruise.onboard.data.content.model.Weather;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ItineraryItemDao_Impl implements ItineraryItemDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<ItineraryItem> __deletionAdapterOfItineraryItem;
    private final EntityInsertionAdapter<ItineraryItem> __insertionAdapterOfItineraryItem;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteByScheduleId;
    private final EntityDeletionOrUpdateAdapter<ItineraryItem> __updateAdapterOfItineraryItem;

    public ItineraryItemDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfItineraryItem = new EntityInsertionAdapter<ItineraryItem>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR ABORT INTO `ItineraryItem` (`itineraryIncrementalId`,`itineraryActivityId`,`itineraryDate`,`itineraryEndDate`,`itineraryStartTime`,`itineraryEndTime`,`itineraryDuration`,`locationName`,`itineraryVenuedId`,`tableNumber`,`displayDuration`,`meetingLocation`,`arriveByTime`,`mealPeriodType`,`name`,`guests`,`categories`,`itineraryScheduleId`,`type`,`reminderTimes`,`ctas`,`hasAttire`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ItineraryItem itineraryItem) {
                supportSQLiteStatement.bindLong(1, itineraryItem.incrementalId);
                String str = itineraryItem.id;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                if (itineraryItem.getDate() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, itineraryItem.getDate());
                }
                if (itineraryItem.getEndDate() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, itineraryItem.getEndDate());
                }
                String str2 = itineraryItem.startTime;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, str2);
                }
                String str3 = itineraryItem.endTime;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, str3);
                }
                String str4 = itineraryItem.duration;
                if (str4 == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, str4);
                }
                String str5 = itineraryItem.locationName;
                if (str5 == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, str5);
                }
                String str6 = itineraryItem.venueId;
                if (str6 == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, str6);
                }
                Integer num = itineraryItem.tableNumber;
                if (num == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindLong(10, num.intValue());
                }
                String str7 = itineraryItem.displayDuration;
                if (str7 == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, str7);
                }
                String str8 = itineraryItem.meetingLocation;
                if (str8 == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, str8);
                }
                String str9 = itineraryItem.arriveByTime;
                if (str9 == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, str9);
                }
                String str10 = itineraryItem.mealPeriodType;
                if (str10 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, str10);
                }
                String str11 = itineraryItem.name;
                if (str11 == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, str11);
                }
                supportSQLiteStatement.bindString(16, GuestTypeConverter.guestListToString(itineraryItem.guests));
                String strStringListToString = DBConverters.stringListToString(itineraryItem.categories);
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindString(17, strStringListToString);
                }
                String str12 = itineraryItem.scheduleId;
                if (str12 == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, str12);
                }
                supportSQLiteStatement.bindLong(19, itineraryItem.type);
                String strLongArrayToString = DBConverters.longArrayToString(itineraryItem.getReminderTimes());
                if (strLongArrayToString == null) {
                    supportSQLiteStatement.bindNull(20);
                } else {
                    supportSQLiteStatement.bindString(20, strLongArrayToString);
                }
                supportSQLiteStatement.bindString(21, CtaTypeConverter.ctaListToString(itineraryItem.getCtas()));
                supportSQLiteStatement.bindLong(22, itineraryItem.isHasAttire() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfItineraryItem = new EntityDeletionOrUpdateAdapter<ItineraryItem>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.2
            protected String createQuery() {
                return "DELETE FROM `ItineraryItem` WHERE `itineraryIncrementalId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final ItineraryItem entity) {
                statement.bindLong(1, entity.incrementalId);
            }
        };
        this.__updateAdapterOfItineraryItem = new EntityDeletionOrUpdateAdapter<ItineraryItem>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.3
            protected String createQuery() {
                return "UPDATE OR ABORT `ItineraryItem` SET `itineraryIncrementalId` = ?,`itineraryActivityId` = ?,`itineraryDate` = ?,`itineraryEndDate` = ?,`itineraryStartTime` = ?,`itineraryEndTime` = ?,`itineraryDuration` = ?,`locationName` = ?,`itineraryVenuedId` = ?,`tableNumber` = ?,`displayDuration` = ?,`meetingLocation` = ?,`arriveByTime` = ?,`mealPeriodType` = ?,`name` = ?,`guests` = ?,`categories` = ?,`itineraryScheduleId` = ?,`type` = ?,`reminderTimes` = ?,`ctas` = ?,`hasAttire` = ? WHERE `itineraryIncrementalId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ItineraryItem itineraryItem) {
                supportSQLiteStatement.bindLong(1, itineraryItem.incrementalId);
                String str = itineraryItem.id;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                if (itineraryItem.getDate() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, itineraryItem.getDate());
                }
                if (itineraryItem.getEndDate() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, itineraryItem.getEndDate());
                }
                String str2 = itineraryItem.startTime;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, str2);
                }
                String str3 = itineraryItem.endTime;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, str3);
                }
                String str4 = itineraryItem.duration;
                if (str4 == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, str4);
                }
                String str5 = itineraryItem.locationName;
                if (str5 == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, str5);
                }
                String str6 = itineraryItem.venueId;
                if (str6 == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, str6);
                }
                Integer num = itineraryItem.tableNumber;
                if (num == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindLong(10, num.intValue());
                }
                String str7 = itineraryItem.displayDuration;
                if (str7 == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, str7);
                }
                String str8 = itineraryItem.meetingLocation;
                if (str8 == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, str8);
                }
                String str9 = itineraryItem.arriveByTime;
                if (str9 == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, str9);
                }
                String str10 = itineraryItem.mealPeriodType;
                if (str10 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, str10);
                }
                String str11 = itineraryItem.name;
                if (str11 == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, str11);
                }
                supportSQLiteStatement.bindString(16, GuestTypeConverter.guestListToString(itineraryItem.guests));
                String strStringListToString = DBConverters.stringListToString(itineraryItem.categories);
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindString(17, strStringListToString);
                }
                String str12 = itineraryItem.scheduleId;
                if (str12 == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, str12);
                }
                supportSQLiteStatement.bindLong(19, itineraryItem.type);
                String strLongArrayToString = DBConverters.longArrayToString(itineraryItem.getReminderTimes());
                if (strLongArrayToString == null) {
                    supportSQLiteStatement.bindNull(20);
                } else {
                    supportSQLiteStatement.bindString(20, strLongArrayToString);
                }
                supportSQLiteStatement.bindString(21, CtaTypeConverter.ctaListToString(itineraryItem.getCtas()));
                supportSQLiteStatement.bindLong(22, itineraryItem.isHasAttire() ? 1L : 0L);
                supportSQLiteStatement.bindLong(23, itineraryItem.incrementalId);
            }
        };
        this.__preparedStmtOfDeleteByScheduleId = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.4
            public String createQuery() {
                return "DELETE FROM ItineraryItem WHERE itineraryScheduleId = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.5
            public String createQuery() {
                return "DELETE FROM ItineraryItem";
            }
        };
    }

    public void insert(final ItineraryItem... p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfItineraryItem.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    public void insertAll(final List<ItineraryItem> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfItineraryItem.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public void deleteByScheduleId(final String scheduleTimeId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteByScheduleId.acquire();
        supportSQLiteStatementAcquire.bindString(1, scheduleTimeId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteByScheduleId.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteByScheduleId.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public List<Plan> getAllMyPlans(final String startDateTime) {
        RoomSQLiteQuery roomSQLiteQuery;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ItineraryItemDao_Impl itineraryItemDao_Impl = this;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT I.*, CAST(CASE WHEN A.activityCategories LIKE '%bookable-port-adventures%' THEN 1 ELSE 0 END AS bit) AS portAdventure, CAST(CASE WHEN A.activityCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS bit) AS drill FROM ItineraryItem AS I LEFT OUTER JOIN Activity AS A ON I.itineraryActivityId = A.activityId WHERE STRFTIME( I.itineraryEndDate || ' ' || I.itineraryEndTime) >= STRFTIME(?)  ORDER BY I.itineraryDate ASC,  I.itineraryStartTime ASC,  I.type ASC, LOWER(I.name) ASC,  LOWER(I.locationName) ASC", 1);
        roomSQLiteQueryAcquire.bindString(1, startDateTime);
        itineraryItemDao_Impl.__db.assertNotSuspendingTransaction();
        itineraryItemDao_Impl.__db.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(itineraryItemDao_Impl.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                    int i = columnIndexOrThrow13;
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "portAdventure");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "drill");
                    ArrayMap<String, ArrayList<VoyageDay>> arrayMap = new ArrayMap<>();
                    int i2 = columnIndexOrThrow12;
                    ArrayMap<String, ArrayList<Activity>> arrayMap2 = new ArrayMap<>();
                    int i3 = columnIndexOrThrow11;
                    ArrayMap<String, ArrayList<Venue>> arrayMap3 = new ArrayMap<>();
                    int i4 = columnIndexOrThrow10;
                    ArrayMap<String, ArrayList<ScheduleTime>> arrayMap4 = new ArrayMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string != null && !arrayMap.containsKey(string)) {
                            arrayMap.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string2 != null && !arrayMap2.containsKey(string2)) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                        String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string3 != null && !arrayMap3.containsKey(string3)) {
                            arrayMap3.put(string3, new ArrayList());
                        }
                        String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string4 != null && !arrayMap4.containsKey(string4)) {
                            arrayMap4.put(string4, new ArrayList());
                        }
                        columnIndexOrThrow7 = columnIndexOrThrow7;
                        columnIndexOrThrow8 = columnIndexOrThrow8;
                    }
                    int i5 = columnIndexOrThrow7;
                    int i6 = columnIndexOrThrow8;
                    cursorQuery.moveToPosition(-1);
                    itineraryItemDao_Impl.__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                    itineraryItemDao_Impl.__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                    itineraryItemDao_Impl.__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                    itineraryItemDao_Impl.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                    ArrayList arrayList5 = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string5 != null) {
                                arrayList = (ArrayList) arrayMap.get(string5);
                            } else {
                                arrayList = new ArrayList();
                            }
                            String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string6 != null) {
                                arrayList2 = (ArrayList) arrayMap2.get(string6);
                            } else {
                                arrayList2 = new ArrayList();
                            }
                            String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string7 != null) {
                                arrayList3 = (ArrayList) arrayMap3.get(string7);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string8 != null) {
                                arrayList4 = (ArrayList) arrayMap4.get(string8);
                            } else {
                                arrayList4 = new ArrayList();
                            }
                            ArrayMap<String, ArrayList<ScheduleTime>> arrayMap5 = arrayMap4;
                            Plan plan = new Plan();
                            plan.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                            if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                plan.id = null;
                            } else {
                                plan.id = cursorQuery.getString(columnIndexOrThrow2);
                            }
                            plan.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                            plan.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                            if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                plan.startTime = null;
                            } else {
                                plan.startTime = cursorQuery.getString(columnIndexOrThrow5);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                plan.endTime = null;
                            } else {
                                plan.endTime = cursorQuery.getString(columnIndexOrThrow6);
                            }
                            int i7 = i5;
                            if (cursorQuery.isNull(i7)) {
                                plan.duration = null;
                            } else {
                                plan.duration = cursorQuery.getString(i7);
                            }
                            int i8 = i6;
                            if (cursorQuery.isNull(i8)) {
                                plan.locationName = null;
                            } else {
                                plan.locationName = cursorQuery.getString(i8);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                plan.venueId = null;
                            } else {
                                plan.venueId = cursorQuery.getString(columnIndexOrThrow9);
                            }
                            int i9 = i4;
                            if (cursorQuery.isNull(i9)) {
                                plan.tableNumber = null;
                            } else {
                                plan.tableNumber = Integer.valueOf(cursorQuery.getInt(i9));
                            }
                            int i10 = i3;
                            if (cursorQuery.isNull(i10)) {
                                plan.displayDuration = null;
                            } else {
                                plan.displayDuration = cursorQuery.getString(i10);
                            }
                            int i11 = i2;
                            if (cursorQuery.isNull(i11)) {
                                plan.meetingLocation = null;
                            } else {
                                plan.meetingLocation = cursorQuery.getString(i11);
                            }
                            int i12 = i;
                            if (cursorQuery.isNull(i12)) {
                                plan.arriveByTime = null;
                            } else {
                                plan.arriveByTime = cursorQuery.getString(i12);
                            }
                            int i13 = columnIndexOrThrow14;
                            if (cursorQuery.isNull(i13)) {
                                plan.mealPeriodType = null;
                            } else {
                                plan.mealPeriodType = cursorQuery.getString(i13);
                            }
                            int i14 = columnIndexOrThrow15;
                            if (cursorQuery.isNull(i14)) {
                                plan.name = null;
                            } else {
                                plan.name = cursorQuery.getString(i14);
                            }
                            int i15 = columnIndexOrThrow16;
                            plan.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(i15));
                            int i16 = columnIndexOrThrow17;
                            columnIndexOrThrow17 = i16;
                            plan.categories = DBConverters.stringToStringList(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                            if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                plan.scheduleId = null;
                            } else {
                                plan.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                            }
                            columnIndexOrThrow16 = i15;
                            int i17 = columnIndexOrThrow19;
                            plan.type = cursorQuery.getInt(i17);
                            int i18 = columnIndexOrThrow20;
                            plan.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(i18) ? null : cursorQuery.getString(i18)));
                            int i19 = columnIndexOrThrow21;
                            columnIndexOrThrow21 = i19;
                            plan.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(i19)));
                            int i20 = columnIndexOrThrow22;
                            plan.setHasAttire(cursorQuery.getInt(i20) != 0);
                            int i21 = columnIndexOrThrow23;
                            Integer numValueOf = cursorQuery.isNull(i21) ? null : Integer.valueOf(cursorQuery.getInt(i21));
                            if (numValueOf == null) {
                                boolValueOf = null;
                            } else {
                                boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                            }
                            plan.setPortAdventure(boolValueOf);
                            columnIndexOrThrow24 = columnIndexOrThrow24;
                            Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                            if (numValueOf2 == null) {
                                boolValueOf2 = null;
                            } else {
                                boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                            }
                            plan.setDrill(boolValueOf2);
                            plan.setVoyageDays(arrayList);
                            plan.setActivities(arrayList2);
                            plan.setVenues(arrayList3);
                            plan.setScheduleTimes(arrayList4);
                            arrayList5.add(plan);
                            columnIndexOrThrow22 = i20;
                            columnIndexOrThrow19 = i17;
                            columnIndexOrThrow = columnIndexOrThrow;
                            i5 = i7;
                            arrayMap4 = arrayMap5;
                            arrayMap = arrayMap;
                            arrayMap2 = arrayMap2;
                            arrayMap3 = arrayMap3;
                            columnIndexOrThrow23 = i21;
                            columnIndexOrThrow20 = i18;
                            i6 = i8;
                            itineraryItemDao_Impl = this;
                            i4 = i9;
                            i3 = i10;
                            i2 = i11;
                            i = i12;
                            columnIndexOrThrow14 = i13;
                            columnIndexOrThrow15 = i14;
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    itineraryItemDao_Impl.__db.setTransactionSuccessful();
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    itineraryItemDao_Impl.__db.endTransaction();
                    return arrayList5;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                roomSQLiteQuery = roomSQLiteQueryAcquire;
            }
        } catch (Throwable th4) {
            itineraryItemDao_Impl.__db.endTransaction();
            throw th4;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public List<Plan> getMyReminders(final String startDateTime) {
        RoomSQLiteQuery roomSQLiteQuery;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ItineraryItemDao_Impl itineraryItemDao_Impl = this;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ItineraryItem WHERE  STRFTIME(?) < STRFTIME( itineraryDate || ' ' || itineraryStartTime )  ORDER BY itineraryDate ASC,  itineraryStartTime ASC,  type ASC, LOWER(name) ASC,  LOWER(locationName) ASC", 1);
        roomSQLiteQueryAcquire.bindString(1, startDateTime);
        itineraryItemDao_Impl.__db.assertNotSuspendingTransaction();
        itineraryItemDao_Impl.__db.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(itineraryItemDao_Impl.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                    int i = columnIndexOrThrow13;
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                    ArrayMap<String, ArrayList<VoyageDay>> arrayMap = new ArrayMap<>();
                    int i2 = columnIndexOrThrow12;
                    ArrayMap<String, ArrayList<Activity>> arrayMap2 = new ArrayMap<>();
                    int i3 = columnIndexOrThrow11;
                    ArrayMap<String, ArrayList<Venue>> arrayMap3 = new ArrayMap<>();
                    int i4 = columnIndexOrThrow10;
                    ArrayMap<String, ArrayList<ScheduleTime>> arrayMap4 = new ArrayMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string != null && !arrayMap.containsKey(string)) {
                            arrayMap.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string2 != null && !arrayMap2.containsKey(string2)) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                        String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string3 != null && !arrayMap3.containsKey(string3)) {
                            arrayMap3.put(string3, new ArrayList());
                        }
                        String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string4 != null && !arrayMap4.containsKey(string4)) {
                            arrayMap4.put(string4, new ArrayList());
                        }
                        columnIndexOrThrow7 = columnIndexOrThrow7;
                        columnIndexOrThrow8 = columnIndexOrThrow8;
                    }
                    int i5 = columnIndexOrThrow7;
                    int i6 = columnIndexOrThrow8;
                    cursorQuery.moveToPosition(-1);
                    itineraryItemDao_Impl.__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                    itineraryItemDao_Impl.__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                    itineraryItemDao_Impl.__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                    itineraryItemDao_Impl.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                    ArrayList arrayList5 = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string5 != null) {
                                arrayList = (ArrayList) arrayMap.get(string5);
                            } else {
                                arrayList = new ArrayList();
                            }
                            String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string6 != null) {
                                arrayList2 = (ArrayList) arrayMap2.get(string6);
                            } else {
                                arrayList2 = new ArrayList();
                            }
                            String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string7 != null) {
                                arrayList3 = (ArrayList) arrayMap3.get(string7);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string8 != null) {
                                arrayList4 = (ArrayList) arrayMap4.get(string8);
                            } else {
                                arrayList4 = new ArrayList();
                            }
                            ArrayMap<String, ArrayList<ScheduleTime>> arrayMap5 = arrayMap4;
                            Plan plan = new Plan();
                            plan.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                            if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                plan.id = null;
                            } else {
                                plan.id = cursorQuery.getString(columnIndexOrThrow2);
                            }
                            plan.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                            plan.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                            if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                plan.startTime = null;
                            } else {
                                plan.startTime = cursorQuery.getString(columnIndexOrThrow5);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                plan.endTime = null;
                            } else {
                                plan.endTime = cursorQuery.getString(columnIndexOrThrow6);
                            }
                            int i7 = i5;
                            if (cursorQuery.isNull(i7)) {
                                plan.duration = null;
                            } else {
                                plan.duration = cursorQuery.getString(i7);
                            }
                            int i8 = i6;
                            if (cursorQuery.isNull(i8)) {
                                plan.locationName = null;
                            } else {
                                plan.locationName = cursorQuery.getString(i8);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                plan.venueId = null;
                            } else {
                                plan.venueId = cursorQuery.getString(columnIndexOrThrow9);
                            }
                            int i9 = i4;
                            if (cursorQuery.isNull(i9)) {
                                plan.tableNumber = null;
                            } else {
                                plan.tableNumber = Integer.valueOf(cursorQuery.getInt(i9));
                            }
                            int i10 = i3;
                            if (cursorQuery.isNull(i10)) {
                                plan.displayDuration = null;
                            } else {
                                plan.displayDuration = cursorQuery.getString(i10);
                            }
                            int i11 = i2;
                            if (cursorQuery.isNull(i11)) {
                                plan.meetingLocation = null;
                            } else {
                                plan.meetingLocation = cursorQuery.getString(i11);
                            }
                            int i12 = i;
                            if (cursorQuery.isNull(i12)) {
                                plan.arriveByTime = null;
                            } else {
                                plan.arriveByTime = cursorQuery.getString(i12);
                            }
                            int i13 = columnIndexOrThrow14;
                            if (cursorQuery.isNull(i13)) {
                                plan.mealPeriodType = null;
                            } else {
                                plan.mealPeriodType = cursorQuery.getString(i13);
                            }
                            int i14 = columnIndexOrThrow15;
                            if (cursorQuery.isNull(i14)) {
                                plan.name = null;
                            } else {
                                plan.name = cursorQuery.getString(i14);
                            }
                            int i15 = columnIndexOrThrow16;
                            plan.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(i15));
                            int i16 = columnIndexOrThrow17;
                            columnIndexOrThrow17 = i16;
                            plan.categories = DBConverters.stringToStringList(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                            if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                plan.scheduleId = null;
                            } else {
                                plan.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                            }
                            columnIndexOrThrow16 = i15;
                            int i17 = columnIndexOrThrow19;
                            plan.type = cursorQuery.getInt(i17);
                            int i18 = columnIndexOrThrow20;
                            plan.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(i18) ? null : cursorQuery.getString(i18)));
                            int i19 = columnIndexOrThrow21;
                            columnIndexOrThrow21 = i19;
                            plan.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(i19)));
                            columnIndexOrThrow22 = columnIndexOrThrow22;
                            plan.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                            plan.setVoyageDays(arrayList);
                            plan.setActivities(arrayList2);
                            plan.setVenues(arrayList3);
                            plan.setScheduleTimes(arrayList4);
                            arrayList5.add(plan);
                            columnIndexOrThrow19 = i17;
                            columnIndexOrThrow = columnIndexOrThrow;
                            i5 = i7;
                            arrayMap4 = arrayMap5;
                            arrayMap = arrayMap;
                            arrayMap2 = arrayMap2;
                            arrayMap3 = arrayMap3;
                            columnIndexOrThrow20 = i18;
                            i6 = i8;
                            itineraryItemDao_Impl = this;
                            i4 = i9;
                            i3 = i10;
                            i2 = i11;
                            i = i12;
                            columnIndexOrThrow14 = i13;
                            columnIndexOrThrow15 = i14;
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    itineraryItemDao_Impl.__db.setTransactionSuccessful();
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    itineraryItemDao_Impl.__db.endTransaction();
                    return arrayList5;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                roomSQLiteQuery = roomSQLiteQueryAcquire;
            }
        } catch (Throwable th4) {
            itineraryItemDao_Impl.__db.endTransaction();
            throw th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public Plan getNextActivity(String str) {
        RoomSQLiteQuery roomSQLiteQuery;
        Plan plan;
        List<VoyageDay> arrayList;
        List<Activity> arrayList2;
        List<Venue> arrayList3;
        List<ScheduleTime> arrayList4;
        String str2;
        Integer numValueOf;
        Integer num;
        Boolean boolValueOf;
        Integer numValueOf2;
        Integer num2;
        Boolean boolValueOf2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT I.*,  CAST(CASE WHEN A.activityCategories LIKE '%bookable-port-adventures%' THEN 1 ELSE 0 END AS bit) AS portAdventure, CAST(CASE WHEN A.activityCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS bit) AS drill FROM ItineraryItem AS I LEFT OUTER JOIN Activity AS A ON I.itineraryActivityId = A.activityId WHERE STRFTIME(I.itineraryDate || ' ' || I.itineraryStartTime) >= STRFTIME(?)  AND I.type != '2' ORDER BY I.itineraryDate ASC,  I.itineraryStartTime ASC,  I.type ASC, LOWER(I.name) ASC,  LOWER(I.locationName) ASC LIMIT 1", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "portAdventure");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "drill");
                    ArrayMap<String, ArrayList<VoyageDay>> arrayMap = new ArrayMap<>();
                    ArrayMap<String, ArrayList<Activity>> arrayMap2 = new ArrayMap<>();
                    ArrayMap<String, ArrayList<Venue>> arrayMap3 = new ArrayMap<>();
                    ArrayMap<String, ArrayList<ScheduleTime>> arrayMap4 = new ArrayMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string != null && !arrayMap.containsKey(string)) {
                            arrayMap.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string2 != null && !arrayMap2.containsKey(string2)) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                        String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string3 != null && !arrayMap3.containsKey(string3)) {
                            arrayMap3.put(string3, new ArrayList());
                        }
                        String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string4 != null && !arrayMap4.containsKey(string4)) {
                            arrayMap4.put(string4, new ArrayList());
                        }
                        columnIndexOrThrow7 = columnIndexOrThrow7;
                        columnIndexOrThrow8 = columnIndexOrThrow8;
                    }
                    int i = columnIndexOrThrow7;
                    int i2 = columnIndexOrThrow8;
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                    __fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                    __fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                    __fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                    if (cursorQuery.moveToFirst()) {
                        String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string5 != null) {
                            arrayList = (ArrayList) arrayMap.get(string5);
                        } else {
                            arrayList = new ArrayList<>();
                        }
                        String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string6 != null) {
                            arrayList2 = (ArrayList) arrayMap2.get(string6);
                        } else {
                            arrayList2 = new ArrayList<>();
                        }
                        String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string7 != null) {
                            arrayList3 = (ArrayList) arrayMap3.get(string7);
                        } else {
                            arrayList3 = new ArrayList<>();
                        }
                        String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string8 != null) {
                            arrayList4 = (ArrayList) arrayMap4.get(string8);
                        } else {
                            arrayList4 = new ArrayList<>();
                        }
                        Plan plan2 = new Plan();
                        plan2.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            plan2.id = null;
                        } else {
                            plan2.id = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        plan2.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        plan2.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            plan2.startTime = null;
                        } else {
                            plan2.startTime = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow6)) {
                            plan2.endTime = null;
                        } else {
                            plan2.endTime = cursorQuery.getString(columnIndexOrThrow6);
                        }
                        if (cursorQuery.isNull(i)) {
                            plan2.duration = null;
                        } else {
                            plan2.duration = cursorQuery.getString(i);
                        }
                        if (cursorQuery.isNull(i2)) {
                            plan2.locationName = null;
                        } else {
                            plan2.locationName = cursorQuery.getString(i2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow9)) {
                            plan2.venueId = null;
                        } else {
                            plan2.venueId = cursorQuery.getString(columnIndexOrThrow9);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow10)) {
                            plan2.tableNumber = null;
                        } else {
                            plan2.tableNumber = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow11)) {
                            plan2.displayDuration = null;
                        } else {
                            plan2.displayDuration = cursorQuery.getString(columnIndexOrThrow11);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow12)) {
                            plan2.meetingLocation = null;
                        } else {
                            plan2.meetingLocation = cursorQuery.getString(columnIndexOrThrow12);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow13)) {
                            plan2.arriveByTime = null;
                        } else {
                            plan2.arriveByTime = cursorQuery.getString(columnIndexOrThrow13);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow14)) {
                            plan2.mealPeriodType = null;
                        } else {
                            plan2.mealPeriodType = cursorQuery.getString(columnIndexOrThrow14);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow15)) {
                            plan2.name = null;
                        } else {
                            plan2.name = cursorQuery.getString(columnIndexOrThrow15);
                        }
                        plan2.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(columnIndexOrThrow16));
                        plan2.categories = DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                        if (cursorQuery.isNull(columnIndexOrThrow18)) {
                            str2 = null;
                            plan2.scheduleId = null;
                        } else {
                            str2 = null;
                            plan2.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                        }
                        plan2.type = cursorQuery.getInt(columnIndexOrThrow19);
                        plan2.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(columnIndexOrThrow20) ? str2 : cursorQuery.getString(columnIndexOrThrow20)));
                        plan2.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(columnIndexOrThrow21)));
                        plan2.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                        if (cursorQuery.isNull(columnIndexOrThrow23)) {
                            num = str2;
                        } else {
                            numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow23));
                        }
                        if (num == 0) {
                            num = numValueOf;
                            boolValueOf = str2;
                        } else {
                            num = numValueOf;
                            boolValueOf = Boolean.valueOf(num.intValue() != 0);
                        }
                        plan2.setPortAdventure(boolValueOf);
                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                            num2 = str2;
                        } else {
                            numValueOf2 = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                        }
                        if (num2 == 0) {
                            num2 = numValueOf2;
                            boolValueOf2 = str2;
                        } else {
                            num2 = numValueOf2;
                            boolValueOf2 = Boolean.valueOf(num2.intValue() != 0);
                        }
                        plan2.setDrill(boolValueOf2);
                        plan2.setVoyageDays(arrayList);
                        plan2.setActivities(arrayList2);
                        plan2.setVenues(arrayList3);
                        plan2.setScheduleTimes(arrayList4);
                        plan = plan2;
                    } else {
                        plan = null;
                    }
                    this.__db.setTransactionSuccessful();
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    this.__db.endTransaction();
                    return plan;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                roomSQLiteQuery = roomSQLiteQueryAcquire;
            }
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public Plan getDiningRotation(final String startDateTime) {
        RoomSQLiteQuery roomSQLiteQuery;
        Plan plan;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ItineraryItem WHERE  STRFTIME(itineraryDate || ' ' || itineraryEndTime) >= STRFTIME(?)  AND type = '2' ORDER BY itineraryDate ASC,  itineraryStartTime ASC  LIMIT 1", 1);
        roomSQLiteQueryAcquire.bindString(1, startDateTime);
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                    ArrayMap<String, ArrayList<VoyageDay>> arrayMap = new ArrayMap<>();
                    ArrayMap<String, ArrayList<Activity>> arrayMap2 = new ArrayMap<>();
                    ArrayMap<String, ArrayList<Venue>> arrayMap3 = new ArrayMap<>();
                    ArrayMap<String, ArrayList<ScheduleTime>> arrayMap4 = new ArrayMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string != null && !arrayMap.containsKey(string)) {
                            arrayMap.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string2 != null && !arrayMap2.containsKey(string2)) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                        String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string3 != null && !arrayMap3.containsKey(string3)) {
                            arrayMap3.put(string3, new ArrayList());
                        }
                        String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string4 != null && !arrayMap4.containsKey(string4)) {
                            arrayMap4.put(string4, new ArrayList());
                        }
                        columnIndexOrThrow7 = columnIndexOrThrow7;
                        columnIndexOrThrow8 = columnIndexOrThrow8;
                    }
                    int i = columnIndexOrThrow7;
                    int i2 = columnIndexOrThrow8;
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                    __fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                    __fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                    __fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                    if (cursorQuery.moveToFirst()) {
                        String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string5 != null) {
                            arrayList = (ArrayList) arrayMap.get(string5);
                        } else {
                            arrayList = new ArrayList();
                        }
                        String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string6 != null) {
                            arrayList2 = (ArrayList) arrayMap2.get(string6);
                        } else {
                            arrayList2 = new ArrayList();
                        }
                        String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string7 != null) {
                            arrayList3 = (ArrayList) arrayMap3.get(string7);
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string8 != null) {
                            arrayList4 = (ArrayList) arrayMap4.get(string8);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        Plan plan2 = new Plan();
                        plan2.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            plan2.id = null;
                        } else {
                            plan2.id = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        plan2.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        plan2.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            plan2.startTime = null;
                        } else {
                            plan2.startTime = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow6)) {
                            plan2.endTime = null;
                        } else {
                            plan2.endTime = cursorQuery.getString(columnIndexOrThrow6);
                        }
                        if (cursorQuery.isNull(i)) {
                            plan2.duration = null;
                        } else {
                            plan2.duration = cursorQuery.getString(i);
                        }
                        if (cursorQuery.isNull(i2)) {
                            plan2.locationName = null;
                        } else {
                            plan2.locationName = cursorQuery.getString(i2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow9)) {
                            plan2.venueId = null;
                        } else {
                            plan2.venueId = cursorQuery.getString(columnIndexOrThrow9);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow10)) {
                            plan2.tableNumber = null;
                        } else {
                            plan2.tableNumber = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow11)) {
                            plan2.displayDuration = null;
                        } else {
                            plan2.displayDuration = cursorQuery.getString(columnIndexOrThrow11);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow12)) {
                            plan2.meetingLocation = null;
                        } else {
                            plan2.meetingLocation = cursorQuery.getString(columnIndexOrThrow12);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow13)) {
                            plan2.arriveByTime = null;
                        } else {
                            plan2.arriveByTime = cursorQuery.getString(columnIndexOrThrow13);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow14)) {
                            plan2.mealPeriodType = null;
                        } else {
                            plan2.mealPeriodType = cursorQuery.getString(columnIndexOrThrow14);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow15)) {
                            plan2.name = null;
                        } else {
                            plan2.name = cursorQuery.getString(columnIndexOrThrow15);
                        }
                        plan2.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(columnIndexOrThrow16));
                        plan2.categories = DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                        if (cursorQuery.isNull(columnIndexOrThrow18)) {
                            str = null;
                            plan2.scheduleId = null;
                        } else {
                            str = null;
                            plan2.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                        }
                        plan2.type = cursorQuery.getInt(columnIndexOrThrow19);
                        plan2.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(columnIndexOrThrow20) ? str : cursorQuery.getString(columnIndexOrThrow20)));
                        plan2.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(columnIndexOrThrow21)));
                        plan2.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                        plan2.setVoyageDays(arrayList);
                        plan2.setActivities(arrayList2);
                        plan2.setVenues(arrayList3);
                        plan2.setScheduleTimes(arrayList4);
                        plan = plan2;
                    } else {
                        plan = null;
                    }
                    this.__db.setTransactionSuccessful();
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    this.__db.endTransaction();
                    return plan;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                roomSQLiteQuery = roomSQLiteQueryAcquire;
            }
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public LiveData<List<Plan>> getAllByType(final int type) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ItineraryItem WHERE type = ? ORDER BY itineraryDate ASC", 1);
        roomSQLiteQueryAcquire.bindLong(1, type);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"VoyageCalendarDay", "Activity", "Venue", "ScheduleTime", "ItineraryItem"}, true, new Callable<List<Plan>>() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.6
            @Override // java.util.concurrent.Callable
            public List<Plan> call() throws Exception {
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                ArrayList arrayList4;
                AnonymousClass6 anonymousClass6 = this;
                ItineraryItemDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(ItineraryItemDao_Impl.this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                        int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                        int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                        int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                        int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                        int i = columnIndexOrThrow13;
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                        ArrayMap arrayMap = new ArrayMap();
                        int i2 = columnIndexOrThrow12;
                        ArrayMap arrayMap2 = new ArrayMap();
                        int i3 = columnIndexOrThrow11;
                        ArrayMap arrayMap3 = new ArrayMap();
                        int i4 = columnIndexOrThrow10;
                        ArrayMap arrayMap4 = new ArrayMap();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string != null && !arrayMap.containsKey(string)) {
                                arrayMap.put(string, new ArrayList());
                            }
                            String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string2 != null && !arrayMap2.containsKey(string2)) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                            String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string3 != null && !arrayMap3.containsKey(string3)) {
                                arrayMap3.put(string3, new ArrayList());
                            }
                            String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string4 != null && !arrayMap4.containsKey(string4)) {
                                arrayMap4.put(string4, new ArrayList());
                            }
                            columnIndexOrThrow7 = columnIndexOrThrow7;
                            columnIndexOrThrow8 = columnIndexOrThrow8;
                        }
                        int i5 = columnIndexOrThrow7;
                        int i6 = columnIndexOrThrow8;
                        cursorQuery.moveToPosition(-1);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                        ItineraryItemDao_Impl.this.__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                        ItineraryItemDao_Impl.this.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                        ArrayList arrayList5 = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            try {
                                String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                if (string5 != null) {
                                    arrayList = (ArrayList) arrayMap.get(string5);
                                } else {
                                    arrayList = new ArrayList();
                                }
                                String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                if (string6 != null) {
                                    arrayList2 = (ArrayList) arrayMap2.get(string6);
                                } else {
                                    arrayList2 = new ArrayList();
                                }
                                String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                                if (string7 != null) {
                                    arrayList3 = (ArrayList) arrayMap3.get(string7);
                                } else {
                                    arrayList3 = new ArrayList();
                                }
                                String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                if (string8 != null) {
                                    arrayList4 = (ArrayList) arrayMap4.get(string8);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                ArrayMap arrayMap5 = arrayMap4;
                                Plan plan = new Plan();
                                plan.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    plan.id = null;
                                } else {
                                    plan.id = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                plan.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                                plan.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    plan.startTime = null;
                                } else {
                                    plan.startTime = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    plan.endTime = null;
                                } else {
                                    plan.endTime = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                int i7 = i5;
                                if (cursorQuery.isNull(i7)) {
                                    plan.duration = null;
                                } else {
                                    plan.duration = cursorQuery.getString(i7);
                                }
                                int i8 = i6;
                                if (cursorQuery.isNull(i8)) {
                                    plan.locationName = null;
                                } else {
                                    plan.locationName = cursorQuery.getString(i8);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                    plan.venueId = null;
                                } else {
                                    plan.venueId = cursorQuery.getString(columnIndexOrThrow9);
                                }
                                int i9 = i4;
                                if (cursorQuery.isNull(i9)) {
                                    plan.tableNumber = null;
                                } else {
                                    plan.tableNumber = Integer.valueOf(cursorQuery.getInt(i9));
                                }
                                int i10 = i3;
                                if (cursorQuery.isNull(i10)) {
                                    plan.displayDuration = null;
                                } else {
                                    plan.displayDuration = cursorQuery.getString(i10);
                                }
                                int i11 = i2;
                                if (cursorQuery.isNull(i11)) {
                                    plan.meetingLocation = null;
                                } else {
                                    plan.meetingLocation = cursorQuery.getString(i11);
                                }
                                int i12 = i;
                                if (cursorQuery.isNull(i12)) {
                                    plan.arriveByTime = null;
                                } else {
                                    plan.arriveByTime = cursorQuery.getString(i12);
                                }
                                int i13 = columnIndexOrThrow14;
                                if (cursorQuery.isNull(i13)) {
                                    plan.mealPeriodType = null;
                                } else {
                                    plan.mealPeriodType = cursorQuery.getString(i13);
                                }
                                int i14 = columnIndexOrThrow15;
                                if (cursorQuery.isNull(i14)) {
                                    plan.name = null;
                                } else {
                                    plan.name = cursorQuery.getString(i14);
                                }
                                int i15 = columnIndexOrThrow16;
                                plan.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(i15));
                                int i16 = columnIndexOrThrow17;
                                columnIndexOrThrow17 = i16;
                                plan.categories = DBConverters.stringToStringList(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                                if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                    plan.scheduleId = null;
                                } else {
                                    plan.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                                }
                                columnIndexOrThrow16 = i15;
                                int i17 = columnIndexOrThrow19;
                                plan.type = cursorQuery.getInt(i17);
                                int i18 = columnIndexOrThrow20;
                                plan.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(i18) ? null : cursorQuery.getString(i18)));
                                int i19 = columnIndexOrThrow21;
                                columnIndexOrThrow21 = i19;
                                plan.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(i19)));
                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                plan.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                                plan.setVoyageDays(arrayList);
                                plan.setActivities(arrayList2);
                                plan.setVenues(arrayList3);
                                plan.setScheduleTimes(arrayList4);
                                arrayList5.add(plan);
                                columnIndexOrThrow19 = i17;
                                columnIndexOrThrow = columnIndexOrThrow;
                                i5 = i7;
                                arrayMap4 = arrayMap5;
                                arrayMap = arrayMap;
                                arrayMap2 = arrayMap2;
                                arrayMap3 = arrayMap3;
                                columnIndexOrThrow20 = i18;
                                i6 = i8;
                                anonymousClass6 = this;
                                i4 = i9;
                                i3 = i10;
                                i2 = i11;
                                i = i12;
                                columnIndexOrThrow14 = i13;
                                columnIndexOrThrow15 = i14;
                            } catch (Throwable th) {
                                th = th;
                                cursorQuery.close();
                                throw th;
                            }
                        }
                        ItineraryItemDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        ItineraryItemDao_Impl.this.__db.endTransaction();
                        return arrayList5;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    ItineraryItemDao_Impl.this.__db.endTransaction();
                    throw th3;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public Plan getByScheduleId(final String scheduleTimeId) {
        RoomSQLiteQuery roomSQLiteQuery;
        Plan plan;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ItineraryItem WHERE itineraryScheduleId = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, scheduleTimeId);
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                    ArrayMap<String, ArrayList<VoyageDay>> arrayMap = new ArrayMap<>();
                    ArrayMap<String, ArrayList<Activity>> arrayMap2 = new ArrayMap<>();
                    ArrayMap<String, ArrayList<Venue>> arrayMap3 = new ArrayMap<>();
                    ArrayMap<String, ArrayList<ScheduleTime>> arrayMap4 = new ArrayMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string != null && !arrayMap.containsKey(string)) {
                            arrayMap.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string2 != null && !arrayMap2.containsKey(string2)) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                        String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string3 != null && !arrayMap3.containsKey(string3)) {
                            arrayMap3.put(string3, new ArrayList());
                        }
                        String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string4 != null && !arrayMap4.containsKey(string4)) {
                            arrayMap4.put(string4, new ArrayList());
                        }
                        columnIndexOrThrow7 = columnIndexOrThrow7;
                        columnIndexOrThrow8 = columnIndexOrThrow8;
                    }
                    int i = columnIndexOrThrow7;
                    int i2 = columnIndexOrThrow8;
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                    __fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                    __fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                    __fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                    if (cursorQuery.moveToFirst()) {
                        String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        if (string5 != null) {
                            arrayList = (ArrayList) arrayMap.get(string5);
                        } else {
                            arrayList = new ArrayList();
                        }
                        String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string6 != null) {
                            arrayList2 = (ArrayList) arrayMap2.get(string6);
                        } else {
                            arrayList2 = new ArrayList();
                        }
                        String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                        if (string7 != null) {
                            arrayList3 = (ArrayList) arrayMap3.get(string7);
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        if (string8 != null) {
                            arrayList4 = (ArrayList) arrayMap4.get(string8);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        Plan plan2 = new Plan();
                        plan2.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            plan2.id = null;
                        } else {
                            plan2.id = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        plan2.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        plan2.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            plan2.startTime = null;
                        } else {
                            plan2.startTime = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow6)) {
                            plan2.endTime = null;
                        } else {
                            plan2.endTime = cursorQuery.getString(columnIndexOrThrow6);
                        }
                        if (cursorQuery.isNull(i)) {
                            plan2.duration = null;
                        } else {
                            plan2.duration = cursorQuery.getString(i);
                        }
                        if (cursorQuery.isNull(i2)) {
                            plan2.locationName = null;
                        } else {
                            plan2.locationName = cursorQuery.getString(i2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow9)) {
                            plan2.venueId = null;
                        } else {
                            plan2.venueId = cursorQuery.getString(columnIndexOrThrow9);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow10)) {
                            plan2.tableNumber = null;
                        } else {
                            plan2.tableNumber = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow11)) {
                            plan2.displayDuration = null;
                        } else {
                            plan2.displayDuration = cursorQuery.getString(columnIndexOrThrow11);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow12)) {
                            plan2.meetingLocation = null;
                        } else {
                            plan2.meetingLocation = cursorQuery.getString(columnIndexOrThrow12);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow13)) {
                            plan2.arriveByTime = null;
                        } else {
                            plan2.arriveByTime = cursorQuery.getString(columnIndexOrThrow13);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow14)) {
                            plan2.mealPeriodType = null;
                        } else {
                            plan2.mealPeriodType = cursorQuery.getString(columnIndexOrThrow14);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow15)) {
                            plan2.name = null;
                        } else {
                            plan2.name = cursorQuery.getString(columnIndexOrThrow15);
                        }
                        plan2.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(columnIndexOrThrow16));
                        plan2.categories = DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                        if (cursorQuery.isNull(columnIndexOrThrow18)) {
                            str = null;
                            plan2.scheduleId = null;
                        } else {
                            str = null;
                            plan2.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                        }
                        plan2.type = cursorQuery.getInt(columnIndexOrThrow19);
                        plan2.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(columnIndexOrThrow20) ? str : cursorQuery.getString(columnIndexOrThrow20)));
                        plan2.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(columnIndexOrThrow21)));
                        plan2.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                        plan2.setVoyageDays(arrayList);
                        plan2.setActivities(arrayList2);
                        plan2.setVenues(arrayList3);
                        plan2.setScheduleTimes(arrayList4);
                        plan = plan2;
                    } else {
                        plan = null;
                    }
                    this.__db.setTransactionSuccessful();
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    this.__db.endTransaction();
                    return plan;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                roomSQLiteQuery = roomSQLiteQueryAcquire;
            }
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public LiveData<Plan> getNextActivityLiveData(final String startDateTime) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT I.*,  CAST(CASE WHEN A.activityCategories LIKE '%bookable-port-adventures%' THEN 1 ELSE 0 END AS bit) AS portAdventure, CAST(CASE WHEN A.activityCategories LIKE '%muster-drill%' THEN 1 ELSE 0 END AS bit) AS drill FROM ItineraryItem AS I LEFT OUTER JOIN Activity AS A ON I.itineraryActivityId = A.activityId WHERE STRFTIME(I.itineraryDate || ' ' || I.itineraryStartTime) >= STRFTIME(?)  AND I.type != '2' ORDER BY I.itineraryDate ASC,  I.itineraryStartTime ASC,  I.type ASC, LOWER(I.name) ASC,  LOWER(I.locationName) ASC LIMIT 1", 1);
        roomSQLiteQueryAcquire.bindString(1, startDateTime);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"VoyageCalendarDay", "Activity", "Venue", "ScheduleTime", "ItineraryItem"}, true, new Callable<Plan>() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.8
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public Plan call() throws Exception {
                Plan plan;
                List<VoyageDay> arrayList;
                List<Activity> arrayList2;
                List<Venue> arrayList3;
                List<ScheduleTime> arrayList4;
                String str;
                Integer numValueOf;
                Integer num;
                Boolean boolValueOf;
                Integer numValueOf2;
                Integer num2;
                Boolean boolValueOf2;
                ItineraryItemDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(ItineraryItemDao_Impl.this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                        int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                        int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                        int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                        int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                        int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "portAdventure");
                        int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "drill");
                        ArrayMap arrayMap = new ArrayMap();
                        ArrayMap arrayMap2 = new ArrayMap();
                        ArrayMap arrayMap3 = new ArrayMap();
                        ArrayMap arrayMap4 = new ArrayMap();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string != null && !arrayMap.containsKey(string)) {
                                arrayMap.put(string, new ArrayList());
                            }
                            String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string2 != null && !arrayMap2.containsKey(string2)) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                            String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string3 != null && !arrayMap3.containsKey(string3)) {
                                arrayMap3.put(string3, new ArrayList());
                            }
                            String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string4 != null && !arrayMap4.containsKey(string4)) {
                                arrayMap4.put(string4, new ArrayList());
                            }
                            columnIndexOrThrow7 = columnIndexOrThrow7;
                            columnIndexOrThrow8 = columnIndexOrThrow8;
                        }
                        int i = columnIndexOrThrow7;
                        int i2 = columnIndexOrThrow8;
                        cursorQuery.moveToPosition(-1);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                        ItineraryItemDao_Impl.this.__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                        ItineraryItemDao_Impl.this.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                        if (cursorQuery.moveToFirst()) {
                            String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string5 != null) {
                                arrayList = (ArrayList) arrayMap.get(string5);
                            } else {
                                arrayList = new ArrayList<>();
                            }
                            String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string6 != null) {
                                arrayList2 = (ArrayList) arrayMap2.get(string6);
                            } else {
                                arrayList2 = new ArrayList<>();
                            }
                            String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string7 != null) {
                                arrayList3 = (ArrayList) arrayMap3.get(string7);
                            } else {
                                arrayList3 = new ArrayList<>();
                            }
                            String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string8 != null) {
                                arrayList4 = (ArrayList) arrayMap4.get(string8);
                            } else {
                                arrayList4 = new ArrayList<>();
                            }
                            Plan plan2 = new Plan();
                            plan2.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                            if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                plan2.id = null;
                            } else {
                                plan2.id = cursorQuery.getString(columnIndexOrThrow2);
                            }
                            plan2.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                            plan2.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                            if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                plan2.startTime = null;
                            } else {
                                plan2.startTime = cursorQuery.getString(columnIndexOrThrow5);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                plan2.endTime = null;
                            } else {
                                plan2.endTime = cursorQuery.getString(columnIndexOrThrow6);
                            }
                            if (cursorQuery.isNull(i)) {
                                plan2.duration = null;
                            } else {
                                plan2.duration = cursorQuery.getString(i);
                            }
                            if (cursorQuery.isNull(i2)) {
                                plan2.locationName = null;
                            } else {
                                plan2.locationName = cursorQuery.getString(i2);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                plan2.venueId = null;
                            } else {
                                plan2.venueId = cursorQuery.getString(columnIndexOrThrow9);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                plan2.tableNumber = null;
                            } else {
                                plan2.tableNumber = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                plan2.displayDuration = null;
                            } else {
                                plan2.displayDuration = cursorQuery.getString(columnIndexOrThrow11);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                plan2.meetingLocation = null;
                            } else {
                                plan2.meetingLocation = cursorQuery.getString(columnIndexOrThrow12);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                plan2.arriveByTime = null;
                            } else {
                                plan2.arriveByTime = cursorQuery.getString(columnIndexOrThrow13);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow14)) {
                                plan2.mealPeriodType = null;
                            } else {
                                plan2.mealPeriodType = cursorQuery.getString(columnIndexOrThrow14);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow15)) {
                                plan2.name = null;
                            } else {
                                plan2.name = cursorQuery.getString(columnIndexOrThrow15);
                            }
                            plan2.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(columnIndexOrThrow16));
                            plan2.categories = DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                            if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                str = null;
                                plan2.scheduleId = null;
                            } else {
                                str = null;
                                plan2.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                            }
                            plan2.type = cursorQuery.getInt(columnIndexOrThrow19);
                            plan2.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(columnIndexOrThrow20) ? str : cursorQuery.getString(columnIndexOrThrow20)));
                            plan2.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(columnIndexOrThrow21)));
                            plan2.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                            if (cursorQuery.isNull(columnIndexOrThrow23)) {
                                num = str;
                            } else {
                                numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow23));
                            }
                            if (num == 0) {
                                num = numValueOf;
                                boolValueOf = str;
                            } else {
                                num = numValueOf;
                                boolValueOf = Boolean.valueOf(num.intValue() != 0);
                            }
                            plan2.setPortAdventure(boolValueOf);
                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                num2 = str;
                            } else {
                                numValueOf2 = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                            }
                            if (num2 == 0) {
                                num2 = numValueOf2;
                                boolValueOf2 = str;
                            } else {
                                num2 = numValueOf2;
                                boolValueOf2 = Boolean.valueOf(num2.intValue() != 0);
                            }
                            plan2.setDrill(boolValueOf2);
                            plan2.setVoyageDays(arrayList);
                            plan2.setActivities(arrayList2);
                            plan2.setVenues(arrayList3);
                            plan2.setScheduleTimes(arrayList4);
                            plan = plan2;
                        } else {
                            plan = null;
                        }
                        ItineraryItemDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        ItineraryItemDao_Impl.this.__db.endTransaction();
                        return plan;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ItineraryItemDao_Impl.this.__db.endTransaction();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public LiveData<Plan> getDiningRotationLiveData(final String startDateTime) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ItineraryItem WHERE  STRFTIME(itineraryDate || ' ' || itineraryEndTime) >= STRFTIME(?)  AND type = '2' ORDER BY itineraryDate ASC,  itineraryStartTime ASC  LIMIT 1", 1);
        roomSQLiteQueryAcquire.bindString(1, startDateTime);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"VoyageCalendarDay", "Activity", "Venue", "ScheduleTime", "ItineraryItem"}, true, new Callable<Plan>() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Plan call() throws Exception {
                Plan plan;
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                ArrayList arrayList4;
                String str;
                ItineraryItemDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(ItineraryItemDao_Impl.this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                        int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                        int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                        int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                        int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                        ArrayMap arrayMap = new ArrayMap();
                        ArrayMap arrayMap2 = new ArrayMap();
                        ArrayMap arrayMap3 = new ArrayMap();
                        ArrayMap arrayMap4 = new ArrayMap();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string != null && !arrayMap.containsKey(string)) {
                                arrayMap.put(string, new ArrayList());
                            }
                            String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string2 != null && !arrayMap2.containsKey(string2)) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                            String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string3 != null && !arrayMap3.containsKey(string3)) {
                                arrayMap3.put(string3, new ArrayList());
                            }
                            String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string4 != null && !arrayMap4.containsKey(string4)) {
                                arrayMap4.put(string4, new ArrayList());
                            }
                            columnIndexOrThrow7 = columnIndexOrThrow7;
                            columnIndexOrThrow8 = columnIndexOrThrow8;
                        }
                        int i = columnIndexOrThrow7;
                        int i2 = columnIndexOrThrow8;
                        cursorQuery.moveToPosition(-1);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                        ItineraryItemDao_Impl.this.__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                        ItineraryItemDao_Impl.this.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                        if (cursorQuery.moveToFirst()) {
                            String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string5 != null) {
                                arrayList = (ArrayList) arrayMap.get(string5);
                            } else {
                                arrayList = new ArrayList();
                            }
                            String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string6 != null) {
                                arrayList2 = (ArrayList) arrayMap2.get(string6);
                            } else {
                                arrayList2 = new ArrayList();
                            }
                            String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string7 != null) {
                                arrayList3 = (ArrayList) arrayMap3.get(string7);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string8 != null) {
                                arrayList4 = (ArrayList) arrayMap4.get(string8);
                            } else {
                                arrayList4 = new ArrayList();
                            }
                            Plan plan2 = new Plan();
                            plan2.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                            if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                plan2.id = null;
                            } else {
                                plan2.id = cursorQuery.getString(columnIndexOrThrow2);
                            }
                            plan2.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                            plan2.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                            if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                plan2.startTime = null;
                            } else {
                                plan2.startTime = cursorQuery.getString(columnIndexOrThrow5);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                plan2.endTime = null;
                            } else {
                                plan2.endTime = cursorQuery.getString(columnIndexOrThrow6);
                            }
                            if (cursorQuery.isNull(i)) {
                                plan2.duration = null;
                            } else {
                                plan2.duration = cursorQuery.getString(i);
                            }
                            if (cursorQuery.isNull(i2)) {
                                plan2.locationName = null;
                            } else {
                                plan2.locationName = cursorQuery.getString(i2);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                plan2.venueId = null;
                            } else {
                                plan2.venueId = cursorQuery.getString(columnIndexOrThrow9);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                plan2.tableNumber = null;
                            } else {
                                plan2.tableNumber = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                plan2.displayDuration = null;
                            } else {
                                plan2.displayDuration = cursorQuery.getString(columnIndexOrThrow11);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                plan2.meetingLocation = null;
                            } else {
                                plan2.meetingLocation = cursorQuery.getString(columnIndexOrThrow12);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                plan2.arriveByTime = null;
                            } else {
                                plan2.arriveByTime = cursorQuery.getString(columnIndexOrThrow13);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow14)) {
                                plan2.mealPeriodType = null;
                            } else {
                                plan2.mealPeriodType = cursorQuery.getString(columnIndexOrThrow14);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow15)) {
                                plan2.name = null;
                            } else {
                                plan2.name = cursorQuery.getString(columnIndexOrThrow15);
                            }
                            plan2.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(columnIndexOrThrow16));
                            plan2.categories = DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                            if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                str = null;
                                plan2.scheduleId = null;
                            } else {
                                str = null;
                                plan2.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                            }
                            plan2.type = cursorQuery.getInt(columnIndexOrThrow19);
                            plan2.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(columnIndexOrThrow20) ? str : cursorQuery.getString(columnIndexOrThrow20)));
                            plan2.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(columnIndexOrThrow21)));
                            plan2.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                            plan2.setVoyageDays(arrayList);
                            plan2.setActivities(arrayList2);
                            plan2.setVenues(arrayList3);
                            plan2.setScheduleTimes(arrayList4);
                            plan = plan2;
                        } else {
                            plan = null;
                        }
                        ItineraryItemDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        ItineraryItemDao_Impl.this.__db.endTransaction();
                        return plan;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ItineraryItemDao_Impl.this.__db.endTransaction();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.db.dao.ItineraryItemDao
    public LiveData<Plan> getByVenueIdLiveData(final String venueId, final String eventName, final String currentShipDate) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ItineraryItem WHERE  itineraryVenuedId = ? AND name = ? AND itineraryDate = ? ORDER BY itineraryDate ASC,  itineraryStartTime ASC  LIMIT 1", 3);
        roomSQLiteQueryAcquire.bindString(1, venueId);
        roomSQLiteQueryAcquire.bindString(2, eventName);
        roomSQLiteQueryAcquire.bindString(3, currentShipDate);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"VoyageCalendarDay", "Activity", "Venue", "ScheduleTime", "ItineraryItem"}, true, new Callable<Plan>() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Plan call() throws Exception {
                Plan plan;
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                ArrayList arrayList4;
                String str;
                ItineraryItemDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(ItineraryItemDao_Impl.this.__db, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryIncrementalId");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryActivityId");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDate");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndDate");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryStartTime");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryEndTime");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryDuration");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "locationName");
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryVenuedId");
                        int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tableNumber");
                        int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayDuration");
                        int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "meetingLocation");
                        int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arriveByTime");
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mealPeriodType");
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guests");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "itineraryScheduleId");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reminderTimes");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctas");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasAttire");
                        ArrayMap arrayMap = new ArrayMap();
                        ArrayMap arrayMap2 = new ArrayMap();
                        ArrayMap arrayMap3 = new ArrayMap();
                        ArrayMap arrayMap4 = new ArrayMap();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string != null && !arrayMap.containsKey(string)) {
                                arrayMap.put(string, new ArrayList());
                            }
                            String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string2 != null && !arrayMap2.containsKey(string2)) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                            String string3 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string3 != null && !arrayMap3.containsKey(string3)) {
                                arrayMap3.put(string3, new ArrayList());
                            }
                            String string4 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string4 != null && !arrayMap4.containsKey(string4)) {
                                arrayMap4.put(string4, new ArrayList());
                            }
                            columnIndexOrThrow7 = columnIndexOrThrow7;
                            columnIndexOrThrow8 = columnIndexOrThrow8;
                        }
                        int i = columnIndexOrThrow7;
                        int i2 = columnIndexOrThrow8;
                        cursorQuery.moveToPosition(-1);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
                        ItineraryItemDao_Impl.this.__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap2);
                        ItineraryItemDao_Impl.this.__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap3);
                        ItineraryItemDao_Impl.this.__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap4);
                        if (cursorQuery.moveToFirst()) {
                            String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            if (string5 != null) {
                                arrayList = (ArrayList) arrayMap.get(string5);
                            } else {
                                arrayList = new ArrayList();
                            }
                            String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            if (string6 != null) {
                                arrayList2 = (ArrayList) arrayMap2.get(string6);
                            } else {
                                arrayList2 = new ArrayList();
                            }
                            String string7 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            if (string7 != null) {
                                arrayList3 = (ArrayList) arrayMap3.get(string7);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            String string8 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            if (string8 != null) {
                                arrayList4 = (ArrayList) arrayMap4.get(string8);
                            } else {
                                arrayList4 = new ArrayList();
                            }
                            Plan plan2 = new Plan();
                            plan2.incrementalId = cursorQuery.getInt(columnIndexOrThrow);
                            if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                plan2.id = null;
                            } else {
                                plan2.id = cursorQuery.getString(columnIndexOrThrow2);
                            }
                            plan2.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                            plan2.setEndDate(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                            if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                plan2.startTime = null;
                            } else {
                                plan2.startTime = cursorQuery.getString(columnIndexOrThrow5);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                plan2.endTime = null;
                            } else {
                                plan2.endTime = cursorQuery.getString(columnIndexOrThrow6);
                            }
                            if (cursorQuery.isNull(i)) {
                                plan2.duration = null;
                            } else {
                                plan2.duration = cursorQuery.getString(i);
                            }
                            if (cursorQuery.isNull(i2)) {
                                plan2.locationName = null;
                            } else {
                                plan2.locationName = cursorQuery.getString(i2);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                plan2.venueId = null;
                            } else {
                                plan2.venueId = cursorQuery.getString(columnIndexOrThrow9);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                plan2.tableNumber = null;
                            } else {
                                plan2.tableNumber = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                plan2.displayDuration = null;
                            } else {
                                plan2.displayDuration = cursorQuery.getString(columnIndexOrThrow11);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                plan2.meetingLocation = null;
                            } else {
                                plan2.meetingLocation = cursorQuery.getString(columnIndexOrThrow12);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                plan2.arriveByTime = null;
                            } else {
                                plan2.arriveByTime = cursorQuery.getString(columnIndexOrThrow13);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow14)) {
                                plan2.mealPeriodType = null;
                            } else {
                                plan2.mealPeriodType = cursorQuery.getString(columnIndexOrThrow14);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow15)) {
                                plan2.name = null;
                            } else {
                                plan2.name = cursorQuery.getString(columnIndexOrThrow15);
                            }
                            plan2.guests = GuestTypeConverter.stringToGuestList(cursorQuery.getString(columnIndexOrThrow16));
                            plan2.categories = DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                            if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                str = null;
                                plan2.scheduleId = null;
                            } else {
                                str = null;
                                plan2.scheduleId = cursorQuery.getString(columnIndexOrThrow18);
                            }
                            plan2.type = cursorQuery.getInt(columnIndexOrThrow19);
                            plan2.setReminderTimes(DBConverters.stringToLongArray(cursorQuery.isNull(columnIndexOrThrow20) ? str : cursorQuery.getString(columnIndexOrThrow20)));
                            plan2.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(columnIndexOrThrow21)));
                            plan2.setHasAttire(cursorQuery.getInt(columnIndexOrThrow22) != 0);
                            plan2.setVoyageDays(arrayList);
                            plan2.setActivities(arrayList2);
                            plan2.setVenues(arrayList3);
                            plan2.setScheduleTimes(arrayList4);
                            plan = plan2;
                        } else {
                            plan = null;
                        }
                        ItineraryItemDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        ItineraryItemDao_Impl.this.__db.endTransaction();
                        return plan;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ItineraryItemDao_Impl.this.__db.endTransaction();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(final ArrayMap<String, ArrayList<VoyageDay>> _map) {
        ArrayList arrayList;
        Weather.Temperature temperature;
        Weather.Temperature temperature2;
        Weather weather;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            RelationUtil.recursiveFetchArrayMap(_map, true, new Function1() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay$0((ArrayMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `voyageDay_primaryKey`,`voyageDay_id`,`voyageDay_day`,`voyageDay_date`,`voyageDay_port_id`,`voyageDay_eveningAttire`,`voyageDay_allAshore_time`,`voyageDay_allAboard_time`,`voyageDay_embarkationDay`,`voyageDay_debarkationDay`,`voyageDay_portDay`,`voyageDay_seaDay`,`voyageDay_weather_description`,`voyageDay_weather_sunrise_time`,`voyageDay_weather_sunset_time`,`voyageDay_weather_high_temperature_fahrenheit`,`voyageDay_weather_high_temperature_celsius`,`voyageDay_weather_low_temperature_fahrenheit`,`voyageDay_weather_low_temperature_celsius` FROM `VoyageCalendarDay` WHERE `voyageDay_date` IN (");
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
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "voyageDay_date");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.isNull(columnIndex) ? null : cursorQuery.getString(columnIndex);
                if (string != null && (arrayList = (ArrayList) _map.get(string)) != null) {
                    if (cursorQuery.isNull(12) && cursorQuery.isNull(13) && cursorQuery.isNull(14) && cursorQuery.isNull(15) && cursorQuery.isNull(16) && cursorQuery.isNull(17) && cursorQuery.isNull(18)) {
                        weather = null;
                    } else {
                        if (cursorQuery.isNull(15) && cursorQuery.isNull(16)) {
                            temperature = null;
                        } else {
                            temperature = new Weather.Temperature();
                            temperature.setFahrenheit(cursorQuery.getInt(15));
                            temperature.setCelsius(cursorQuery.getInt(16));
                        }
                        if (cursorQuery.isNull(17) && cursorQuery.isNull(18)) {
                            temperature2 = null;
                        } else {
                            temperature2 = new Weather.Temperature();
                            temperature2.setFahrenheit(cursorQuery.getInt(17));
                            temperature2.setCelsius(cursorQuery.getInt(18));
                        }
                        weather = new Weather();
                        weather.setDescription(cursorQuery.isNull(12) ? null : cursorQuery.getString(12));
                        weather.setSunriseTimeStr(cursorQuery.isNull(13) ? null : cursorQuery.getString(13));
                        weather.setSunsetTimeStr(cursorQuery.isNull(14) ? null : cursorQuery.getString(14));
                        weather.setHighTemperature(temperature);
                        weather.setLowTemperature(temperature2);
                    }
                    VoyageDay voyageDay = new VoyageDay();
                    voyageDay.setPrimaryKey(cursorQuery.getInt(0));
                    voyageDay.setId(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                    voyageDay.setDay(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                    voyageDay.setDateStr(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                    voyageDay.setPortId(cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                    voyageDay.setEveningAttire(cursorQuery.isNull(5) ? null : cursorQuery.getString(5));
                    voyageDay.setAllAshoreTimeStr(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                    voyageDay.setAllAboardTimeStr(cursorQuery.isNull(7) ? null : cursorQuery.getString(7));
                    voyageDay.setEmbarkationDay(cursorQuery.getInt(8) != 0);
                    voyageDay.setDebarkationDay(cursorQuery.getInt(9) != 0);
                    voyageDay.setPortDay(cursorQuery.getInt(10) != 0);
                    voyageDay.setSeaDay(cursorQuery.getInt(11) != 0);
                    voyageDay.setWeather(weather);
                    arrayList.add(voyageDay);
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$__fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay$0(ArrayMap arrayMap) {
        __fetchRelationshipVoyageCalendarDayAscomDisneyCruiseDisneycruiseModelVoyageDay(arrayMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(final ArrayMap<String, ArrayList<Activity>> _map) {
        Icon icon;
        Thumbnail thumbnail;
        HeroImage heroImage;
        IconContentImage iconContentImage;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            RelationUtil.recursiveFetchArrayMap(_map, true, new Function1() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity$1((ArrayMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `activityId`,`activityName`,`activityType`,`activityDescription`,`activityCategories`,`activitySchedules`,`activityicon_id`,`activityicon_title`,`activityicon_hex_code`,`activitythumbnail_url`,`activityhero_image_url` FROM `Activity` WHERE `activityId` IN (");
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
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "activityId");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList arrayList = (ArrayList) _map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    if (cursorQuery.isNull(6) && cursorQuery.isNull(7) && cursorQuery.isNull(8) && cursorQuery.isNull(9) && cursorQuery.isNull(10)) {
                        iconContentImage = null;
                    } else {
                        if (cursorQuery.isNull(6) && cursorQuery.isNull(7) && cursorQuery.isNull(8)) {
                            icon = null;
                        } else {
                            icon = new Icon();
                            icon.setId(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                            icon.setTitle(cursorQuery.isNull(7) ? null : cursorQuery.getString(7));
                            icon.setHexCharacter(cursorQuery.isNull(8) ? null : cursorQuery.getString(8));
                        }
                        if (cursorQuery.isNull(9)) {
                            thumbnail = null;
                        } else {
                            thumbnail = new Thumbnail();
                            thumbnail.setUrl(cursorQuery.isNull(9) ? null : cursorQuery.getString(9));
                        }
                        if (cursorQuery.isNull(10)) {
                            heroImage = null;
                        } else {
                            heroImage = new HeroImage();
                            heroImage.setUrl(cursorQuery.isNull(10) ? null : cursorQuery.getString(10));
                        }
                        iconContentImage = new IconContentImage();
                        iconContentImage.setIcon(icon);
                        iconContentImage.setThumbnail(thumbnail);
                        iconContentImage.setHero(heroImage);
                    }
                    Activity activity = new Activity();
                    activity.setId(cursorQuery.getString(0));
                    activity.setName(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                    activity.setType(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                    activity.setDescription(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                    activity.setCategories(DBConverters.stringToStringList(cursorQuery.isNull(4) ? null : cursorQuery.getString(4)));
                    activity.setSchedules(ScheduleTypeConverter.stringToScheduleList(cursorQuery.getString(5)));
                    activity.setImages(iconContentImage);
                    arrayList.add(activity);
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$__fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity$1(ArrayMap arrayMap) {
        __fetchRelationshipActivityAscomDisneyCruiseDisneycruiseModelActivity(arrayMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(final ArrayMap<String, ArrayList<Venue>> _map) {
        Icon icon;
        Thumbnail thumbnail;
        HeroImage heroImage;
        IconContentImage iconContentImage;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            RelationUtil.recursiveFetchArrayMap(_map, true, new Function1() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue$2((ArrayMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `venueId`,`venueName`,`venueDescription`,`venueType`,`area`,`onShip`,`mainDining`,`roomService`,`venueCategories`,`ctas`,`venueicon_id`,`venueicon_title`,`venueicon_hex_code`,`venuethumbnail_url`,`venuehero_image_url` FROM `Venue` WHERE `venueId` IN (");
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
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "venueId");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList arrayList = (ArrayList) _map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    if (cursorQuery.isNull(10) && cursorQuery.isNull(11) && cursorQuery.isNull(12) && cursorQuery.isNull(13) && cursorQuery.isNull(14)) {
                        iconContentImage = null;
                    } else {
                        if (cursorQuery.isNull(10) && cursorQuery.isNull(11) && cursorQuery.isNull(12)) {
                            icon = null;
                        } else {
                            icon = new Icon();
                            icon.setId(cursorQuery.isNull(10) ? null : cursorQuery.getString(10));
                            icon.setTitle(cursorQuery.isNull(11) ? null : cursorQuery.getString(11));
                            icon.setHexCharacter(cursorQuery.isNull(12) ? null : cursorQuery.getString(12));
                        }
                        if (cursorQuery.isNull(13)) {
                            thumbnail = null;
                        } else {
                            thumbnail = new Thumbnail();
                            thumbnail.setUrl(cursorQuery.isNull(13) ? null : cursorQuery.getString(13));
                        }
                        if (cursorQuery.isNull(14)) {
                            heroImage = null;
                        } else {
                            heroImage = new HeroImage();
                            heroImage.setUrl(cursorQuery.isNull(14) ? null : cursorQuery.getString(14));
                        }
                        iconContentImage = new IconContentImage();
                        iconContentImage.setIcon(icon);
                        iconContentImage.setThumbnail(thumbnail);
                        iconContentImage.setHero(heroImage);
                    }
                    Venue venue = new Venue();
                    venue.setId(cursorQuery.getString(0));
                    venue.setName(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                    venue.setDescription(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                    venue.setType(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                    venue.setArea(cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                    venue.setOnShip(cursorQuery.getInt(5) != 0);
                    venue.setMainDining(cursorQuery.getInt(6) != 0);
                    venue.setRoomService(cursorQuery.getInt(7) != 0);
                    venue.setCategories(DBConverters.stringToStringList(cursorQuery.isNull(8) ? null : cursorQuery.getString(8)));
                    venue.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(9)));
                    venue.setImages(iconContentImage);
                    arrayList.add(venue);
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$__fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue$2(ArrayMap arrayMap) {
        __fetchRelationshipVenueAscomDisneyCruiseDisneycruiseModelVenue(arrayMap);
        return Unit.INSTANCE;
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
            RelationUtil.recursiveFetchArrayMap(_map, true, new Function1() { // from class: com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime$3((ArrayMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `scheduleTimeIncrementalId`,`scheduleTimeId`,`scheduleTimeActivityId`,`scheduleTimeVenueId`,`date`,`startTime`,`endTime`,`duration`,`meetingLocation`,`arriveByTime`,`displayDuration`,`displayAgeGroup`,`displayHours`,`displayCategoryName`,`mealPeriod`,`mealPeriodType`,`scheduleCategories`,`menus`,`favorite`,`hasMenu`,`roomService`,`venueIdDateHashCode`,`favoriteFromTravelWith`,`synced`,`isPreAssignedSeating` FROM `ScheduleTime` WHERE `scheduleTimeId` IN (");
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
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "scheduleTimeId");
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
    public /* synthetic */ Unit lambda$__fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime$3(ArrayMap arrayMap) {
        __fetchRelationshipScheduleTimeAscomDisneyCruiseDisneycruiseModelScheduleTime(arrayMap);
        return Unit.INSTANCE;
    }
}
