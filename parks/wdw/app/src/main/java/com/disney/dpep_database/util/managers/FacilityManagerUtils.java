package com.disney.dpep_database.util.managers;

import android.annotation.SuppressLint;
import com.couchbase.lite.Array;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Dictionary;
import com.couchbase.lite.Expression;
import com.couchbase.lite.From;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.Result;
import com.couchbase.lite.ResultSet;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.DpepDatabaseUtils;
import com.disney.dpep_database.util.objects.FacilityConstants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.dpep_database.util.serializers.FacilityTypeSerializer;
import com.disney.dpep_database.util.serializers.ScheduleMapStringSerializer;
import com.disney.dpep_database.util.serializers.ScheduleSerializer;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.facility.model.CalendarFacilitySchedules;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.OperatingStatus;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.google.common.collect.q1;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import oo.e0;
import oo.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001uB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0010j\b\u0012\u0004\u0012\u00020\u0001`\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0010j\b\u0012\u0004\u0012\u00020\u0001`\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019JM\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u00042&\u0010\u001c\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00060\r0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u001fH\u0002¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u00020\u00162\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u0002002\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010.H\u0002¢\u0006\u0004\b1\u00102J-\u00103\u001a\u0002002\u001c\u0010/\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\rH\u0002¢\u0006\u0004\b3\u00102J7\u00105\u001a\u0002002\u001c\u0010/\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\r2\b\u00104\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b5\u00106J/\u0010@\u001a\u00020?2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b@\u0010AJ1\u0010F\u001a\u0004\u0018\u00010\u00012\u000e\u0010B\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\b\b\u0002\u0010C\u001a\u00020\u00162\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u001d\u0010L\u001a\u00020?2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ;\u0010O\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00060\r0\u001b2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00040.¢\u0006\u0004\bO\u0010PJ#\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\bQ\u0010\tJ\u001b\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\bR\u0010!J'\u0010S\u001a\u0002002\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010.2\b\u00104\u001a\u0004\u0018\u00010&¢\u0006\u0004\bS\u00106J!\u0010W\u001a\u00020V2\b\u0010T\u001a\u0004\u0018\u0001002\b\u0010U\u001a\u0004\u0018\u00010&¢\u0006\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u001e\u0010g\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010nR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010rR\u0016\u0010t\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010r¨\u0006v"}, d2 = {"Lcom/disney/dpep_database/util/managers/FacilityManagerUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "dateString", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "convertDateOfMap", "(Ljava/lang/String;)Ljava/util/Map;", "value", "formatWithLeadingZero", "(I)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/facility/model/CalendarFacilitySchedules;", "schedulesList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "processSchedulesData", "(Ljava/util/List;)Ljava/util/ArrayList;", "Lcom/disney/wdpro/facility/model/Facility;", "facilitiesList", C4Constants.LogDomain.DEFAULT, "excludeSchedulesAndOperatingStatus", "processFacilitiesData", "(Ljava/util/List;Z)Ljava/util/ArrayList;", MethodChannelParams.FACILITY_ID, C4Constants.LogDomain.DEFAULT, "schedulesMap", "getSchedulesAndOpStatusByIdFromStringSchedules", "(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;", "Lcom/disney/wdpro/facility/model/Schedule;", "fetchFacilitySchedulesById", "(Ljava/lang/String;)Ljava/util/List;", "Ljava/util/Date;", MethodChannelParams.DATE, "getFacilitiesSchedulesByDate", "(Ljava/util/Date;)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "getFacilityWaitTimesInfoById", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "schedule", "isGoingOnNow", "(Lcom/disney/wdpro/facility/model/Schedule;)Z", "isGoingOnNowFromString", "(Ljava/util/Map;)Z", C4Constants.LogDomain.DEFAULT, "schedules", "Lcom/disney/wdpro/facility/model/OperatingStatus;", "getStatusBySchedules", "(Ljava/util/List;)Lcom/disney/wdpro/facility/model/OperatingStatus;", "getStatusByStringSchedules", "waitTimeInfo", "getOperatingStatusFromStringSchedules", "(Ljava/util/List;Lcom/disney/wdpro/facility/model/WaitTimeInfo;)Lcom/disney/wdpro/facility/model/OperatingStatus;", "Ljo/a;", "facilityServicesComponentProvider", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/commons/n$b;", "dbNameProvider", C4Constants.LogDomain.DEFAULT, "init", "(Ljo/a;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/commons/n$b;)V", MethodChannelParams.FILTERS, "liveUpdates", "Lcom/disney/dpep_database/util/managers/FacilityManagerUtils$FacilityDataCallback;", "callback", "fetchFacilities", "(Ljava/util/Map;ZLcom/disney/dpep_database/util/managers/FacilityManagerUtils$FacilityDataCallback;)Ljava/lang/Object;", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, "fetchFacilitiesByDate", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "facilityIds", "getFacilitySchedulesByIds", "(Ljava/util/List;)Ljava/util/Map;", "getSchedulesAndOpStatusById", "getFacilitySchedulesById", "getOperatingStatus", "operatingStatus", "facilityStatus", "Lcom/google/gson/JsonObject;", "getStatusAsJsonObject", "(Lcom/disney/wdpro/facility/model/OperatingStatus;Lcom/disney/wdpro/facility/model/WaitTimeInfo;)Lcom/google/gson/JsonObject;", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/concurrent/Executor;", "Lcom/disney/wdpro/commons/x;", "Loo/m;", "facilityRepository", "Loo/m;", "Loo/e0;", "schedulesRepository", "Loo/e0;", "Loo/n;", "facilityStatusRepository", "Loo/n;", "Ljava/lang/ref/WeakReference;", "dbManagerRef", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/dash/couchbase/w;", "publicDB", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "todayScheduleChannel", "Lcom/disney/wdpro/dash/couchbase/i;", "facilityStatusChannel", "Lcom/google/gson/Gson;", "facilityGsonBuilder", "Lcom/google/gson/Gson;", "scheduleGsonBuilder", "scheduleStringGsonBuilder", "FacilityDataCallback", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nFacilityManagerUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityManagerUtils.kt\ncom/disney/dpep_database/util/managers/FacilityManagerUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,500:1\n1563#2:501\n1634#2,3:502\n1869#2,2:505\n1563#2:507\n1634#2,3:508\n1869#2,2:511\n1617#2,9:513\n1869#2:522\n1870#2:524\n1626#2:525\n774#2:526\n865#2,2:527\n1563#2:529\n1634#2,3:530\n1869#2,2:533\n774#2:535\n865#2,2:536\n1761#2,3:538\n1761#2,3:541\n1761#2,3:544\n774#2:547\n865#2,2:548\n1761#2,3:550\n1761#2,3:553\n1761#2,3:556\n1#3:523\n*S KotlinDebug\n*F\n+ 1 FacilityManagerUtils.kt\ncom/disney/dpep_database/util/managers/FacilityManagerUtils\n*L\n218#1:501\n218#1:502,3\n236#1:505,2\n264#1:507\n264#1:508,3\n267#1:511,2\n303#1:513,9\n303#1:522\n303#1:524\n303#1:525\n304#1:526\n304#1:527,2\n308#1:529\n308#1:530,3\n354#1:533,2\n394#1:535\n394#1:536,2\n396#1:538,3\n398#1:541,3\n400#1:544,3\n409#1:547\n409#1:548,2\n411#1:550,3\n413#1:553,3\n415#1:556,3\n303#1:523\n*E\n"})
public final class FacilityManagerUtils {

