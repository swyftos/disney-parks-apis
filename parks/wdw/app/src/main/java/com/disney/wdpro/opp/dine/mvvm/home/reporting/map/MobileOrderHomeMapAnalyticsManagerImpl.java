package com.disney.wdpro.opp.dine.mvvm.home.reporting.map;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import cq.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/map/MobileOrderHomeMapAnalyticsManagerImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/map/MobileOrderHomeMapAnalyticsManager;", "Lcq/l;", "homeMapAnalytics", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;", "utils", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "<init>", "(Lcq/l;Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "expanded", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionViewHideFilters", "(Z)V", "trackActionShowList", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "idFilter", "trackActionFilterClick", "(Ljava/lang/String;)V", "Lcq/l;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeMapAnalyticsManagerImpl implements MobileOrderHomeMapAnalyticsManager {
    public static final int $stable = l.$stable;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final l homeMapAnalytics;

    @NotNull
    private final MobileOrderHomeAnalyticsUtils utils;

    @Inject
    public MobileOrderHomeMapAnalyticsManagerImpl(@NotNull l lVar, @NotNull MobileOrderHomeAnalyticsUtils mobileOrderHomeAnalyticsUtils, @NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        Intrinsics.checkNotNullParameter(lVar, "homeMapAnalytics");
        Intrinsics.checkNotNullParameter(mobileOrderHomeAnalyticsUtils, "utils");
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        this.homeMapAnalytics = lVar;
        this.utils = mobileOrderHomeAnalyticsUtils;
        this.filtersRepository = mobileOrderFiltersRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager
    public void trackActionFilterClick(@NotNull String idFilter) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        MobileOrderFilter filter = this.filtersRepository.getFilter(idFilter);
        if (filter != null) {
            this.homeMapAnalytics.d(new l.a(filter.getName(), MobileOrderHomeAnalyticsUtils.buildLocationKey$default(this.utils, null, 1, null)));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager
    public void trackActionShowList() {
        this.homeMapAnalytics.e(new l.b(MobileOrderHomeAnalyticsUtils.buildLocationKey$default(this.utils, null, 1, null)));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager
    public void trackActionViewHideFilters(boolean expanded) {
        this.homeMapAnalytics.f(new l.c(expanded, MobileOrderHomeAnalyticsUtils.buildLocationKey$default(this.utils, null, 1, null)));
    }
}
