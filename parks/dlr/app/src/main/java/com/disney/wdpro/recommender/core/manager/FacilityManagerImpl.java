package com.disney.wdpro.recommender.core.manager;

import android.content.Context;
import androidx.lifecycle.e0;
import androidx.lifecycle.g0;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.facility.model.CategoryFilters;
import com.disney.wdpro.facility.model.CategoryFiltersGroup;
import com.disney.wdpro.facility.model.CategoryFiltersOption;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityWaitTimeForecast;
import com.disney.wdpro.facility.model.ForecastedWaitTime;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryDefaultParkHoursData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.event.GetParkExperiencesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetParksDataEvent;
import com.disney.wdpro.recommender.core.model.ParkExperiencesData;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.ExpirableCache;
import com.disney.wdpro.recommender.services.model.PerpetualCache;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.squareup.otto.StickyEventBus;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.c0;
import yn.l;
import yn.m;
import yn.q;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BY\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 JA\u0010&\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0!2\"\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0#j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c`$H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0!H\u0016¢\u0006\u0004\b)\u0010*J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010/JG\u00104\u001a\"\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u000203\u0018\u00010#j\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u000203\u0018\u0001`$2\u0006\u0010,\u001a\u00020+2\u0006\u00100\u001a\u00020\u001c2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u00010\u001a2\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\b7\u00108J%\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010<\u001a\u00020\u001cH\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u0004\u0018\u00010?2\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u00192\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\bC\u0010>J\u0017\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010!H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010!H\u0016¢\u0006\u0004\bG\u0010FJ%\u0010J\u001a\u00020\u001e2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010I\u001a\u00020\u001cH\u0016¢\u0006\u0004\bJ\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010KR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010LR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010MR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010NR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010OR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010PR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010QR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010RR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010SR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010TR(\u0010V\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0!0U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR>\u0010%\u001a*\u0012\u0004\u0012\u00020\u001c\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0#j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c`$0U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010WR\u0016\u0010X\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010c¨\u0006d"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/FacilityManagerImpl;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "Landroidx/lifecycle/e0;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lyn/l;", "facilityRepository", "Lyn/m;", "facilityStatusRepository", "Lyn/c0;", "facilitySchedulesRepository", "Lyn/q;", "forecastedWaitTimeRepository", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lyn/l;Lyn/m;Lyn/c0;Lyn/q;Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "", "Lcom/disney/wdpro/facility/model/Facility;", "facilities", "", "filterId", "", "processFacilities", "(Ljava/util/List;Ljava/lang/String;)V", "", "availableExperiences", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "unavailableExperiences", "generateGetParkExperiencesEvent", "(Ljava/util/List;Ljava/util/HashMap;)V", "parks", "getParks", "(Ljava/util/List;)V", "Ljava/util/Date;", "date", "Lcom/disney/wdpro/facility/model/Schedule;", "getParkHours", "(Ljava/util/Date;)Ljava/util/List;", "facilityId", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "scheduleType", "", "getParkStartAndEndTimesByFacilityAndScheduleType", "(Ljava/util/Date;Ljava/lang/String;Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;)Ljava/util/HashMap;", RecommenderConstants.ID, "getFacility", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Facility;", "ids", "getFacilities", "(Ljava/util/List;)Ljava/util/List;", "facetId", "getFacilitiesWithFacetId", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "getFacilityStatus", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "Lcom/disney/wdpro/facility/model/FacilityWaitTimeForecast;", "getForecastedWaitTimes", "Lcom/disney/wdpro/facility/model/CategoryFiltersOption;", "getHeightFacets", "()Ljava/util/List;", "getInterestsCategoryFilterOptions", "facilityIds", "parkId", "getExperiences", "Lcom/squareup/otto/StickyEventBus;", "Lyn/l;", "Lyn/m;", "Lyn/c0;", "Lyn/q;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/recommender/core/utils/ExpirableCache;", "parkExperiencesMapCache", "Lcom/disney/wdpro/recommender/core/utils/ExpirableCache;", "lastParkId", "Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/model/ParkExperiencesData;", "parkExperiencesData", "Lcom/disney/wdpro/recommender/core/model/ParkExperiencesData;", "Landroidx/lifecycle/g0;", "lifecycle", "Landroidx/lifecycle/g0;", "getLifecycle", "()Landroidx/lifecycle/g0;", "setLifecycle", "(Landroidx/lifecycle/g0;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityManagerImpl.kt\ncom/disney/wdpro/recommender/core/manager/FacilityManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n774#2:251\n865#2,2:252\n295#2,2:254\n295#2,2:257\n295#2,2:259\n1374#2:261\n1460#2,5:262\n1869#2:267\n1869#2,2:268\n1870#2:270\n1869#2,2:271\n774#2:273\n865#2,2:274\n1#3:256\n*S KotlinDebug\n*F\n+ 1 FacilityManagerImpl.kt\ncom/disney/wdpro/recommender/core/manager/FacilityManagerImpl\n*L\n95#1:251\n95#1:252,2\n101#1:254,2\n124#1:257,2\n168#1:259,2\n178#1:261\n178#1:262,5\n190#1:267\n191#1:268,2\n190#1:270\n213#1:271,2\n230#1:273\n230#1:274,2\n*E\n"})
public final class FacilityManagerImpl implements FacilityManager, e0 {
    public static final int $stable = 8;

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final c0 facilitySchedulesRepository;

    @NotNull
    private final m facilityStatusRepository;

    @NotNull
    private final q forecastedWaitTimeRepository;

    @NotNull
    private String lastParkId;

    @NotNull
    private g0 lifecycle;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private ParkExperiencesData parkExperiencesData;

    @NotNull
    private ExpirableCache<String, List<Facility>> parkExperiencesMapCache;

    @NotNull
    private final RecommenderThemer themer;

    @NotNull
    private final x time;

    @NotNull
    private ExpirableCache<String, HashMap<Facility, String>> unavailableExperiences;

    @Inject
    public FacilityManagerImpl(@NotNull StickyEventBus stickyEventBus, @NotNull l lVar, @NotNull m mVar, @NotNull c0 c0Var, @NotNull q qVar, @NotNull Context context, @NotNull LiveConfigurations liveConfigurations, @NotNull x xVar, @NotNull RecommenderThemer recommenderThemer, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar, "facilityStatusRepository");
        Intrinsics.checkNotNullParameter(c0Var, "facilitySchedulesRepository");
        Intrinsics.checkNotNullParameter(qVar, "forecastedWaitTimeRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.bus = stickyEventBus;
        this.facilityRepository = lVar;
        this.facilityStatusRepository = mVar;
        this.facilitySchedulesRepository = c0Var;
        this.forecastedWaitTimeRepository = qVar;
        this.context = context;
        this.liveConfigurations = liveConfigurations;
        this.time = xVar;
        this.themer = recommenderThemer;
        this.dateTimeUtils = dateTimeUtils;
        PerpetualCache perpetualCache = new PerpetualCache();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        this.parkExperiencesMapCache = new ExpirableCache<>(perpetualCache, timeUnit.convert(5L, timeUnit2));
        this.unavailableExperiences = new ExpirableCache<>(new PerpetualCache(), timeUnit.convert(5L, timeUnit2));
        this.lastParkId = "";
        this.parkExperiencesData = new ParkExperiencesData();
        this.lifecycle = new g0(this);
        m134getLifecycle().n(u.b.INITIALIZED);
        stickyEventBus.register(this);
        m134getLifecycle().n(u.b.CREATED);
    }

    private final void generateGetParkExperiencesEvent(List<Facility> availableExperiences, HashMap<Facility, String> unavailableExperiences) {
        GetParkExperiencesEvent getParkExperiencesEvent = new GetParkExperiencesEvent();
        this.parkExperiencesData.getAvailableExperiences().setValue(availableExperiences);
        this.parkExperiencesData.getUnavailableExperiences().setValue(unavailableExperiences);
        getParkExperiencesEvent.setResult(this.parkExperiencesData);
        getParkExperiencesEvent.setResult(true);
        StickyEventBus stickyEventBus = this.bus;
        stickyEventBus.postSticky(getParkExperiencesEvent, stickyEventBus.getInstanceEventListerIds(GetParkExperiencesEvent.class));
    }

    private final void processFacilities(List<? extends Facility> facilities, String filterId) {
        for (Facility facility : facilities) {
            String ancestorThemeParkId = facility.getAncestorThemeParkId() != null ? facility.getAncestorThemeParkId() : StringUtils.ensureFacilityIdFormatThemePark(filterId);
            ExpirableCache<String, List<Facility>> expirableCache = this.parkExperiencesMapCache;
            Intrinsics.checkNotNull(ancestorThemeParkId);
            if (expirableCache.get(ancestorThemeParkId) == null) {
                this.parkExperiencesMapCache.set(ancestorThemeParkId, new ArrayList());
                this.unavailableExperiences.set(ancestorThemeParkId, new HashMap<>());
            }
            List<Facility> list = this.parkExperiencesMapCache.get(ancestorThemeParkId);
            if (list != null && !list.contains(facility)) {
                list.add(facility);
            }
        }
        List<Facility> list2 = this.parkExperiencesMapCache.get(filterId);
        List listSortedWith = null;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                String id = ((Facility) obj).getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                if (!StringsKt.contains$default(id, "entityType=point-of-interest", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.recommender.core.manager.FacilityManagerImpl$processFacilities$$inlined$compareBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Facility) t).getName(), ((Facility) t2).getName());
                }
            });
        }
        if (listSortedWith == null || !(!listSortedWith.isEmpty())) {
            generateGetParkExperiencesEvent(new ArrayList(), new HashMap<>());
            return;
        }
        Intrinsics.checkNotNull(listSortedWith, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facility.model.Facility>");
        List<Facility> listAsMutableList = TypeIntrinsics.asMutableList(listSortedWith);
        HashMap<Facility, String> map = this.unavailableExperiences.get(filterId);
        Intrinsics.checkNotNull(map);
        generateGetParkExperiencesEvent(listAsMutableList, map);
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    public void getExperiences(@NotNull List<String> facilityIds, @NotNull String parkId) {
        Collection<List<Facility>> collectionValues;
        List<List> list;
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        HashMap<String, List<Facility>> cache = this.parkExperiencesMapCache.getCache();
        if (cache != null && (collectionValues = cache.values()) != null && (list = CollectionsKt.toList(collectionValues)) != null) {
            for (List<Facility> list2 : list) {
                Intrinsics.checkNotNull(list2);
                for (Facility facility : list2) {
                    String ancestorThemeParkId = facility.getAncestorThemeParkId() != null ? facility.getAncestorThemeParkId() : StringUtils.ensureFacilityIdFormatThemePark(parkId);
                    if (facilityIds.contains(facility.getId()) && facility.getAncestorThemeParkId() != null) {
                        ExpirableCache<String, List<Facility>> expirableCache = this.parkExperiencesMapCache;
                        String ancestorThemeParkId2 = facility.getAncestorThemeParkId();
                        Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId2, "getAncestorThemeParkId(...)");
                        if (expirableCache.get(ancestorThemeParkId2) != null) {
                            try {
                                ExpirableCache<String, List<Facility>> expirableCache2 = this.parkExperiencesMapCache;
                                Intrinsics.checkNotNull(ancestorThemeParkId);
                                List<Facility> list3 = expirableCache2.get(ancestorThemeParkId);
                                Intrinsics.checkNotNull(list3);
                                HashMap<Facility, String> map = this.unavailableExperiences.get(ancestorThemeParkId);
                                Intrinsics.checkNotNull(map);
                                generateGetParkExperiencesEvent(list3, map);
                                return;
                            } catch (Exception e) {
                                e.getMessage();
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        List<? extends Facility> listM = this.facilityRepository.m(facilityIds);
        Intrinsics.checkNotNullExpressionValue(listM, "findWithIdList(...)");
        processFacilities(listM, parkId);
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public List<Facility> getFacilities(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.facilityRepository.m(ids);
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public List<Facility> getFacilitiesWithFacetId(@NotNull String facetId) {
        Intrinsics.checkNotNullParameter(facetId, "facetId");
        return this.facilityRepository.l(new String[]{facetId});
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public Facility getFacility(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        return this.facilityRepository.findWithId(id);
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public WaitTimeInfo getFacilityStatus(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        g gVarB = this.facilityStatusRepository.b(new String[]{id});
        Intrinsics.checkNotNullExpressionValue(gVarB, "retrieveWaitTimesForFacilities(...)");
        return (WaitTimeInfo) CollectionsKt.firstOrNull(gVarB);
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public List<FacilityWaitTimeForecast> getForecastedWaitTimes(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        ForecastedWaitTime forecastedWaitTimeA = this.forecastedWaitTimeRepository.a(id);
        if (forecastedWaitTimeA != null) {
            return forecastedWaitTimeA.getForecasts();
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public List<CategoryFiltersOption> getHeightFacets() {
        Object next;
        l lVar = this.facilityRepository;
        String lowerCase = "ATTRACTIONS".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        CategoryFilters categoryFiltersN = lVar.n(lowerCase);
        if (categoryFiltersN != null) {
            List facetFilters = categoryFiltersN.getFacetFilters();
            Intrinsics.checkNotNullExpressionValue(facetFilters, "getFacetFilters(...)");
            Iterator it = facetFilters.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CategoryFiltersGroup) next).getGroupId(), RecommenderConstants.HEIGHT_FACET));
            CategoryFiltersGroup categoryFiltersGroup = (CategoryFiltersGroup) next;
            if (categoryFiltersGroup != null) {
                return categoryFiltersGroup.getOptions();
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public List<CategoryFiltersOption> getInterestsCategoryFilterOptions() {
        ArrayList arrayList;
        CategoryFilters categoryFiltersN = this.facilityRepository.n(RecommenderConstants.CATEGORY_FILTER_ID);
        if (categoryFiltersN != null) {
            List facetFilters = categoryFiltersN.getFacetFilters();
            Intrinsics.checkNotNullExpressionValue(facetFilters, "getFacetFilters(...)");
            arrayList = new ArrayList();
            Iterator it = facetFilters.iterator();
            while (it.hasNext()) {
                List options = ((CategoryFiltersGroup) it.next()).getOptions();
                Intrinsics.checkNotNullExpressionValue(options, "getOptions(...)");
                CollectionsKt.addAll(arrayList, options);
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return TypeIntrinsics.asMutableList(arrayList);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @NotNull
    public List<Schedule> getParkHours(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        List<Schedule> listFindParkHours = this.facilitySchedulesRepository.findParkHours(date);
        Intrinsics.checkNotNullExpressionValue(listFindParkHours, "findParkHours(...)");
        return listFindParkHours;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    @Nullable
    public HashMap<String, Object> getParkStartAndEndTimesByFacilityAndScheduleType(@NotNull Date date, @NotNull String facilityId, @NotNull Schedule.ScheduleType scheduleType) {
        Object next;
        List<ParkHeaderData> parkHeaders;
        Object next2;
        String parkHoppingStartTime;
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(scheduleType, "scheduleType");
        List<Schedule> parkHours = getParkHours(date);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, this.time.r());
        simpleDateFormat.setTimeZone(this.time.F());
        Facility facility = getFacility(facilityId);
        String parkHoppingEndTime = null;
        String ancestorThemeParkId = facility != null ? facility.getAncestorThemeParkId() : null;
        int parkDaysToShow = this.liveConfigurations.getParkDaysToShow();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parkHours) {
            if (Intrinsics.areEqual(((Schedule) obj).getFacilityId(), facilityId)) {
                arrayList.add(obj);
            }
        }
        Date dateW = this.time.w();
        Intrinsics.checkNotNullExpressionValue(dateW, "getNowTrimed(...)");
        boolean z = DateTimeUtilsKt.daysToDate(dateW, date) > parkDaysToShow || arrayList.isEmpty();
        if ((((scheduleType == Schedule.ScheduleType.OPERATING || scheduleType == Schedule.ScheduleType.PARK_HOPPING) && z) || arrayList.isEmpty()) && (parkHeaders = this.themer.getParkHeaders()) != null) {
            Iterator it = parkHeaders.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                ParkHeaderData parkHeaderData = (ParkHeaderData) next2;
                if (ancestorThemeParkId != null && StringsKt.contains$default(ancestorThemeParkId, parkHeaderData.getFacilityId(), false, 2, (Object) null)) {
                    break;
                }
                it = it;
            }
            ParkHeaderData parkHeaderData2 = (ParkHeaderData) next2;
            if (parkHeaderData2 != null) {
                Schedule.ScheduleType scheduleType2 = Schedule.ScheduleType.OPERATING;
                if (scheduleType == scheduleType2) {
                    ItineraryDefaultParkHoursData defaultParkHours = this.themer.getDefaultParkHours(parkHeaderData2.getFacilityId());
                    if (defaultParkHours != null) {
                        parkHoppingStartTime = defaultParkHours.getParkHoursStartTime();
                    } else {
                        parkHoppingStartTime = null;
                    }
                } else {
                    ItineraryDefaultParkHoursData defaultParkHours2 = this.themer.getDefaultParkHours(parkHeaderData2.getFacilityId());
                    if (defaultParkHours2 != null) {
                        parkHoppingStartTime = defaultParkHours2.getParkHoppingStartTime();
                    } else {
                        parkHoppingStartTime = null;
                    }
                }
                if (scheduleType == scheduleType2) {
                    ItineraryDefaultParkHoursData defaultParkHours3 = this.themer.getDefaultParkHours(parkHeaderData2.getFacilityId());
                    if (defaultParkHours3 != null) {
                        parkHoppingEndTime = defaultParkHours3.getParkHoursEndTime();
                    }
                } else {
                    ItineraryDefaultParkHoursData defaultParkHours4 = this.themer.getDefaultParkHours(parkHeaderData2.getFacilityId());
                    if (defaultParkHours4 != null) {
                        parkHoppingEndTime = defaultParkHours4.getParkHoppingEndTime();
                    }
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put(RecommenderConstants.DISPLAY_HOURS_PARK_HOURS, (parkHoppingStartTime == null ? "" : parkHoppingStartTime) + " - " + (parkHoppingEndTime == null ? "" : parkHoppingEndTime));
                map.put("startTime", parkHoppingStartTime == null ? "" : parkHoppingStartTime);
                map.put("endTime", parkHoppingEndTime != null ? parkHoppingEndTime : "");
                map.put("startDate", Long.valueOf(parkHoppingStartTime != null ? this.dateTimeUtils.convertTimeStringtoTimeLong(date, parkHoppingStartTime) : 0L));
                map.put(RecommenderConstants.END_DATE, Long.valueOf(parkHoppingEndTime != null ? this.dateTimeUtils.convertTimeStringtoTimeLong(date, parkHoppingEndTime) : 0L));
                return map;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            Schedule schedule = (Schedule) next;
            if (schedule.getType() == scheduleType && Intrinsics.areEqual(schedule.getFacilityId(), ancestorThemeParkId)) {
                break;
            }
        }
        Schedule schedule2 = (Schedule) next;
        if (schedule2 == null) {
            return null;
        }
        String str = simpleDateFormat.format(new Date(schedule2.getStartDate()));
        String str2 = simpleDateFormat.format(new Date(schedule2.getEndDate()));
        String string = this.themer.getString(MerlinStringType.ParkTimeFormattedHoursDescription, MapsKt.mapOf(new Pair[]{TuplesKt.to("startTime", str), TuplesKt.to("endTime", str2)}));
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("startDate", Long.valueOf(schedule2.getStartDate()));
        map2.put("startTime", str);
        map2.put(RecommenderConstants.END_DATE, Long.valueOf(schedule2.getEndDate()));
        map2.put("endTime", str2);
        map2.put(RecommenderConstants.DISPLAY_HOURS_PARK_HOURS, string);
        return map2;
    }

    @Override // com.disney.wdpro.recommender.core.manager.FacilityManager
    public void getParks(@NotNull List<String> parks) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        List listM = this.facilityRepository.m(parks);
        GetParksDataEvent getParksDataEvent = new GetParksDataEvent();
        getParksDataEvent.setResult(listM);
        getParksDataEvent.setResult(true);
        StickyEventBus stickyEventBus = this.bus;
        stickyEventBus.postSticky(getParksDataEvent, stickyEventBus.getInstanceEventListerIds(GetParksDataEvent.class));
    }

    public void setLifecycle(@NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<set-?>");
        this.lifecycle = g0Var;
    }

    @NotNull
    /* JADX INFO: renamed from: getLifecycle, reason: from getter and merged with bridge method [inline-methods] */
    public g0 m134getLifecycle() {
        return this.lifecycle;
    }
}
