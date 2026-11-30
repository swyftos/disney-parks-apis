package com.disney.dpep_database.util.objects;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b+\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0014\u0010\"\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0014\u0010$\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0014\u0010&\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0014\u0010(\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0014\u0010*\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0014\u0010,\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0014\u0010.\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007¨\u00060"}, d2 = {"Lcom/disney/dpep_database/util/objects/FacilityConstants;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ID", C4Constants.LogDomain.DEFAULT, "getID", "()Ljava/lang/String;", "CLOSED", "getCLOSED", "PARK_HOURS", "getPARK_HOURS", "PRIVATE_EVENTS", "getPRIVATE_EVENTS", "REFURBISHMENTS", "getREFURBISHMENTS", "FACILITY", "getFACILITY", "FACILITIES", "getFACILITIES", "FACILITY_ID", "getFACILITY_ID", "FACILITY_SCHEDULES", "getFACILITY_SCHEDULES", "MEAL_PERIODS", "getMEAL_PERIODS", "SCHEDULES", "getSCHEDULES", "STATUS", "getSTATUS", "OPERATING_STATUS", "getOPERATING_STATUS", "WAIT_TIME", "getWAIT_TIME", "SINGLE_RAIDER", "getSINGLE_RAIDER", "SCHEDULE_TYPE", "getSCHEDULE_TYPE", "START_TIME", "getSTART_TIME", "END_TIME", "getEND_TIME", "DAY", "getDAY", "MONTH", "getMONTH", "YEAR", "getYEAR", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FacilityConstants {

    @NotNull
    public static final FacilityConstants INSTANCE = new FacilityConstants();

    @NotNull
    private static final String ID = MethodChannelParams.ID;

    @NotNull
    private static final String CLOSED = "closed";

    @NotNull
    private static final String PARK_HOURS = "parkHours";

    @NotNull
    private static final String PRIVATE_EVENTS = "privateEvents";

    @NotNull
    private static final String REFURBISHMENTS = "refurbishments";

    @NotNull
    private static final String FACILITY = "facility";

    @NotNull
    private static final String FACILITIES = "facilities";

    @NotNull
    private static final String FACILITY_ID = MethodChannelParams.FACILITY_ID;

    @NotNull
    private static final String FACILITY_SCHEDULES = "facilitySchedules";

    @NotNull
    private static final String MEAL_PERIODS = "mealPeriods";

    @NotNull
    private static final String SCHEDULES = "schedules";

    @NotNull
    private static final String STATUS = UXProxyConstants.SemanticAction.STATUS_KEY;

    @NotNull
    private static final String OPERATING_STATUS = "operatingStatus";

    @NotNull
    private static final String WAIT_TIME = "waitTime";

    @NotNull
    private static final String SINGLE_RAIDER = "singleRider";

    @NotNull
    private static final String SCHEDULE_TYPE = "scheduleType";

    @NotNull
    private static final String START_TIME = "startTime";

    @NotNull
    private static final String END_TIME = "endTime";

    @NotNull
    private static final String DAY = "day";

    @NotNull
    private static final String MONTH = "month";

    @NotNull
    private static final String YEAR = "year";

    private FacilityConstants() {
    }

    @NotNull
    public final String getCLOSED() {
        return CLOSED;
    }

    @NotNull
    public final String getDAY() {
        return DAY;
    }

    @NotNull
    public final String getEND_TIME() {
        return END_TIME;
    }

    @NotNull
    public final String getFACILITIES() {
        return FACILITIES;
    }

    @NotNull
    public final String getFACILITY() {
        return FACILITY;
    }

    @NotNull
    public final String getFACILITY_ID() {
        return FACILITY_ID;
    }

    @NotNull
    public final String getFACILITY_SCHEDULES() {
        return FACILITY_SCHEDULES;
    }

    @NotNull
    public final String getID() {
        return ID;
    }

    @NotNull
    public final String getMEAL_PERIODS() {
        return MEAL_PERIODS;
    }

    @NotNull
    public final String getMONTH() {
        return MONTH;
    }

    @NotNull
    public final String getOPERATING_STATUS() {
        return OPERATING_STATUS;
    }

    @NotNull
    public final String getPARK_HOURS() {
        return PARK_HOURS;
    }

    @NotNull
    public final String getPRIVATE_EVENTS() {
        return PRIVATE_EVENTS;
    }

    @NotNull
    public final String getREFURBISHMENTS() {
        return REFURBISHMENTS;
    }

    @NotNull
    public final String getSCHEDULES() {
        return SCHEDULES;
    }

    @NotNull
    public final String getSCHEDULE_TYPE() {
        return SCHEDULE_TYPE;
    }

    @NotNull
    public final String getSINGLE_RAIDER() {
        return SINGLE_RAIDER;
    }

    @NotNull
    public final String getSTART_TIME() {
        return START_TIME;
    }

    @NotNull
    public final String getSTATUS() {
        return STATUS;
    }

    @NotNull
    public final String getWAIT_TIME() {
        return WAIT_TIME;
    }

    @NotNull
    public final String getYEAR() {
        return YEAR;
    }
}
