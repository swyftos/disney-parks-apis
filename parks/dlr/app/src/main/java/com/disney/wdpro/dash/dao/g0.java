package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.Schedule;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u000b\u0018\u0000  2\u00020\u0001:\u0002\u0017\u001bB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\f2\n\u0010\u000f\u001a\u00060\u000eR\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dash/dao/g0;", "Lyn/z;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dash/couchbase/i;", "calendarChannel", "Lyn/l;", "facilityRepository", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dash/couchbase/i;Lyn/l;)V", "Ljava/util/Calendar;", DineCrashHelper.DINE_RESERVATION_DATE, "Lcom/disney/wdpro/dash/dao/g0$b;", "mealPeriodDeserializer", "", "Lcom/disney/wdpro/facility/model/MealPeriod;", "g", "(Ljava/util/Calendar;Lcom/disney/wdpro/dash/dao/g0$b;)Ljava/util/List;", "", "facilityId", "", "a", "(Ljava/lang/String;)Ljava/util/List;", "c", "(Ljava/lang/String;Ljava/util/Calendar;)Ljava/util/List;", "b", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lyn/l;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g0 implements yn.z {

    @NotNull
    private static final String MEAL_PERIODS_PROPERTY = "mealPeriods";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i calendarChannel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final yn.l facilityRepository;

    @NotNull
    private final com.disney.wdpro.commons.x time;
    private static final Pattern entityPattern = Pattern.compile(AnalyticsContextData.SEMICOLON_SYMBOL);

    @Inject
    public g0(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.commons.x xVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull yn.l lVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(iVar, "calendarChannel");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        this.database = wVar;
        this.time = xVar;
        this.calendarChannel = iVar;
        this.facilityRepository = lVar;
    }

    private final List<MealPeriod> g(Calendar date, b mealPeriodDeserializer) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return CollectionsKt.emptyList();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(MEAL_PERIODS_PROPERTY)}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.calendarChannel).and(Expression.property("id").equalTo(Expression.string(this.time.h(date.getTime(), "dd-MM")))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, null, mealPeriodDeserializer, null, 10, null);
    }

    @NotNull
    public List<MealPeriod> a(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new ArrayList();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(MEAL_PERIODS_PROPERTY)}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.calendarChannel));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, null, new b(this, facilityId, null, 2, null), null, 10, null);
    }

    @NotNull
    public List<MealPeriod> b(@NotNull String facilityId, @NotNull Calendar date) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        return g(date, new b(this, facilityId, date));
    }

    @NotNull
    public List<MealPeriod> c(@NotNull String facilityId, @NotNull Calendar date) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        return g(date, new b(this, facilityId, null, 2, null));
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJE\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dash/dao/g0$b;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/facility/model/MealPeriod;", "", "facilityId", "Ljava/util/Calendar;", DineCrashHelper.DINE_RESERVATION_DATE, "<init>", "(Lcom/disney/wdpro/dash/dao/g0;Ljava/lang/String;Ljava/util/Calendar;)V", "", "a", "(Ljava/lang/String;)Ljava/util/Map;", g0.MEAL_PERIODS_PROPERTY, "", "Lcom/disney/wdpro/facility/model/Schedule;", "schedules", "calendar", "b", "(Ljava/util/Map;Ljava/util/List;Ljava/util/Calendar;)Ljava/util/List;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "map", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/String;", "Ljava/util/Calendar;", "facilityMealPeriods", "Ljava/util/Map;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBMealPeriodDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBMealPeriodDAO.kt\ncom/disney/wdpro/dash/dao/CBMealPeriodDAO$MealPeriodDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1193#2,2:130\n1267#2,4:132\n*S KotlinDebug\n*F\n+ 1 CBMealPeriodDAO.kt\ncom/disney/wdpro/dash/dao/CBMealPeriodDAO$MealPeriodDeserializer\n*L\n96#1:130,2\n96#1:132,4\n*E\n"})
    public final class b implements com.disney.wdpro.dash.couchbase.b0<MealPeriod> {

        @Nullable
        private Calendar date;

        @NotNull
        private final String facilityId;

        @NotNull
        private final Map<String, MealPeriod> facilityMealPeriods;
        final /* synthetic */ g0 this$0;

        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001¨\u0006\u0006"}, d2 = {"com/disney/wdpro/dash/dao/g0$b$a", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "", "", "Lcom/disney/wdpro/facility/model/Schedule;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends TypeReference<Map<String, ? extends List<? extends Schedule>>> {
            a() {
            }
        }

        public b(@NotNull g0 g0Var, @Nullable String str, Calendar calendar) {
            Intrinsics.checkNotNullParameter(str, "facilityId");
            this.this$0 = g0Var;
            this.facilityId = str;
            this.date = calendar;
            this.facilityMealPeriods = a(str);
        }

        private final Map<String, MealPeriod> a(String facilityId) {
            List mealPeriods = this.this$0.facilityRepository.findWithId(facilityId).getMealPeriods();
            Intrinsics.checkNotNull(mealPeriods);
            List<MealPeriod> list = mealPeriods;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (MealPeriod mealPeriod : list) {
                Pair pair = TuplesKt.to(mealPeriod.getId(), mealPeriod);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }

        private final List<MealPeriod> b(Map<String, MealPeriod> mealPeriods, List<Schedule> schedules, Calendar calendar) {
            ArrayList arrayList = new ArrayList();
            Date time = calendar != null ? calendar.getTime() : null;
            if (schedules != null) {
                g0 g0Var = this.this$0;
                for (Schedule schedule : schedules) {
                    if (time == null || (time.getTime() >= schedule.getStartDate() && time.getTime() <= schedule.getEndDate())) {
                        MealPeriod mealPeriod = mealPeriods.get(g0.entityPattern.split(schedule.getFacilityId())[0]);
                        if (mealPeriod != null) {
                            arrayList.add(new MealPeriod.Builder().id(mealPeriod.getId()).experience(mealPeriod.getExperience()).mealType(mealPeriod.getMealType()).price(mealPeriod.getPrice()).facilityId(schedule.getFacilityId()).scheduleType(schedule.getType().getType()).startTime(g0Var.time.z().format(Long.valueOf(schedule.getStartDate()))).endTime(g0Var.time.z().format(Long.valueOf(schedule.getEndDate()))).date(g0Var.time.y().format(schedule.getDate())).build());
                        }
                    }
                }
            }
            return arrayList;
        }

        @Override // com.disney.wdpro.dash.couchbase.b0
        @NotNull
        public List<MealPeriod> deserialize(@NotNull ObjectMapper objectMapper, @NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            ArrayList arrayListI = n1.i();
            if (!this.facilityMealPeriods.isEmpty()) {
                Map map2 = (Map) objectMapper.convertValue(map.get(g0.MEAL_PERIODS_PROPERTY), new a());
                if (map2.containsKey(this.facilityId)) {
                    arrayListI.addAll(b(this.facilityMealPeriods, (List) map2.get(this.facilityId), this.date));
                }
            }
            Intrinsics.checkNotNull(arrayListI);
            return arrayListI;
        }

        public /* synthetic */ b(g0 g0Var, String str, Calendar calendar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(g0Var, str, (i & 2) != 0 ? null : calendar);
        }
    }
}
