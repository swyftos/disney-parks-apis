package com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet;

import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mp.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManagerImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManager;", "Lmp/h;", "filterSheetAnalytics", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "<init>", "(Lmp/h;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionFilterClose", "()V", "trackActionFilterReset", "trackActionFilterApply", "Lmp/h;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeFiltersSheetAnalyticsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeFiltersSheetAnalyticsManagerImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1563#2:37\n1634#2,3:38\n1563#2:41\n1634#2,3:42\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeFiltersSheetAnalyticsManagerImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManagerImpl\n*L\n27#1:37\n27#1:38,3\n28#1:41\n28#1:42,3\n*E\n"})
public final class MobileOrderHomeFiltersSheetAnalyticsManagerImpl implements MobileOrderHomeFiltersSheetAnalyticsManager {
    public static final int $stable = h.$stable;

    @NotNull
    private final h filterSheetAnalytics;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @Inject
    public MobileOrderHomeFiltersSheetAnalyticsManagerImpl(@NotNull h hVar, @NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        Intrinsics.checkNotNullParameter(hVar, "filterSheetAnalytics");
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        this.filterSheetAnalytics = hVar;
        this.filtersRepository = mobileOrderFiltersRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManager
    public void trackActionFilterApply() {
        String name = this.filtersRepository.getHeaderToggleEnabled().getName();
        List<MobileOrderFilter> quickFiltersEnabled = this.filtersRepository.getQuickFiltersEnabled();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(quickFiltersEnabled, 10));
        Iterator<T> it = quickFiltersEnabled.iterator();
        while (it.hasNext()) {
            arrayList.add(((MobileOrderFilter) it.next()).getName());
        }
        List<MobileOrderFilter> locationsAndResortsFiltersEnabled = this.filtersRepository.getLocationsAndResortsFiltersEnabled();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(locationsAndResortsFiltersEnabled, 10));
        Iterator<T> it2 = locationsAndResortsFiltersEnabled.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((MobileOrderFilter) it2.next()).getName());
        }
        List listPlus = CollectionsKt.plus(arrayList, arrayList2);
        this.filterSheetAnalytics.d(new h.a(":" + CollectionsKt.joinToString$default(listPlus, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ":" + name));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManager
    public void trackActionFilterClose() {
        this.filterSheetAnalytics.e();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManager
    public void trackActionFilterReset() {
        this.filterSheetAnalytics.f();
    }
}
