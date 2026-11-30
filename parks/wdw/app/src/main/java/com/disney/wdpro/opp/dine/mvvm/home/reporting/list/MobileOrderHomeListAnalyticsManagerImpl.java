package com.disney.wdpro.opp.dine.mvvm.home.reporting.list;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.k0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.z;
import com.disney.wdpro.fnb.commons.util.q;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardModel;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import cq.j;
import gp.x;
import hq.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\u00182\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00182\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J!\u00101\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00182\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0018H\u0016¢\u0006\u0004\b7\u0010\u001cJ\u000f\u00108\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u0010\u001cJ\u0017\u0010;\u001a\u00020\u00102\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManagerImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManager;", "Lcq/j;", "homeListAnalytics", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;", "utils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcq/j;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/analytics/o;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "locationName", "buildsList1", "(ILjava/lang/String;)Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "sections", "affiliations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackStateAsapOrSfl", "(Ljava/util/List;Ljava/util/List;)V", "trackActionExpandMap", "()V", "idFilter", "trackActionFilterClick", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "expanded", "sectionName", "trackActionExpandCollapseSection", "(ZLjava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "cardModel", "trackActionModuleClick", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;I)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", "model", "trackActionMediaGallery", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;I)V", "Lgp/x;", "finderItem", "Lhq/e;", "errorModel", "trackStateArrivalWindowError", "(Lgp/x;Lhq/e;)V", "Lcom/disney/wdpro/opp/dine/util/TrackTimeAction;", "action", "startTimeTracking", "(Lcom/disney/wdpro/opp/dine/util/TrackTimeAction;)V", "endTimeTracking", "trackUnavailableMapAction", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "arrivalWindowsModel", "buildLinkType", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;)Ljava/lang/String;", "Lcq/j;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeListAnalyticsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListAnalyticsManagerImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n774#2:211\n865#2,2:212\n1869#2:214\n1563#2:215\n1634#2,3:216\n1870#2:219\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListAnalyticsManagerImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManagerImpl\n*L\n51#1:211\n51#1:212,2\n52#1:214\n53#1:215\n53#1:216,3\n52#1:219\n*E\n"})
public final class MobileOrderHomeListAnalyticsManagerImpl implements MobileOrderHomeListAnalyticsManager {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final j homeListAnalytics;

    @NotNull
    private final MobileOrderHomeAnalyticsUtils utils;