    @NotNull
    public static final FacilityManagerUtils INSTANCE = new FacilityManagerUtils();

    @Nullable
    private static WeakReference<m> dbManagerRef;

    @NotNull
    private static final Executor executor;
    private static Gson facilityGsonBuilder;
    private static oo.m facilityRepository;
    private static com.disney.wdpro.dash.couchbase.i facilityStatusChannel;
    private static n facilityStatusRepository;
    private static w publicDB;
    private static Gson scheduleGsonBuilder;
    private static Gson scheduleStringGsonBuilder;
    private static e0 schedulesRepository;
    private static x time;
    private static com.disney.wdpro.dash.couchbase.i todayScheduleChannel;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/dpep_database/util/managers/FacilityManagerUtils$FacilityDataCallback;", C4Constants.LogDomain.DEFAULT, "onFacilitiesLookup", C4Constants.LogDomain.DEFAULT, "facilitiesData", C4Constants.LogDomain.DEFAULT, "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface FacilityDataCallback {
        void onFacilitiesLookup(@NotNull List<Object> facilitiesData);
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        executor = executorServiceNewCachedThreadPool;
    }

    private FacilityManagerUtils() {
    }

    private final Map<String, Integer> convertDateOfMap(String dateString) {
        List listSplit$default = StringsKt.split$default(dateString, new char[]{'-'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        int iIntValue = ((Number) arrayList.get(0)).intValue();
        int iIntValue2 = ((Number) arrayList.get(1)).intValue();
        FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(facilityConstants.getDAY(), Integer.valueOf(Integer.parseInt(formatWithLeadingZero(iIntValue)))), TuplesKt.to(facilityConstants.getMONTH(), Integer.valueOf(Integer.parseInt(formatWithLeadingZero(iIntValue2)))), TuplesKt.to(facilityConstants.getYEAR(), 0)});
    }

