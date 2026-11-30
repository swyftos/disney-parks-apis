package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.facility.dto.TodayScheduleDocument;
import com.disney.wdpro.facility.model.CalendarFacilitySchedules;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 42\u00020\u0001:\u0004+\u001f\u001d-B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\"2\u0006\u0010\u0017\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b*\u0010)J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010)J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/dash/dao/s0;", "Loo/e0;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/dash/couchbase/i;", "todayScheduleChannel", "calendarScheduleChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "deserializer", "", "i", "(Lcom/disney/wdpro/dash/couchbase/b0;)Ljava/util/List;", "Lcom/disney/wdpro/dash/g;", "j", "(Lcom/disney/wdpro/dash/couchbase/b0;)Lcom/disney/wdpro/dash/g;", "Ljava/util/Date;", DineHybridActivity.BUNDLE_DATE, "", "type", "l", "(Ljava/util/Date;Ljava/lang/String;)Ljava/util/List;", "Lcom/couchbase/lite/Query;", "k", "()Lcom/couchbase/lite/Query;", "a", "()Ljava/util/List;", "d", "()Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "", "f", "(Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/util/List;", "facilityId", "g", "(Ljava/lang/String;)Ljava/util/List;", "findParkHours", "(Ljava/util/Date;)Ljava/util/List;", "e", "b", "Lcom/disney/wdpro/facility/model/CalendarFacilitySchedules;", "c", "(Ljava/util/Date;)Lcom/disney/wdpro/dash/g;", "h", "(Ljava/lang/String;Ljava/util/Date;)Ljava/util/List;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBScheduleDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBScheduleDAO.kt\ncom/disney/wdpro/dash/dao/CBScheduleDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,173:1\n23#2:174\n*S KotlinDebug\n*F\n+ 1 CBScheduleDAO.kt\ncom/disney/wdpro/dash/dao/CBScheduleDAO\n*L\n96#1:174\n*E\n"})
public final class s0 implements oo.e0 {

    @NotNull
    private static final String DATE_FORMATTER = "dd-MM";

    @NotNull
    private static final SelectResult.As FACILITIES_SELECT_PROPERTY;

    @NotNull
    private static final String FACILITY_SCHEDULES_PROPERTY = "facilitySchedules";

    @NotNull
    private static final String PARK_HOURS_PROPERTY = "parkHours";

    @NotNull
    private static final String PRIVATE_EVENTS_PROPERTY = "privateEvents";

    @NotNull
    private static final String REFURBISHMENT_PROPERTY = "refurbishments";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i calendarScheduleChannel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i todayScheduleChannel;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dash/dao/s0$a;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "", "type", "<init>", "(Ljava/lang/String;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "map", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a implements com.disney.wdpro.dash.couchbase.b0<Schedule> {

        @NotNull
        private final String type;

