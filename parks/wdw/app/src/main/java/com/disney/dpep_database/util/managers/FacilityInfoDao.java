package com.disney.dpep_database.util.managers;

import android.annotation.SuppressLint;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.DpepDatabaseUtils;
import com.disney.dpep_database.util.objects.FacilityConstants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.dpep_database.util.serializers.FacilityTypeSerializer;
import com.disney.dpep_database.util.serializers.ScheduleSerializer;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityInfo;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.google.common.collect.q1;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import oo.e0;
import oo.m;
import oo.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u000267B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00010\u001ej\b\u0012\u0004\u0012\u00020\u0001`\u001f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b¢\u0006\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u00102\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/disney/dpep_database/util/managers/FacilityInfoDao;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Ljo/a;", "facilityServicesComponentProvider", "Lcom/disney/wdpro/commons/x;", "time", C4Constants.LogDomain.DEFAULT, "init", "(Ljo/a;Lcom/disney/wdpro/commons/x;)V", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, MethodChannelParams.IDS, "Lcom/disney/dpep_database/util/managers/FacilityInfoDao$FacilityInfoCallback;", "facilityInfoCallback", "Lcom/disney/dpep_database/util/managers/FacilityInfoDao$FacilityInfoDisposable;", "getFacilitiesInfo", "(Ljava/util/List;Lcom/disney/dpep_database/util/managers/FacilityInfoDao$FacilityInfoCallback;)Lcom/disney/dpep_database/util/managers/FacilityInfoDao$FacilityInfoDisposable;", "Lcom/disney/wdpro/facility/model/Facility;", "facilitiesFound", "Lcom/disney/wdpro/facility/model/Schedule;", "todaySchedules", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "waitTimesFound", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/facility/model/FacilityInfo;", "getFacilityInfoList", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "facilitiesInfoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "processFacilityData", "(Ljava/util/List;)Ljava/util/ArrayList;", C4Constants.LogDomain.DEFAULT, "isInitialized", "Z", "Loo/m;", "facilityRepository", "Loo/m;", "Loo/e0;", "schedulesRepository", "Loo/e0;", "Loo/n;", "facilityStatusRepository", "Loo/n;", "Lcom/google/gson/Gson;", "facilityGsonBuilder", "Lcom/google/gson/Gson;", "scheduleGsonBuilder", "statusGsonBuilder", "Ljava/util/concurrent/Executor;", "processingExecutor", "Ljava/util/concurrent/Executor;", "FacilityInfoCallback", "FacilityInfoDisposable", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SuppressLint({"VisibleForTests"})
@Instrumented
@SourceDebugExtension({"SMAP\nFacilityInfoDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityInfoDao.kt\ncom/disney/dpep_database/util/managers/FacilityInfoDao\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,217:1\n1#2:218\n37#3,2:219\n1869#4:221\n774#4:222\n865#4,2:223\n295#4,2:225\n1870#4:227\n1869#4,2:228\n*S KotlinDebug\n*F\n+ 1 FacilityInfoDao.kt\ncom/disney/dpep_database/util/managers/FacilityInfoDao\n*L\n134#1:219,2\n178#1:221\n179#1:222\n179#1:223,2\n180#1:225,2\n178#1:227\n194#1:228,2\n*E\n"})
public final class FacilityInfoDao {

    @NotNull
    public static final FacilityInfoDao INSTANCE = new FacilityInfoDao();
    private static Gson facilityGsonBuilder;
    private static m facilityRepository;
    private static n facilityStatusRepository;
    private static boolean isInitialized;

    @NotNull
    private static final Executor processingExecutor;
    private static Gson scheduleGsonBuilder;
    private static e0 schedulesRepository;
    private static Gson statusGsonBuilder;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0005j\b\u0012\u0004\u0012\u00020\u0001`\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/dpep_database/util/managers/FacilityInfoDao$FacilityInfoCallback;", C4Constants.LogDomain.DEFAULT, "onResult", C4Constants.LogDomain.DEFAULT, "facilityInfoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface FacilityInfoCallback {
        void onResult(@NotNull ArrayList<Object> facilityInfoList);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/dpep_database/util/managers/FacilityInfoDao$FacilityInfoDisposable;", C4Constants.LogDomain.DEFAULT, "dispose", C4Constants.LogDomain.DEFAULT, "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface FacilityInfoDisposable {
        void dispose();
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        processingExecutor = executorServiceNewSingleThreadExecutor;
    }

    private FacilityInfoDao() {
    }

    @NotNull
    public final FacilityInfoDisposable getFacilitiesInfo(@NotNull List<String> ids, @NotNull FacilityInfoCallback facilityInfoCallback) {
        Intrinsics.checkNotNullParameter(ids, MethodChannelParams.IDS);
        Intrinsics.checkNotNullParameter(facilityInfoCallback, "facilityInfoCallback");
        if (!isInitialized) {
            throw new IllegalStateException("FacilityInfoDao must be initialized before use");
        }
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        e0 e0Var = schedulesRepository;
        n nVar = null;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schedulesRepository");
            e0Var = null;
        }
        final com.disney.wdpro.dash.g gVarD = e0Var.d();
        final FacilityInfoDao$getFacilitiesInfo$todaySchedulesListener$1 facilityInfoDao$getFacilitiesInfo$todaySchedulesListener$1 = new FacilityInfoDao$getFacilitiesInfo$todaySchedulesListener$1(reentrantReadWriteLock, objectRef, booleanRef, objectRef2, objectRef3, facilityInfoCallback);
        gVarD.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.dpep_database.util.managers.d
            public final void a(Object obj) {
                facilityInfoDao$getFacilitiesInfo$todaySchedulesListener$1.invoke((FacilityInfoDao$getFacilitiesInfo$todaySchedulesListener$1) ((com.disney.wdpro.dash.g) obj));
            }
        });
        m mVar = facilityRepository;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
            mVar = null;
        }
        final com.disney.wdpro.dash.g gVarE = mVar.e(ids);
        final FacilityInfoDao$getFacilitiesInfo$facilityRepositoryListener$1 facilityInfoDao$getFacilitiesInfo$facilityRepositoryListener$1 = new FacilityInfoDao$getFacilitiesInfo$facilityRepositoryListener$1(reentrantReadWriteLock, objectRef2, booleanRef, objectRef, objectRef3, facilityInfoCallback);
        gVarE.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.dpep_database.util.managers.e
            public final void a(Object obj) {
                facilityInfoDao$getFacilitiesInfo$facilityRepositoryListener$1.invoke((FacilityInfoDao$getFacilitiesInfo$facilityRepositoryListener$1) ((com.disney.wdpro.dash.g) obj));
            }
        });
        n nVar2 = facilityStatusRepository;
        if (nVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRepository");
        } else {
            nVar = nVar2;
        }
        String[] strArr = (String[]) ids.toArray(new String[0]);
        final com.disney.wdpro.dash.g gVarB = nVar.b((String[]) Arrays.copyOf(strArr, strArr.length));
        final FacilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1 facilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1 = new FacilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1(reentrantReadWriteLock, objectRef3, booleanRef, objectRef2, objectRef, facilityInfoCallback);
        gVarB.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.dpep_database.util.managers.f
            public final void a(Object obj) {
                facilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1.invoke((FacilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1) ((com.disney.wdpro.dash.g) obj));
            }
        });
        return new FacilityInfoDisposable() { // from class: com.disney.dpep_database.util.managers.FacilityInfoDao.getFacilitiesInfo.2
            @Override // com.disney.dpep_database.util.managers.FacilityInfoDao.FacilityInfoDisposable
            public void dispose() {
                gVarD.H1();
                gVarE.H1();
                gVarB.H1();
                DpepDatabaseUtils.INSTANCE.getTaggedLog("LiveUpdates - Listeners released");
            }
        };
    }

    @NotNull
    public final List<FacilityInfo> getFacilityInfoList(@NotNull List<? extends Facility> facilitiesFound, @NotNull List<Schedule> todaySchedules, @NotNull List<? extends WaitTimeInfo> waitTimesFound) {
        Object next;
        Intrinsics.checkNotNullParameter(facilitiesFound, "facilitiesFound");
        Intrinsics.checkNotNullParameter(todaySchedules, "todaySchedules");
        Intrinsics.checkNotNullParameter(waitTimesFound, "waitTimesFound");
        DpepDatabaseUtils.INSTANCE.getTaggedLog("getFacilityInfoList");
        ArrayList arrayList = new ArrayList();
        for (Facility facility : facilitiesFound) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : todaySchedules) {
                if (Intrinsics.areEqual(((Schedule) obj).getFacilityId(), facility.getId())) {
                    arrayList2.add(obj);
                }
            }
            Iterator<T> it = waitTimesFound.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((WaitTimeInfo) next).getFacilityId(), facility.getId()));
            WaitTimeInfo waitTimeInfo = (WaitTimeInfo) next;
            FacilityInfo facilityInfo = new FacilityInfo();
            facilityInfo.setFacility(facility);
            facilityInfo.setSchedules(arrayList2);
            facilityInfo.setWaitTimeInfo(waitTimeInfo);
            facilityInfo.setOperatingStatus(FacilityManagerUtils.INSTANCE.getOperatingStatus(facilityInfo.getSchedules(), waitTimeInfo));
            arrayList.add(facilityInfo);
        }
        return arrayList;
    }

    public final void init(@NotNull jo.a facilityServicesComponentProvider, @NotNull x time) {
        Intrinsics.checkNotNullParameter(facilityServicesComponentProvider, "facilityServicesComponentProvider");
        Intrinsics.checkNotNullParameter(time, "time");
        facilityRepository = facilityServicesComponentProvider.u();
        schedulesRepository = facilityServicesComponentProvider.e();
        facilityStatusRepository = facilityServicesComponentProvider.m();
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(Facility.FacilityDataType.class, new FacilityTypeSerializer()).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        facilityGsonBuilder = gsonCreate;
        Gson gsonCreate2 = new GsonBuilder().registerTypeAdapter(Schedule.class, new ScheduleSerializer(time)).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate2, "create(...)");
        scheduleGsonBuilder = gsonCreate2;
        statusGsonBuilder = new Gson();
        isInitialized = true;
    }

    @NotNull
    public final ArrayList<Object> processFacilityData(@NotNull List<FacilityInfo> facilitiesInfoList) {
        Intrinsics.checkNotNullParameter(facilitiesInfoList, "facilitiesInfoList");
        DpepDatabaseUtils.INSTANCE.getTaggedLog("Processing FacilityData to JSON");
        ArrayList<Object> arrayListI = q1.i();
        for (FacilityInfo facilityInfo : facilitiesInfoList) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Gson gson = facilityGsonBuilder;
            Gson gson2 = null;
            if (gson == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityGsonBuilder");
                gson = null;
            }
            Facility facility = facilityInfo.getFacility();
            String json = gson == null ? gson.toJson(facility) : GsonInstrumentation.toJson(gson, facility);
            FacilityConstants facilityConstants = FacilityConstants.INSTANCE;
            linkedHashMap.put(facilityConstants.getFACILITY(), json);
            Gson gson3 = scheduleGsonBuilder;
            if (gson3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduleGsonBuilder");
                gson3 = null;
            }
            List schedules = facilityInfo.getSchedules();
            linkedHashMap.put(facilityConstants.getSCHEDULES(), gson3 == null ? gson3.toJson(schedules) : GsonInstrumentation.toJson(gson3, schedules));
            Gson gson4 = statusGsonBuilder;
            if (gson4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusGsonBuilder");
            } else {
                gson2 = gson4;
            }
            JsonObject statusAsJsonObject = FacilityManagerUtils.INSTANCE.getStatusAsJsonObject(facilityInfo.getOperatingStatus(), facilityInfo.getWaitTimeInfo());
            linkedHashMap.put(facilityConstants.getSTATUS(), gson2 == null ? gson2.toJson(statusAsJsonObject) : GsonInstrumentation.toJson(gson2, statusAsJsonObject));
            arrayListI.add(linkedHashMap);
        }
        Intrinsics.checkNotNull(arrayListI);
        return arrayListI;
    }
}