    public static /* synthetic */ Object fetchFacilities$default(FacilityManagerUtils facilityManagerUtils, Map map, boolean z, FacilityDataCallback facilityDataCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return facilityManagerUtils.fetchFacilities(map, z, facilityDataCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchFacilities$lambda$0(boolean z, FacilityDataCallback facilityDataCallback, com.disney.wdpro.dash.g gVar) {
        FacilityManagerUtils facilityManagerUtils = INSTANCE;
        if (!TypeIntrinsics.isMutableList(gVar)) {
            gVar = null;
        }
        if (gVar == null) {
            gVar = new ArrayList();
        }
        facilityDataCallback.onFacilitiesLookup(facilityManagerUtils.processFacilitiesData(gVar, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchFacilities$lambda$1(boolean z, FacilityDataCallback facilityDataCallback, com.disney.wdpro.dash.g gVar) {
        FacilityManagerUtils facilityManagerUtils = INSTANCE;
        if (!TypeIntrinsics.isMutableList(gVar)) {
            gVar = null;
        }
        if (gVar == null) {
            gVar = new ArrayList();
        }
        facilityDataCallback.onFacilitiesLookup(facilityManagerUtils.processFacilitiesData(gVar, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchFacilitiesByDate$lambda$0(String str, MethodChannel.Result result) {
        try {
            x xVar = time;
            if (xVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("time");
                xVar = null;
            }
            Date date = xVar.y().parse(str);
            if (date == null) {
                result.success(INSTANCE.processSchedulesData(new ArrayList()));
                return;
            }
            FacilityManagerUtils facilityManagerUtils = INSTANCE;
            List<CalendarFacilitySchedules> facilitiesSchedulesByDate = facilityManagerUtils.getFacilitiesSchedulesByDate(date);
            if (facilitiesSchedulesByDate == null) {
                facilitiesSchedulesByDate = new ArrayList<>();
            }
            result.success(facilityManagerUtils.processSchedulesData(facilitiesSchedulesByDate));
        } catch (ParseException e) {
            DpepDatabaseUtils.INSTANCE.getTaggedLog("ParseException: " + e.getMessage());
            result.error("ParseException", e.getMessage(), (Object) null);
        } catch (Exception e2) {
            DpepDatabaseUtils.INSTANCE.getTaggedLog("Exception->FacilityManagerUtils: " + e2.getMessage());
            result.error("Exception->FacilityManagerUtils", e2.getMessage(), (Object) null);
        }
    }

    private final List<Schedule> fetchFacilitySchedulesById(String facilityId) {
        e0 e0Var = schedulesRepository;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schedulesRepository");
            e0Var = null;
        }
        return e0Var.g(facilityId);
    }

    private final String formatWithLeadingZero(int value) {
        if (value >= 10) {
            return String.valueOf(value);
        }
        return "0" + value;
    }

    private final List<CalendarFacilitySchedules> getFacilitiesSchedulesByDate(Date date) {
        e0 e0Var = schedulesRepository;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schedulesRepository");
            e0Var = null;
        }
        return e0Var.c(date);
    }

    private final WaitTimeInfo getFacilityWaitTimesInfoById(String facilityId) {
        n nVar = facilityStatusRepository;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRepository");
            nVar = null;
        }
        com.disney.wdpro.dash.g gVarB = nVar.b(new String[]{facilityId});
        Intrinsics.checkNotNullExpressionValue(gVarB, "retrieveWaitTimesForFacilities(...)");
        return (WaitTimeInfo) CollectionsKt.firstOrNull(CollectionsKt.filterNotNull(gVarB));
    }

    private final OperatingStatus getOperatingStatusFromStringSchedules(List<Map<String, Object>> schedules, WaitTimeInfo waitTimeInfo) {
        OperatingStatus statusByStringSchedules = getStatusByStringSchedules(schedules);
        if (waitTimeInfo == null) {
            return statusByStringSchedules;
        }
        OperatingStatus operatingStatus = OperatingStatus.CLOSED_FOR_REFURBISHMENT;
        if (operatingStatus == statusByStringSchedules) {
            return operatingStatus;
        }
        if (waitTimeInfo.isReservationOnly()) {
            return OperatingStatus.RESERVATION_ONLY;
        }
        if (waitTimeInfo.isCapacity()) {
            return OperatingStatus.CAPACITY;
        }
        if (waitTimeInfo.isDown()) {
            return OperatingStatus.TEMPORARILY_CLOSED;
        }
        if (waitTimeInfo.isTimesGuide()) {
            return OperatingStatus.SEE_TIMES_GUIDE;
        }
        if (waitTimeInfo.isRenewal()) {
            return OperatingStatus.RENEWAL;
        }
        if (waitTimeInfo.isComingSoon()) {
            return OperatingStatus.COMING_SOON;
        }
        return waitTimeInfo.isVirtualQueue() ? OperatingStatus.VIRTUAL_QUEUE : statusByStringSchedules;
    }

    private final Map<String, Object> getSchedulesAndOpStatusByIdFromStringSchedules(String facilityId, Map<String, List<Map<String, Object>>> schedulesMap) {
        List<Map<String, Object>> arrayList = schedulesMap.get(facilityId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Gson gson = scheduleStringGsonBuilder;
        if (gson == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduleStringGsonBuilder");
            gson = null;
        }
        String json = gson == null ? gson.toJson(arrayList) : GsonInstrumentation.toJson(gson, arrayList);
        WaitTimeInfo facilityWaitTimesInfoById = getFacilityWaitTimesInfoById(facilityId);
        String json2 = GsonInstrumentation.toJson(new Gson(), getStatusAsJsonObject(getOperatingStatusFromStringSchedules(arrayList, facilityWaitTimesInfoById), facilityWaitTimesInfoById));
        FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(facilityConstants.getSCHEDULES(), json), TuplesKt.to(facilityConstants.getSTATUS(), json2)});
    }

    private final OperatingStatus getStatusBySchedules(List<Schedule> schedules) {
        if (schedules != null) {
            List<Schedule> list = schedules;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Schedule.ScheduleType.OPERATING == ((Schedule) obj).getType()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 1) {
                return OperatingStatus.MULTIPLE_SCHEDULES;
            }
            boolean z = list instanceof Collection;
            if (!z || !list.isEmpty()) {
                for (Schedule schedule : list) {
                    if (INSTANCE.isGoingOnNow(schedule) && Schedule.ScheduleType.REFURBISHMENT == schedule.getType()) {
                        return OperatingStatus.CLOSED_FOR_REFURBISHMENT;
                    }
                }
            }
            if (!z || !list.isEmpty()) {
                for (Schedule schedule2 : list) {
                    if (INSTANCE.isGoingOnNow(schedule2) && Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT == schedule2.getType()) {
                        return OperatingStatus.CLOSED_FOR_PRIVATE_EVENT;
                    }
                }
            }
            if (!z || !list.isEmpty()) {
                for (Schedule schedule3 : list) {
                    if (INSTANCE.isGoingOnNow(schedule3) && Schedule.ScheduleType.CLOSED == schedule3.getType()) {
                        return OperatingStatus.CLOSED;
                    }
                }
            }
        }
        return OperatingStatus.OPEN;
    }

    private final OperatingStatus getStatusByStringSchedules(List<Map<String, Object>> schedules) {
        if (schedules != null) {
            List<Map<String, Object>> list = schedules;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(Schedule.ScheduleType.OPERATING.getType(), ((Map) obj).get(FacilityConstants.INSTANCE.getSCHEDULE_TYPE()))) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 1) {
                return OperatingStatus.MULTIPLE_SCHEDULES;
            }
            boolean z = list instanceof Collection;
            if (!z || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Map<String, ? extends Object> map = (Map) it.next();
                    if (INSTANCE.isGoingOnNowFromString(map) && Intrinsics.areEqual(Schedule.ScheduleType.REFURBISHMENT.getType(), map.get(FacilityConstants.INSTANCE.getSCHEDULE_TYPE()))) {
                        return OperatingStatus.CLOSED_FOR_REFURBISHMENT;
                    }
                }
            }
            if (!z || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    Map<String, ? extends Object> map2 = (Map) it2.next();
                    if (INSTANCE.isGoingOnNowFromString(map2) && Intrinsics.areEqual(Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.getType(), map2.get(FacilityConstants.INSTANCE.getSCHEDULE_TYPE()))) {
                        return OperatingStatus.CLOSED_FOR_PRIVATE_EVENT;
                    }
                }
            }
            if (!z || !list.isEmpty()) {
                Iterator<T> it3 = list.iterator();
                while (it3.hasNext()) {
                    Map<String, ? extends Object> map3 = (Map) it3.next();
                    if (INSTANCE.isGoingOnNowFromString(map3) && Intrinsics.areEqual(Schedule.ScheduleType.CLOSED.getType(), map3.get(FacilityConstants.INSTANCE.getSCHEDULE_TYPE()))) {
                        return OperatingStatus.CLOSED;
                    }
                }
            }
        }
        return OperatingStatus.OPEN;
    }

    private final boolean isGoingOnNow(Schedule schedule) {
        x xVar = time;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
            xVar = null;
        }
        x xVar3 = time;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
            xVar3 = null;
        }
        Date dateJ = xVar.j(xVar3.i().getTimeInMillis());
        x xVar4 = time;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
            xVar4 = null;
        }
        Date dateJ2 = xVar4.j(schedule.getStartDate());
        x xVar5 = time;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
        } else {
            xVar2 = xVar5;
        }
        Date dateJ3 = xVar2.j(schedule.getEndDate());
        return (dateJ.after(dateJ2) && dateJ.before(dateJ3)) || dateJ.equals(dateJ2) || dateJ.equals(dateJ3);
    }

    private final boolean isGoingOnNowFromString(Map<String, ? extends Object> schedule) throws ParseException {
        x xVar = time;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
            xVar = null;
        }
        SimpleDateFormat simpleDateFormatG = xVar.G();
        x xVar3 = time;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
            xVar3 = null;
        }
        x xVar4 = time;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
        } else {
            xVar2 = xVar4;
        }
        Date dateJ = xVar3.j(xVar2.i().getTimeInMillis());
        FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
        Object obj = schedule.get(facilityConstants.getSTART_TIME());
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Date date = simpleDateFormatG.parse((String) obj);
        Object obj2 = schedule.get(facilityConstants.getEND_TIME());
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Date date2 = simpleDateFormatG.parse((String) obj2);
        return (dateJ.after(date) && dateJ.before(date2)) || dateJ.equals(date) || dateJ.equals(date2);
    }

    @SuppressLint({"VisibleForTests"})
    private final ArrayList<Object> processFacilitiesData(List<Facility> facilitiesList, boolean excludeSchedulesAndOperatingStatus) throws CouchbaseLiteException {
        List<Facility> list = facilitiesList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Facility) it.next()).getId().toString());
        }
        Map<String, List<Map<String, Object>>> facilitySchedulesByIds = getFacilitySchedulesByIds(arrayList);
        ArrayList<Object> arrayListI = q1.i();
        for (Facility facility : list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Gson gson = facilityGsonBuilder;
            if (gson == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityGsonBuilder");
                gson = null;
            }
            linkedHashMap.put(FacilityConstants.INSTANCE.getFACILITY(), gson == null ? gson.toJson(facility) : GsonInstrumentation.toJson(gson, facility));
            if (!excludeSchedulesAndOperatingStatus) {
                FacilityManagerUtils facilityManagerUtils = INSTANCE;
                String id = facility.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                linkedHashMap.putAll(facilityManagerUtils.getSchedulesAndOpStatusByIdFromStringSchedules(id, facilitySchedulesByIds));
            }
            arrayListI.add(linkedHashMap);
        }
        Intrinsics.checkNotNull(arrayListI);
        return arrayListI;
    }

    private final ArrayList<Object> processSchedulesData(List<CalendarFacilitySchedules> schedulesList) {
        ArrayList<Object> arrayListI = q1.i();
        for (CalendarFacilitySchedules calendarFacilitySchedules : schedulesList) {
            Gson gson = scheduleGsonBuilder;
            Gson gson2 = null;
            if (gson == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
                gson = null;
            }
            List closed = calendarFacilitySchedules.getClosed();
            String json = gson == null ? gson.toJson(closed) : GsonInstrumentation.toJson(gson, closed);
            Gson gson3 = scheduleGsonBuilder;
            if (gson3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
                gson3 = null;
            }
            List parkHours = calendarFacilitySchedules.getParkHours();
            String json2 = gson3 == null ? gson3.toJson(parkHours) : GsonInstrumentation.toJson(gson3, parkHours);
            Gson gson4 = scheduleGsonBuilder;
            if (gson4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
                gson4 = null;
            }
            List privateEvents = calendarFacilitySchedules.getPrivateEvents();
            String json3 = gson4 == null ? gson4.toJson(privateEvents) : GsonInstrumentation.toJson(gson4, privateEvents);
            Gson gson5 = scheduleGsonBuilder;
            if (gson5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
                gson5 = null;
            }
            List refurbishments = calendarFacilitySchedules.getRefurbishments();
            String json4 = gson5 == null ? gson5.toJson(refurbishments) : GsonInstrumentation.toJson(gson5, refurbishments);
            Gson gson6 = scheduleGsonBuilder;
            if (gson6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
                gson6 = null;
            }
            Map facilitySchedules = calendarFacilitySchedules.getFacilitySchedules();
            String json5 = gson6 == null ? gson6.toJson(facilitySchedules) : GsonInstrumentation.toJson(gson6, facilitySchedules);
            Gson gson7 = scheduleGsonBuilder;
            if (gson7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
            } else {
                gson2 = gson7;
            }
            Map mealPeriods = calendarFacilitySchedules.getMealPeriods();
            String json6 = gson2 == null ? gson2.toJson(mealPeriods) : GsonInstrumentation.toJson(gson2, mealPeriods);
            FacilityManagerUtils facilityManagerUtils = INSTANCE;
            String id = calendarFacilitySchedules.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            Map<String, Integer> mapConvertDateOfMap = facilityManagerUtils.convertDateOfMap(id);
            FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
            arrayListI.add(MapsKt.mapOf(new Pair[]{TuplesKt.to(facilityConstants.getID(), mapConvertDateOfMap), TuplesKt.to(facilityConstants.getCLOSED(), json), TuplesKt.to(facilityConstants.getPARK_HOURS(), json2), TuplesKt.to(facilityConstants.getPRIVATE_EVENTS(), json3), TuplesKt.to(facilityConstants.getREFURBISHMENTS(), json4), TuplesKt.to(facilityConstants.getFACILITY_SCHEDULES(), json5), TuplesKt.to(facilityConstants.getMEAL_PERIODS(), json6)}));
        }
        Intrinsics.checkNotNull(arrayListI);
        return arrayListI;
    }

    @Nullable
    public final Object fetchFacilities(@NotNull Map<?, ?> filters, boolean liveUpdates, @NotNull final FacilityDataCallback callback) {
        Intrinsics.checkNotNullParameter(filters, MethodChannelParams.FILTERS);
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = filters.get(MethodChannelParams.EXCLUDE_SCHEDULES);
        oo.m mVar = null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        final boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
        dpepDatabaseUtils.getTaggedLog("Excluding Schedules and Operating Status: " + zBooleanValue);
        Object obj2 = filters.get("type");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (Intrinsics.areEqual(str, MethodChannelParams.SPECIFIC_FACILITIES)) {
            List listAsMutableList = TypeIntrinsics.asMutableList(filters.get(MethodChannelParams.IDS));
            dpepDatabaseUtils.getTaggedLog("Fetching facilities. LiveUpdates enabled: " + liveUpdates);
            if (liveUpdates) {
                oo.m mVar2 = facilityRepository;
                if (mVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
                } else {
                    mVar = mVar2;
                }
                com.disney.wdpro.dash.g gVarE = mVar.e(listAsMutableList);
                gVarE.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.dpep_database.util.managers.k
                    public final void a(Object obj3) {
                        FacilityManagerUtils.fetchFacilities$lambda$0(zBooleanValue, callback, (com.disney.wdpro.dash.g) obj3);
                    }
                });
                return gVarE;
            }
            oo.m mVar3 = facilityRepository;
            if (mVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
                mVar3 = null;
            }
            List<Facility> listN = mVar3.n(listAsMutableList);
            Intrinsics.checkNotNull(listN);
            callback.onFacilitiesLookup(processFacilitiesData(listN, zBooleanValue));
        } else if (Intrinsics.areEqual(str, MethodChannelParams.FACET)) {
            String str2 = (String) filters.get(MethodChannelParams.ID);
            dpepDatabaseUtils.getTaggedLog("Fetching facets. LiveUpdates enabled: " + liveUpdates);
            if (liveUpdates) {
                oo.m mVar4 = facilityRepository;
                if (mVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
                } else {
                    mVar = mVar4;
                }
                com.disney.wdpro.dash.g gVarF = mVar.f(new String[]{str2});
                gVarF.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.dpep_database.util.managers.l
                    public final void a(Object obj3) {
                        FacilityManagerUtils.fetchFacilities$lambda$1(zBooleanValue, callback, (com.disney.wdpro.dash.g) obj3);
                    }
                });
                return gVarF;
            }
            oo.m mVar5 = facilityRepository;
            if (mVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
                mVar5 = null;
            }
            List<Facility> listM = mVar5.m(new String[]{str2});
            Intrinsics.checkNotNull(listM);
            callback.onFacilitiesLookup(processFacilitiesData(listM, zBooleanValue));
        }
        return null;
    }

    public final void fetchFacilitiesByDate(@NotNull MethodCall call, @NotNull final MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        Object obj = call.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return;
        }
        Object obj2 = map.get(MethodChannelParams.DATE);
        final String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: com.disney.dpep_database.util.managers.j
            @Override // java.lang.Runnable
            public final void run() {
                FacilityManagerUtils.fetchFacilitiesByDate$lambda$0(str, result);
            }
        });
    }

    @NotNull
    public final List<String> getFacilitySchedulesById(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, MethodChannelParams.FACILITY_ID);
        ArrayList arrayList = new ArrayList();
        List<Schedule> listFetchFacilitySchedulesById = fetchFacilitySchedulesById(facilityId);
        if (listFetchFacilitySchedulesById != null) {
            for (Schedule schedule : listFetchFacilitySchedulesById) {
                Gson gson = scheduleGsonBuilder;
                if (gson == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
                    gson = null;
                }
                String json = gson == null ? gson.toJson(schedule) : GsonInstrumentation.toJson(gson, schedule);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                arrayList.add(json);
            }
        }
        return arrayList;
    }

    @NotNull
    public final Map<String, List<Map<String, Object>>> getFacilitySchedulesByIds(@NotNull List<String> facilityIds) throws CouchbaseLiteException {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        w wVar = publicDB;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicDB");
            wVar = null;
        }
        Database databaseH = wVar.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        com.couchbase.lite.Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new LinkedHashMap();
        }
        FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
        From from = QueryBuilder.select(SelectResult.property(facilityConstants.getFACILITIES())).from(DataSource.collection(collectionA));
        w wVar2 = publicDB;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicDB");
            wVar2 = null;
        }
        com.disney.wdpro.dash.couchbase.i iVar = todayScheduleChannel;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("todayScheduleChannel");
            iVar = null;
        }
        Where where = from.where(com.disney.wdpro.dash.util.f.a(wVar2, iVar).and(Expression.property(facilityConstants.getFACILITIES()).notEqualTo(Expression.string(C4Constants.LogDomain.DEFAULT))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ResultSet resultSetExecute = where.execute();
        try {
            Iterator<Result> it = resultSetExecute.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Dictionary dictionary = it.next().getDictionary(FacilityConstants.INSTANCE.getFACILITIES());
                if (dictionary != null) {
                    for (String str : dictionary.getKeys()) {
                        Array array = dictionary.getArray(str);
                        if (array != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : array) {
                                Dictionary dictionary2 = obj instanceof Dictionary ? (Dictionary) obj : null;
                                if (dictionary2 != null) {
                                    arrayList.add(dictionary2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : arrayList) {
                                String string = ((Dictionary) obj2).getString(FacilityConstants.INSTANCE.getFACILITY_ID());
                                if (string != null && facilityIds.contains(string)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((Dictionary) it2.next()).toMap());
                            }
                            if (!arrayList3.isEmpty()) {
                                linkedHashMap.put(str, CollectionsKt.toMutableList(arrayList3));
                            }
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(resultSetExecute, (Throwable) null);
            return linkedHashMap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(resultSetExecute, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final OperatingStatus getOperatingStatus(@Nullable List<Schedule> schedules, @Nullable WaitTimeInfo waitTimeInfo) {
        OperatingStatus statusBySchedules = getStatusBySchedules(schedules);
        if (waitTimeInfo == null) {
            return statusBySchedules;
        }
        OperatingStatus operatingStatus = OperatingStatus.CLOSED_FOR_REFURBISHMENT;
        if (operatingStatus == statusBySchedules) {
            return operatingStatus;
        }
        if (waitTimeInfo.isReservationOnly()) {
            return OperatingStatus.RESERVATION_ONLY;
        }
        if (waitTimeInfo.isCapacity()) {
            return OperatingStatus.CAPACITY;
        }
        if (waitTimeInfo.isDown()) {
            return OperatingStatus.TEMPORARILY_CLOSED;
        }
        if (waitTimeInfo.isTimesGuide()) {
            return OperatingStatus.SEE_TIMES_GUIDE;
        }
        if (waitTimeInfo.isRenewal()) {
            return OperatingStatus.RENEWAL;
        }
        if (waitTimeInfo.isComingSoon()) {
            return OperatingStatus.COMING_SOON;
        }
        return waitTimeInfo.isVirtualQueue() ? OperatingStatus.VIRTUAL_QUEUE : statusBySchedules;
    }

    @NotNull
    public final Map<String, String> getSchedulesAndOpStatusById(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, MethodChannelParams.FACILITY_ID);
        List<Schedule> listFetchFacilitySchedulesById = fetchFacilitySchedulesById(facilityId);
        Gson gson = scheduleGsonBuilder;
        if (gson == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
            gson = null;
        }
        String json = gson == null ? gson.toJson(listFetchFacilitySchedulesById) : GsonInstrumentation.toJson(gson, listFetchFacilitySchedulesById);
        WaitTimeInfo facilityWaitTimesInfoById = getFacilityWaitTimesInfoById(facilityId);
        String json2 = GsonInstrumentation.toJson(new Gson(), getStatusAsJsonObject(getOperatingStatus(listFetchFacilitySchedulesById, facilityWaitTimesInfoById), facilityWaitTimesInfoById));
        FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(facilityConstants.getSCHEDULES(), json), TuplesKt.to(facilityConstants.getSTATUS(), json2)});
    }

    @NotNull
    public final JsonObject getStatusAsJsonObject(@Nullable OperatingStatus operatingStatus, @Nullable WaitTimeInfo facilityStatus) {
        if (operatingStatus == null) {
            operatingStatus = OperatingStatus.OPEN;
        }
        JsonObject jsonObject = new JsonObject();
        FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
        jsonObject.addProperty(facilityConstants.getOPERATING_STATUS(), operatingStatus.getStatus());
        if (facilityStatus != null) {
            jsonObject.addProperty(facilityConstants.getWAIT_TIME(), facilityStatus.getWaitTime().d() ? (Integer) facilityStatus.getWaitTime().c() : null);
            jsonObject.addProperty(facilityConstants.getSINGLE_RAIDER(), Boolean.valueOf(facilityStatus.isSingleRider()));
        }
        return jsonObject;
    }

    @SuppressLint({"VisibleForTests"})
    public final void init(@NotNull jo.a facilityServicesComponentProvider, @NotNull x time2, @NotNull m dbManager, @NotNull com.disney.wdpro.commons.n.b dbNameProvider) {
        Intrinsics.checkNotNullParameter(facilityServicesComponentProvider, "facilityServicesComponentProvider");
        Intrinsics.checkNotNullParameter(time2, "time");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dbNameProvider, "dbNameProvider");
        time = time2;
        facilityRepository = facilityServicesComponentProvider.u();
        schedulesRepository = facilityServicesComponentProvider.e();
        facilityStatusRepository = facilityServicesComponentProvider.m();
        dbManagerRef = new WeakReference<>(dbManager);
        w wVarE = dbManager.e(dbNameProvider.b());
        Intrinsics.checkNotNullExpressionValue(wVarE, "getDatabase(...)");
        publicDB = wVarE;
        w wVar = null;
        if (wVarE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicDB");
            wVarE = null;
        }
        com.disney.wdpro.dash.couchbase.i iVarF = wVarE.F(com.disney.wdpro.dash.couchbase.i.a.TODAY);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        todayScheduleChannel = iVarF;
        w wVar2 = publicDB;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicDB");
        } else {
            wVar = wVar2;
        }
        com.disney.wdpro.dash.couchbase.i iVarF2 = wVar.F(com.disney.wdpro.dash.couchbase.i.a.FACILITY_STATUS);
        Intrinsics.checkNotNullExpressionValue(iVarF2, "getCBChannelByName(...)");
        facilityStatusChannel = iVarF2;
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(Facility.FacilityDataType.class, new FacilityTypeSerializer()).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        facilityGsonBuilder = gsonCreate;
        Gson gsonCreate2 = new GsonBuilder().registerTypeAdapter(Schedule.class, new ScheduleSerializer(time2)).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate2, "create(...)");
        scheduleGsonBuilder = gsonCreate2;
        Gson gsonCreate3 = new GsonBuilder().registerTypeAdapterFactory(new ScheduleMapStringSerializer(time2)).setPrettyPrinting().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate3, "create(...)");
        scheduleStringGsonBuilder = gsonCreate3;
    }
}