        /* JADX INFO: renamed from: com.disney.wdpro.dash.dao.s0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/disney/wdpro/dash/dao/s0$a$a", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "Lcom/disney/wdpro/facility/model/Schedule;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0025a extends TypeReference<List<? extends Schedule>> {
            C0025a() {
            }
        }

        public a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            this.type = str;
        }

        @Override // com.disney.wdpro.dash.couchbase.b0
        @NotNull
        public List<Schedule> deserialize(@NotNull ObjectMapper objectMapper, @NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            Object objConvertValue = objectMapper.convertValue(map.get(this.type), new C0025a());
            Intrinsics.checkNotNullExpressionValue(objConvertValue, "convertValue(...)");
            return (List) objConvertValue;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dash/dao/s0$c;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "", "facilityId", "<init>", "(Ljava/lang/String;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "map", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class c implements com.disney.wdpro.dash.couchbase.b0<Schedule> {

        @NotNull
        private final String facilityId;

        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u000020\u0012,\u0012*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u00060\u0001¨\u0006\u0007"}, d2 = {"com/disney/wdpro/dash/dao/s0$c$a", "Lcom/fasterxml/jackson/core/type/TypeReference;", "Ljava/util/HashMap;", "", "", "Lcom/disney/wdpro/facility/model/Schedule;", "Lkotlin/collections/HashMap;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends TypeReference<HashMap<String, List<? extends Schedule>>> {
            a() {
            }
        }

        public c(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "facilityId");
            this.facilityId = str;
        }

        @Override // com.disney.wdpro.dash.couchbase.b0
        @NotNull
        public List<Schedule> deserialize(@NotNull ObjectMapper objectMapper, @NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            List<Schedule> list = (List) ((HashMap) objectMapper.convertValue(map.get(s0.FACILITY_SCHEDULES_PROPERTY), new a())).get(this.facilityId);
            return list == null ? CollectionsKt.emptyList() : list;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dash/dao/s0$d;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "", "facilityId", "<init>", "(Ljava/lang/String;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "map", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class d implements com.disney.wdpro.dash.couchbase.b0<Schedule> {

        @Nullable
        private final String facilityId;

        public d(@Nullable String str) {
            this.facilityId = str;
        }

        @Override // com.disney.wdpro.dash.couchbase.b0
        @NotNull
        public List<Schedule> deserialize(@NotNull ObjectMapper objectMapper, @NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            TodayScheduleDocument todayScheduleDocument = (TodayScheduleDocument) objectMapper.convertValue(map, TodayScheduleDocument.class);
            String str = this.facilityId;
            List<Schedule> schedules = (str == null || str.length() == 0) ? todayScheduleDocument.getSchedules() : todayScheduleDocument.getSchedules(this.facilityId);
            Intrinsics.checkNotNullExpressionValue(schedules, "getSchedules(...)");
            return schedules;
        }

        public /* synthetic */ d(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    static {
        SelectResult.As asProperty = SelectResult.property("facilities");
        Intrinsics.checkNotNullExpressionValue(asProperty, "property(...)");
        FACILITIES_SELECT_PROPERTY = asProperty;
    }

    public s0(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.commons.x xVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(iVar, "todayScheduleChannel");
        Intrinsics.checkNotNullParameter(iVar2, "calendarScheduleChannel");
        this.database = wVar;
        this.time = xVar;
        this.todayScheduleChannel = iVar;
        this.calendarScheduleChannel = iVar2;
    }

    private final List<Schedule> i(com.disney.wdpro.dash.couchbase.b0<Schedule> deserializer) {
        return new com.disney.wdpro.dash.couchbase.g(k(), null, deserializer, null, 10, null);
    }

    private final com.disney.wdpro.dash.g<Schedule> j(com.disney.wdpro.dash.couchbase.b0<Schedule> deserializer) {
        return new com.disney.wdpro.dash.couchbase.g(k(), null, deserializer, null, 10, null);
    }

    private final Query k() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            collectionA = this.database.H().getDefaultCollection();
            Intrinsics.checkNotNullExpressionValue(collectionA, "getDefaultCollection(...)");
        }
        Where where = QueryBuilder.select(new SelectResult[]{FACILITIES_SELECT_PROPERTY}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.todayScheduleChannel));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return where;
    }

    private final List<Schedule> l(Date date, String type) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(PARK_HOURS_PROPERTY), SelectResult.property(REFURBISHMENT_PROPERTY), SelectResult.property(PRIVATE_EVENTS_PROPERTY)}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.calendarScheduleChannel).and(Expression.property("id").equalTo(Expression.string(this.time.h(date, DATE_FORMATTER)))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, null, new a(type), null, 10, null);
    }

    @NotNull
    public List<Schedule> a() {
        String str = null;
        return i(new d(str, 1, str));
    }

    @NotNull
    public List<Schedule> b(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
        return l(date, REFURBISHMENT_PROPERTY);
    }

    @NotNull
    public com.disney.wdpro.dash.g<CalendarFacilitySchedules> c(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.calendarScheduleChannel).and(Expression.property("id").equalTo(Expression.string(this.time.h(date, DATE_FORMATTER)))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, CalendarFacilitySchedules.class, new com.disney.wdpro.dash.util.j(CalendarFacilitySchedules.class), null, 8, null);
    }

    @NotNull
    public com.disney.wdpro.dash.g<Schedule> d() {
        String str = null;
        return j(new d(str, 1, str));
    }

    @NotNull
    public List<Schedule> e(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
        return l(date, PRIVATE_EVENTS_PROPERTY);
    }

    @NotNull
    public List<Schedule> f(@NotNull Facility.FacilityDataType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new ArrayList();
        }
        Where where = QueryBuilder.select(new SelectResult[]{FACILITIES_SELECT_PROPERTY}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.todayScheduleChannel).and(Expression.property("id").equalTo(Expression.string(type.getType()))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        String str = null;
        return new com.disney.wdpro.dash.couchbase.g(where, null, new d(str, 1, str), null, 10, null);
    }

    @NotNull
    public List<Schedule> findParkHours(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
        return l(date, PARK_HOURS_PROPERTY);
    }

    @NotNull
    public List<Schedule> g(@Nullable String facilityId) {
        return i(new d(facilityId));
    }

    @NotNull
    public List<Schedule> h(@NotNull String facilityId, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(FACILITY_SCHEDULES_PROPERTY)}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.calendarScheduleChannel).and(Expression.property("id").equalTo(Expression.string(this.time.h(date, DATE_FORMATTER)))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, null, new c(facilityId), null, 10, null);
    }
}