    @Inject
    public MobileOrderHomeListAnalyticsManagerImpl(@NotNull j jVar, @NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository, @NotNull MobileOrderHomeAnalyticsUtils mobileOrderHomeAnalyticsUtils, @NotNull k kVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(jVar, "homeListAnalytics");
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        Intrinsics.checkNotNullParameter(mobileOrderHomeAnalyticsUtils, "utils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.homeListAnalytics = jVar;
        this.filtersRepository = mobileOrderFiltersRepository;
        this.utils = mobileOrderHomeAnalyticsUtils;
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
    }

    private final String buildsList1(int position, String locationName) {
        return (position + 1) + ":" + this.filtersRepository.getHeaderToggleEnabled().getName() + ":" + locationName + ":All";
    }

    @NotNull
    public final String buildLinkType(@NotNull z arrivalWindowsModel) {
        String str;
        Intrinsics.checkNotNullParameter(arrivalWindowsModel, "arrivalWindowsModel");
        if (arrivalWindowsModel instanceof z.d) {
            return ((z.d) arrivalWindowsModel).a() + ":Now";
        }
        if (arrivalWindowsModel instanceof z.b) {
            return ((z.b) arrivalWindowsModel).a() + ":Now";
        }
        if (!(arrivalWindowsModel instanceof z.c)) {
            if (arrivalWindowsModel instanceof z.e) {
                return FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            Intrinsics.areEqual(arrivalWindowsModel, z.a.INSTANCE);
            return FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        z.c cVar = (z.c) arrivalWindowsModel;
        Pair pair = (Pair) cVar.a().get(cVar.c());
        String strJ = (pair == null || (str = (String) pair.getFirst()) == null) ? null : y.j(str);
        return (CollectionsKt.indexOf(CollectionsKt.toList(cVar.a().keySet()), cVar.c()) + 1) + ":" + strJ;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void endTimeTracking() {
        this.crashHelper.trackTimedActionEnd("LoadTimeTracking");
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void startTimeTracking(@NotNull TrackTimeAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.crashHelper.trackTimedActionStart("LoadTimeTracking", action.getContextMap());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackActionExpandCollapseSection(boolean expanded, @NotNull String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        this.homeListAnalytics.d(new j.b(expanded, sectionName, this.utils.buildLocationKey(sectionName)));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackActionExpandMap() {
        this.homeListAnalytics.e(new j.c(MobileOrderHomeAnalyticsUtils.buildLocationKey$default(this.utils, null, 1, null)));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackActionFilterClick(@NotNull String idFilter) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        MobileOrderFilter filter = this.filtersRepository.getFilter(idFilter);
        if (filter != null) {
            this.homeListAnalytics.f(new j.d(filter.getName(), MobileOrderHomeAnalyticsUtils.buildLocationKey$default(this.utils, null, 1, null)));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackActionMediaGallery(@NotNull k0 model, int position) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.homeListAnalytics.g(new j.e(model.e(), y.e(model.b()), buildsList1(position, model.e()), this.utils.buildLocationKey(model.e()), model.i()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackActionModuleClick(@NotNull MobileOrderLocationCardModel cardModel, int position) {
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        k0 locationDetailCardModel = cardModel.getLocationDetailCardModel();
        this.homeListAnalytics.h(new j.f(locationDetailCardModel.e(), y.e(locationDetailCardModel.b()), buildLinkType(cardModel.getArrivalWindowsModel()), buildsList1(position, locationDetailCardModel.e()), this.utils.buildLocationKey(locationDetailCardModel.e())));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackStateArrivalWindowError(@Nullable x finderItem, @NotNull e errorModel) {
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        j jVar = this.homeListAnalytics;
        String strB = finderItem != null ? q.b(finderItem) : null;
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (strB == null) {
            strB = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String strC = finderItem != null ? q.c(finderItem) : null;
        if (strC == null) {
            strC = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String name = finderItem != null ? finderItem.getName() : null;
        if (name != null) {
            str = name;
        }
        jVar.i(new j.g(strB, strC, str, y.e(finderItem != null ? finderItem.getId() : null), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, errorModel.d()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackStateAsapOrSfl(@NotNull List<MobileOrderListSectionModel> sections, @NotNull List<String> affiliations) {
        String strG;
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(affiliations, "affiliations");
        String id = this.filtersRepository.getHeaderToggleEnabled().getId();
        j.a aVar = Intrinsics.areEqual(id, MobileOrderFilterId.AS_SOON_AS_POSSIBLE.getId()) ? j.a.ASAP : Intrinsics.areEqual(id, MobileOrderFilterId.SCHEDULE_FOR_LATER.getId()) ? j.a.SFL : j.a.UNKNOWN;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : sections) {
            MobileOrderListSectionModel mobileOrderListSectionModel = (MobileOrderListSectionModel) obj;
            if (!mobileOrderListSectionModel.getLocations().isEmpty() && !Intrinsics.areEqual(mobileOrderListSectionModel.getId(), FetchHomeLocationsUseCaseImpl.LocalListSection.UNAVAILABLE.getId())) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            List<MobileOrderLocationCardModel> locations = ((MobileOrderListSectionModel) it.next()).getLocations();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(locations, 10));
            for (MobileOrderLocationCardModel mobileOrderLocationCardModel : locations) {
                z.d arrivalWindowsModel = mobileOrderLocationCardModel.getArrivalWindowsModel();
                if (arrivalWindowsModel instanceof z.d) {
                    strG = arrivalWindowsModel.d();
                } else if (arrivalWindowsModel instanceof z.b) {
                    strG = ((z.b) arrivalWindowsModel).g();
                } else {
                    if (arrivalWindowsModel instanceof z.c) {
                        Set setEntrySet = ((z.c) arrivalWindowsModel).a().entrySet();
                        if (!setEntrySet.isEmpty()) {
                            strG = (String) ((Pair) ((Map.Entry) CollectionsKt.first(setEntrySet)).getValue()).getSecond();
                        }
                    } else if (!(arrivalWindowsModel instanceof z.e)) {
                        Intrinsics.areEqual(arrivalWindowsModel, z.a.INSTANCE);
                    }
                    strG = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                arrayList3.add(Boolean.valueOf(arrayList.add(mobileOrderLocationCardModel.getLocationDetailCardModel().e() + ":" + this.utils.getTimeDifferenceInMinutes(strG))));
            }
        }
        this.homeListAnalytics.j(new j.h(aVar, arrayList, affiliations, MobileOrderHomeAnalyticsUtils.buildLocationKey$default(this.utils, null, 1, null)));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager
    public void trackUnavailableMapAction() {
        this.analyticsHelper.b("LearnHowtoEnableGoogleMaps", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MapPermissions"), TuplesKt.to("flow.name", "Mobile Order")}));
    }
}
