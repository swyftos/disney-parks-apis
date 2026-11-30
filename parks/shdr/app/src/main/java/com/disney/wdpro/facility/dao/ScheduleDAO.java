package com.disney.wdpro.facility.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.Lists;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
@NBSInstrumented
public class ScheduleDAO {
    private DisneySqliteOpenHelper databaseHelper;
    private Time time;

    @Inject
    public ScheduleDAO(DisneySqliteOpenHelper disneySqliteOpenHelper, Time time) {
        this.databaseHelper = disneySqliteOpenHelper;
        this.time = time;
    }

    private Schedule cursorToSchedule(Cursor cursor) {
        Schedule.Builder builderId = new Schedule.Builder().id(cursor.getInt(cursor.getColumnIndex("_id")));
        TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
        return builderId.date(parseDate(scheduleTable.COLUMN_DATE.getString(cursor))).type(Schedule.ScheduleType.findByType(scheduleTable.COLUMN_TYPE.getString(cursor))).startDate(scheduleTable.COLUMN_START_TIME.getLong(cursor).longValue()).endDate(scheduleTable.COLUMN_END_TIME.getLong(cursor).longValue()).facilityId(scheduleTable.COLUMN_FACILITY_ID.getString(cursor)).build();
    }

    private List<Schedule> find(String str, String[] strArr, String str2, String str3, String str4) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        try {
            SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
            TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
            String str5 = scheduleTable.name;
            String[] strArr2 = {"_id", scheduleTable.COLUMN_TYPE.getColumnName(), scheduleTable.COLUMN_DATE.getColumnName(), scheduleTable.COLUMN_START_TIME.getColumnName(), scheduleTable.COLUMN_END_TIME.getColumnName(), scheduleTable.COLUMN_FACILITY_ID.getColumnName()};
            Cursor cursorQuery = readableDatabase == null ? readableDatabase.query(str5, strArr2, str, strArr, str2, str3, str4) : NBSSQLiteInstrumentation.query(readableDatabase, str5, strArr2, str, strArr, str2, str3, str4);
            while (cursorQuery.moveToNext()) {
                arrayListNewArrayList.add(cursorToSchedule(cursorQuery));
            }
            cursorQuery.close();
            return arrayListNewArrayList;
        } catch (IllegalStateException e) {
            e.fillInStackTrace();
            return arrayListNewArrayList;
        }
    }

    private Date parseDate(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return this.time.getServiceDateFormatter().parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    public List<Schedule> findAll() {
        return find(null, null, null, null, null);
    }

    public List<Schedule> findByFacilityId(String str) {
        return find(TableDefinition.Tables.SCHEDULES.COLUMN_FACILITY_ID.getColumnName() + "=?", new String[]{str}, null, null, null);
    }

    public List<Schedule> findByFacilityIdAndDate(String str, String str2) {
        StringBuilder sb = new StringBuilder(25);
        TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
        sb.append(scheduleTable.COLUMN_FACILITY_ID.getColumnName());
        sb.append("=? and ");
        sb.append(scheduleTable.COLUMN_DATE.getColumnName());
        sb.append("=?");
        return find(sb.toString(), new String[]{str, str2}, null, null, null);
    }

    public List<Schedule> findByFacilityIdAndDate(String str, String str2, long j) {
        StringBuilder sb = new StringBuilder(25);
        TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
        sb.append(scheduleTable.COLUMN_FACILITY_ID.getColumnName());
        sb.append("=? and ");
        sb.append(scheduleTable.COLUMN_DATE.getColumnName());
        sb.append("=? and ");
        sb.append(scheduleTable.COLUMN_START_TIME.getColumnName());
        sb.append("<=? and ");
        sb.append(scheduleTable.COLUMN_END_TIME.getColumnName());
        sb.append(">=?");
        return find(sb.toString(), new String[]{str, str2, Long.toString(j), Long.toString(j)}, null, null, null);
    }

    public List<Schedule> findByFacilityIdAndDate(String str, Date date) {
        String strValueOf = String.valueOf(date.getTime() / 1000);
        StringBuilder sb = new StringBuilder();
        TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
        sb.append(scheduleTable.COLUMN_FACILITY_ID.getColumnName());
        sb.append("=? and date(");
        sb.append(scheduleTable.COLUMN_START_TIME.getColumnName());
        sb.append("/1000,'unixepoch') = date(?,'unixepoch')");
        return find(sb.toString(), new String[]{str, strValueOf}, null, null, null);
    }

    public List<Schedule> findByScheduleDate(String str) {
        return find(TableDefinition.Tables.SCHEDULES.COLUMN_DATE.getColumnName() + "= ?", new String[]{str}, null, null, null);
    }

    public List<Schedule> findByScheduleType(Schedule.ScheduleType scheduleType) {
        return find(TableDefinition.Tables.SCHEDULES.COLUMN_TYPE.getColumnName() + "=?", new String[]{scheduleType.getType()}, null, null, null);
    }

    public List<Schedule> findByScheduleType(Schedule.ScheduleType scheduleType, Date date, Date date2) {
        StringBuilder sb = new StringBuilder();
        TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
        sb.append(scheduleTable.COLUMN_TYPE.getColumnName());
        sb.append("=? and ");
        sb.append(scheduleTable.COLUMN_START_TIME.getColumnName());
        sb.append(" between ? and ?");
        return find(sb.toString(), new String[]{scheduleType.getType(), Long.toString(date.getTime()), Long.toString(date2.getTime())}, null, null, null);
    }
}
