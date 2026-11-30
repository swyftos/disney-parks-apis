package com.disney.wdpro.facility.dao;

import android.database.sqlite.SQLiteDatabase;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.database.DisneyDatabase;
import com.disney.wdpro.database.DisneySqlStatement;
import com.disney.wdpro.database.DisneySqliteOpenHelperWrapper;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.facility.dto.ScheduleEntryDTO;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class ScheduleUpdateDAO {
    private static final String BLOCK_OUT_DELETE_WHERE_CLAUSE = "date LIKE '%s' and type NOT IN(%s)";
    private static final String DUPLICATE_TABLE_SQL = "INSERT INTO %s SELECT * FROM %s";
    private static final String FACILITIES_DELETE_WHERE_CLAUSE = "startTime between ? and ? and facilityId in (select id from facilities where type not in ('theme-park', 'water-park', 'Entertainment-Venue', 'resort', 'land') and (ancestor_theme_park = ? or ancestor_water_park = ? or ancestor_entertainment_venue = ? or ancestor_resort = ?))";
    private static final String FROM_DATA_DELETE_WHERE_CLAUSE = "date >= ?";
    private static final String OLD_DATA_DELETE_WHERE_CLAUSE = "startTime < ?";
    private static final String PARKHOURS_DELETE_WHERE_CLAUSE = "startTime between ? and ? and facilityId in (select id from facilities where type in ('theme-park', 'water-park', 'Entertainment-Venue', 'resort', 'land'))";
    private static final String RANGE_DATA_DELETE_WHERE_CLAUSE = "date >= ? and date <= ?";
    private DisneySqliteOpenHelperWrapper databaseHelper;
    private DisneySqlStatement insertScheduleStatement;
    private static final String UPDATE_SCHED_DML = "insert or replace into " + TableDefinition.Tables.TEMP_SCHEDULES.name + "(type, date, startTime, endTime, facilityId) values (?,?,?,?,?)";
    private static final Schedule.ScheduleType[] NON_BLOCK_OUT_TYPES = {Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT, Schedule.ScheduleType.EXTRA_MAGIC_HOURS, Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING, Schedule.ScheduleType.ALL_DAY_EVENT, Schedule.ScheduleType.REFURBISHMENT, Schedule.ScheduleType.CLOSED, Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT, Schedule.ScheduleType.NON_EVENT_DAY, Schedule.ScheduleType.PERFORMANCE_TIME};

    @Inject
    public ScheduleUpdateDAO(DisneySqliteOpenHelperWrapper disneySqliteOpenHelperWrapper) {
        this.databaseHelper = disneySqliteOpenHelperWrapper;
    }

    private DisneySqlStatement getInsertStatement() {
        if (this.insertScheduleStatement == null) {
            this.insertScheduleStatement = this.databaseHelper.getWritableDatabase().compileStatement(UPDATE_SCHED_DML);
        }
        return this.insertScheduleStatement;
    }

    public void commit() {
        DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
        if (writableDatabase.inTransaction()) {
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int deleteAllSchedules() {
        DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
        String str = TableDefinition.Tables.TEMP_SCHEDULES.name;
        String[] strArr = new String[0];
        return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.delete(str, null, strArr) : NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str, null, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int deleteBlockOutDates(String str, String str2, Time time) {
        SimpleDateFormat serviceDateFormatter = time.getServiceDateFormatter();
        SimpleDateFormat simpleDateFormatCreateFormatter = time.createFormatter("yyyy-MM");
        try {
            String strJoin = Joiner.on(",").join(Iterables.transform(Arrays.asList(NON_BLOCK_OUT_TYPES), new Function<Schedule.ScheduleType, String>() { // from class: com.disney.wdpro.facility.dao.ScheduleUpdateDAO.1
                @Override // com.google.common.base.Function
                public String apply(Schedule.ScheduleType scheduleType) {
                    return "'" + scheduleType.getType() + "'";
                }
            }));
            Date date = serviceDateFormatter.parse(str);
            Date date2 = serviceDateFormatter.parse(str2);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            int iDelete = 0;
            do {
                try {
                    String str3 = simpleDateFormatCreateFormatter.format(calendar.getTime()) + "-%";
                    DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
                    String str4 = TableDefinition.Tables.TEMP_SCHEDULES.name;
                    String str5 = String.format(BLOCK_OUT_DELETE_WHERE_CLAUSE, str3, strJoin);
                    String[] strArr = new String[0];
                    iDelete += !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.delete(str4, str5, strArr) : NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str4, str5, strArr);
                    calendar.add(2, 1);
                } catch (ParseException unused) {
                    return iDelete;
                }
            } while (simpleDateFormatCreateFormatter.format(calendar.getTime()).compareTo(simpleDateFormatCreateFormatter.format(date2)) <= 0);
            return iDelete;
        } catch (ParseException unused2) {
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int deleteOldSchedules() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -2);
        long timeInMillis = calendar.getTimeInMillis();
        DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
        String str = TableDefinition.Tables.TEMP_SCHEDULES.name;
        String[] strArr = {Long.toString(timeInMillis)};
        return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.delete(str, OLD_DATA_DELETE_WHERE_CLAUSE, strArr) : NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str, OLD_DATA_DELETE_WHERE_CLAUSE, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deleteRangeData(String str, long j, long j2, boolean z) {
        if (z) {
            DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
            String str2 = TableDefinition.Tables.TEMP_SCHEDULES.name;
            String[] strArr = {Long.toString(j), Long.toString(j2)};
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str2, PARKHOURS_DELETE_WHERE_CLAUSE, strArr);
                return;
            } else {
                writableDatabase.delete(str2, PARKHOURS_DELETE_WHERE_CLAUSE, strArr);
                return;
            }
        }
        DisneyDatabase writableDatabase2 = this.databaseHelper.getWritableDatabase();
        String str3 = TableDefinition.Tables.TEMP_SCHEDULES.name;
        String[] strArr2 = {Long.toString(j), Long.toString(j2), str, str, str, str};
        if (writableDatabase2 instanceof SQLiteDatabase) {
            NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase2, str3, FACILITIES_DELETE_WHERE_CLAUSE, strArr2);
        } else {
            writableDatabase2.delete(str3, FACILITIES_DELETE_WHERE_CLAUSE, strArr2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int deleteRangeSchedules(String str, String str2) {
        if (str2 != null) {
            DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
            String str3 = TableDefinition.Tables.TEMP_SCHEDULES.name;
            String[] strArr = {str, str2};
            return !(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.delete(str3, RANGE_DATA_DELETE_WHERE_CLAUSE, strArr) : NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str3, RANGE_DATA_DELETE_WHERE_CLAUSE, strArr);
        }
        DisneyDatabase writableDatabase2 = this.databaseHelper.getWritableDatabase();
        String str4 = TableDefinition.Tables.TEMP_SCHEDULES.name;
        String[] strArr2 = {str};
        return !(writableDatabase2 instanceof SQLiteDatabase) ? writableDatabase2.delete(str4, FROM_DATA_DELETE_WHERE_CLAUSE, strArr2) : NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase2, str4, FROM_DATA_DELETE_WHERE_CLAUSE, strArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void endUpdateProcess() {
        DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
        startTransaction();
        TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
        String str = scheduleTable.name;
        String[] strArr = new String[0];
        if (writableDatabase instanceof SQLiteDatabase) {
            NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str, null, strArr);
        } else {
            writableDatabase.delete(str, null, strArr);
        }
        String str2 = scheduleTable.name;
        TableDefinition.ScheduleTable scheduleTable2 = TableDefinition.Tables.TEMP_SCHEDULES;
        writableDatabase.compileStatement(String.format(DUPLICATE_TABLE_SQL, str2, scheduleTable2.name)).execute();
        String str3 = scheduleTable2.name;
        String[] strArr2 = new String[0];
        if (writableDatabase instanceof SQLiteDatabase) {
            NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str3, null, strArr2);
        } else {
            writableDatabase.delete(str3, null, strArr2);
        }
        commit();
        if (this.insertScheduleStatement != null) {
            this.insertScheduleStatement = null;
        }
    }

    public void startTransaction() {
        try {
            try {
                this.databaseHelper.getWritableDatabase().beginTransaction();
                this.databaseHelper.getWritableDatabase().setTransactionSuccessful();
            } catch (Exception e) {
                e.fillInStackTrace();
            }
        } finally {
            this.databaseHelper.getWritableDatabase().endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startUpdateProcess() {
        DisneyDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
        startTransaction();
        TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.TEMP_SCHEDULES;
        String str = scheduleTable.name;
        String[] strArr = new String[0];
        if (writableDatabase instanceof SQLiteDatabase) {
            NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str, null, strArr);
        } else {
            writableDatabase.delete(str, null, strArr);
        }
        writableDatabase.compileStatement(String.format(DUPLICATE_TABLE_SQL, scheduleTable.name, TableDefinition.Tables.SCHEDULES.name)).execute();
        commit();
    }

    public void updateSchedule(String str, ScheduleEntryDTO scheduleEntryDTO, String str2) {
        DisneySqlStatement insertStatement = getInsertStatement();
        insertStatement.clearBindings();
        insertStatement.bindString(1, scheduleEntryDTO.getType());
        insertStatement.bindString(2, scheduleEntryDTO.getDate());
        insertStatement.bindLong(3, scheduleEntryDTO.getStartTimeEpoc(str2));
        insertStatement.bindLong(4, scheduleEntryDTO.getEndTimeEpoc(str2));
        insertStatement.bindString(5, str);
        insertStatement.execute();
    }

    public void updateSchedule(String str, String str2, String str3, long j, long j2) {
        DisneySqlStatement insertStatement = getInsertStatement();
        insertStatement.clearBindings();
        insertStatement.bindString(1, str2);
        insertStatement.bindString(2, str3);
        insertStatement.bindLong(3, j);
        insertStatement.bindLong(4, j2);
        insertStatement.bindString(5, str);
        insertStatement.execute();
    }
}
