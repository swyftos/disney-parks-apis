package com.disney.dpep_database.util.serializers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.FacilityConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/dpep_database/util/serializers/ScheduleSerializer;", "Lcom/google/gson/JsonSerializer;", "Lcom/disney/wdpro/facility/model/Schedule;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "schedule", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/JsonSerializationContext;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/google/gson/JsonElement;", "serialize", "(Lcom/disney/wdpro/facility/model/Schedule;Ljava/lang/reflect/Type;Lcom/google/gson/JsonSerializationContext;)Lcom/google/gson/JsonElement;", "Lcom/disney/wdpro/commons/x;", "Companion", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ScheduleSerializer implements JsonSerializer<Schedule> {

    @NotNull
    public static final String IOS_DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";

    @NotNull
    public static final String ISO_8601_FORMAT = "yyyy-MM-dd'T'HH:mm:ssX";

    @NotNull
    private final x time;

    public ScheduleSerializer(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    @NotNull
    public JsonElement serialize(@Nullable Schedule schedule, @Nullable Type typeOfSrc, @Nullable JsonSerializationContext context) {
        JsonObject jsonObject = new JsonObject();
        if (schedule != null) {
            String strH = this.time.h(new Date(schedule.getStartDate()), IOS_DATE_TIME_FORMAT);
            String strH2 = this.time.h(new Date(schedule.getEndDate()), IOS_DATE_TIME_FORMAT);
            FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
            jsonObject.addProperty(facilityConstants.getFACILITY_ID(), schedule.getFacilityId());
            jsonObject.addProperty(facilityConstants.getSCHEDULE_TYPE(), schedule.getType().getType());
            jsonObject.addProperty(facilityConstants.getSTART_TIME(), strH);
            jsonObject.addProperty(facilityConstants.getEND_TIME(), strH2);
        }
        return jsonObject;
    }
}
