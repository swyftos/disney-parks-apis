package com.disney.wdpro.ticketsandpasses.couchbase;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.g;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.util.f;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.ui.managers.ParkHoursScheduleRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/couchbase/CBParkHoursScheduleDAO;", "Lcom/disney/wdpro/ticketsandpasses/ui/managers/ParkHoursScheduleRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "calendarScheduleChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Ljava/util/Date;", "date", "", "type", "", "Lcom/disney/wdpro/facility/model/Schedule;", "getSchedulesForType", "(Ljava/util/Date;Ljava/lang/String;)Ljava/util/List;", "findParkHours", "(Ljava/util/Date;)Ljava/util/List;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "CalendarDeserializerForType", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class CBParkHoursScheduleDAO implements ParkHoursScheduleRepository {

    @NotNull
    private static final String DATE_FORMATTER = "dd-MM";

    @NotNull
    private static final String PARK_HOURS_PROPERTY = "parkHours";

    @NotNull
    private final i calendarScheduleChannel;

    @NotNull
    private final w database;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/couchbase/CBParkHoursScheduleDAO$CalendarDeserializerForType;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "", "type", "<init>", "(Ljava/lang/String;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "map", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/String;", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    private static final class CalendarDeserializerForType implements b0<Schedule> {

        @NotNull
        private final String type;

        public CalendarDeserializerForType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            this.type = str;
        }

        @NotNull
        public List<Schedule> deserialize(@NotNull ObjectMapper objectMapper, @NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            Object objConvertValue = objectMapper.convertValue(map.get(this.type), new TypeReference<List<? extends Schedule>>() { // from class: com.disney.wdpro.ticketsandpasses.couchbase.CBParkHoursScheduleDAO$CalendarDeserializerForType$deserialize$schedules$1
            });
            Intrinsics.checkNotNullExpressionValue(objConvertValue, "convertValue(...)");
            return (List) objConvertValue;
        }
    }

    public CBParkHoursScheduleDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "calendarScheduleChannel");
        this.database = wVar;
        this.calendarScheduleChannel = iVar;
    }

    private final List<Schedule> getSchedulesForType(Date date, String type) {
        Collection defaultCollection = this.database.H().getDefaultCollection();
        if (defaultCollection == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(PARK_HOURS_PROPERTY)}).from(DataSource.collection(defaultCollection)).where(f.a(this.database, this.calendarScheduleChannel).and(Expression.property(TicketsAndPassesConstants.KEY_ID).equalTo(Expression.string(new SimpleDateFormat(DATE_FORMATTER, Locale.US).format(date)))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new g(where, (Class) null, new CalendarDeserializerForType(type), (Long) null, 10, (DefaultConstructorMarker) null);
    }

    @NotNull
    public List<Schedule> findParkHours(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return getSchedulesForType(date, PARK_HOURS_PROPERTY);
    }
}
