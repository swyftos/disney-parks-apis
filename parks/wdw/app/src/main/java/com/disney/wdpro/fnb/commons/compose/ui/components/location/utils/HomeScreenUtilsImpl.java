package com.disney.wdpro.fnb.commons.compose.ui.components.location.utils;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtilsImpl;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import gp.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import oo.e0;
import oo.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R=\u0010)\u001a$\u0012\f\u0012\n \"*\u0004\u0018\u00010\u00140\u0014\u0012\u0012\u0012\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010$0$0#0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtilsImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Loo/e0;", "schedulesRepository", "Loo/n;", "facilityStatusRepository", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Loo/e0;Loo/n;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;)V", "Lgp/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isLocationClosed", "(Lgp/x;)Z", "isLocationClosedForRefurbishment", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLocationOperatingTimes", "(Lgp/x;)Ljava/lang/String;", "getLocationOpenTime", "isLocationOperatingButCurrentlyClosed", "ancestorId", "isAncestorALocation", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Loo/e0;", "Loo/n;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "kotlin.jvm.PlatformType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/facility/model/Schedule;", "todaySchedulesMap$delegate", "Lkotlin/Lazy;", "getTodaySchedulesMap", "()Ljava/util/Map;", "todaySchedulesMap", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent$delegate", "getWaitTimesEvent", "()Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeScreenUtilsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreenUtilsImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtilsImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,124:1\n1761#2,3:125\n1761#2,3:128\n774#2:131\n865#2,2:132\n774#2:134\n865#2,2:135\n774#2:137\n865#2,2:138\n1491#2:140\n1516#2,3:141\n1519#2,3:151\n382#3,7:144\n37#4,2:154\n*S KotlinDebug\n*F\n+ 1 HomeScreenUtilsImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtilsImpl\n*L\n40#1:125,3\n49#1:128,3\n58#1:131\n58#1:132,2\n84#1:134\n84#1:135,2\n100#1:137\n100#1:138,2\n28#1:140\n28#1:141,3\n28#1:151,3\n28#1:144,7\n32#1:154,2\n*E\n"})
public final class HomeScreenUtilsImpl implements HomeScreenUtils {

    @NotNull
    private static final String PLACEHOLDER_OPEN_END = "<end>";

    @NotNull
    private static final String PLACEHOLDER_OPEN_START = "<start>";

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final n facilityStatusRepository;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @NotNull
    private final e0 schedulesRepository;

    /* JADX INFO: renamed from: todaySchedulesMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy todaySchedulesMap;

    /* JADX INFO: renamed from: waitTimesEvent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy waitTimesEvent;
    public static final int $stable = 8;

    @Inject
    public HomeScreenUtilsImpl(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull e0 e0Var, @NotNull n nVar, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull OppConfiguration oppConfiguration) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(e0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(nVar, "facilityStatusRepository");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        this.copyProvider = mobileOrderCopyProvider;
        this.schedulesRepository = e0Var;
        this.facilityStatusRepository = nVar;
        this.oppTimeFormatter = oppTimeFormatter;
        this.oppConfiguration = oppConfiguration;
        this.todaySchedulesMap = LazyKt.lazy(new Function0() { // from class: r30.a
            public final Object invoke() {
                return HomeScreenUtilsImpl.todaySchedulesMap_delegate$lambda$0(this.a);
            }
        });
        this.waitTimesEvent = LazyKt.lazy(new Function0() { // from class: r30.b
            public final Object invoke() {
                return HomeScreenUtilsImpl.waitTimesEvent_delegate$lambda$0(this.a);
            }
        });
    }

    private final Map<String, List<Schedule>> getTodaySchedulesMap() {
        return (Map) this.todaySchedulesMap.getValue();
    }

    private final i getWaitTimesEvent() {
        return (i) this.waitTimesEvent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map todaySchedulesMap_delegate$lambda$0(HomeScreenUtilsImpl homeScreenUtilsImpl) {
        List listA = homeScreenUtilsImpl.schedulesRepository.a();
        Intrinsics.checkNotNullExpressionValue(listA, "findTodaySchedules(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listA) {
            String facilityId = ((Schedule) obj).getFacilityId();
            Object arrayList = linkedHashMap.get(facilityId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(facilityId, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return MapsKt.toMap(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i waitTimesEvent_delegate$lambda$0(HomeScreenUtilsImpl homeScreenUtilsImpl) {
        n nVar = homeScreenUtilsImpl.facilityStatusRepository;
        String[] strArr = (String[]) homeScreenUtilsImpl.getTodaySchedulesMap().keySet().toArray(new String[0]);
        return new i(nVar.b((String[]) Arrays.copyOf(strArr, strArr.length)));
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils
    @NotNull
    public String getLocationOpenTime(@Nullable x finderItem) {
        ArrayList arrayList;
        Schedule schedule;
        if (finderItem == null) {
            return FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        List<Schedule> list = getTodaySchedulesMap().get(finderItem.getId());
        String date = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Schedule) obj).getType() == Schedule.ScheduleType.OPERATING) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && (schedule = (Schedule) CollectionsKt.getOrNull(arrayList, 0)) != null) {
            date = this.oppTimeFormatter.formatDate(Long.valueOf(schedule.getStartDate()), this.oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination().toPattern());
        }
        return date == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : date;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils
    @NotNull
    public String getLocationOperatingTimes(@Nullable x finderItem) {
        ArrayList arrayList;
        Schedule schedule;
        if (finderItem != null) {
            List<Schedule> list = getTodaySchedulesMap().get(finderItem.getId());
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Schedule) obj).getType() == Schedule.ScheduleType.OPERATING) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && (schedule = (Schedule) CollectionsKt.getOrNull(arrayList, 0)) != null) {
                String date = this.oppTimeFormatter.formatDate(Long.valueOf(schedule.getStartDate()), this.oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination().toPattern());
                String date2 = this.oppTimeFormatter.formatDate(Long.valueOf(schedule.getEndDate()), this.oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination().toPattern());
                MobileOrderCopyProvider mobileOrderCopyProvider = this.copyProvider;
                Intrinsics.checkNotNull(date);
                Intrinsics.checkNotNull(date2);
                String string = StringsKt.trim(StringsKt.replace$default(mobileOrderCopyProvider.getSflOpenFromTo(PLACEHOLDER_OPEN_START, date, PLACEHOLDER_OPEN_END, date2), this.copyProvider.getSflOpenLabel(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, false, 4, (Object) null)).toString();
                if (string != null) {
                    return string;
                }
            }
        }
        return FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils
    public boolean isAncestorALocation(@NotNull String ancestorId) {
        Intrinsics.checkNotNullParameter(ancestorId, "ancestorId");
        return this.oppConfiguration.getRestaurantListSectionsOrderIndexList().contains(ancestorId);
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils
    public boolean isLocationClosed(@Nullable x finderItem) {
        List<Schedule> list;
        if (finderItem != null && (list = getTodaySchedulesMap().get(finderItem.getId())) != null) {
            List<Schedule> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((Schedule) it.next()).getType() == Schedule.ScheduleType.CLOSED) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils
    public boolean isLocationClosedForRefurbishment(@Nullable x finderItem) {
        List<Schedule> list;
        if (finderItem != null && (list = getTodaySchedulesMap().get(finderItem.getId())) != null) {
            List<Schedule> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((Schedule) it.next()).getType() == Schedule.ScheduleType.REFURBISHMENT) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils
    public boolean isLocationOperatingButCurrentlyClosed(@Nullable x finderItem) {
        ArrayList arrayList;
        Schedule schedule;
        if (finderItem != null) {
            List<Schedule> list = getTodaySchedulesMap().get(finderItem.getId());
            Boolean boolValueOf = null;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Schedule) obj).getType() == Schedule.ScheduleType.OPERATING) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && (schedule = (Schedule) CollectionsKt.getOrNull(arrayList, 0)) != null) {
                boolValueOf = Boolean.valueOf(this.oppTimeFormatter.getDestinationTimeInMillis() < schedule.getStartDate());
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }
}
