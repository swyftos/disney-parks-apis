package com.disney.wdpro.opp.dine.mvvm.home.presentation.map.di;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManagerImpl;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/di/MobileOrderHomeMapFragmentModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lmp/l;", "homeMapAnalytics", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;", "utils", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/map/MobileOrderHomeMapAnalyticsManager;", "provideMobileOrderHomeMapAnalyticsManager", "(Lmp/l;Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;)Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/map/MobileOrderHomeMapAnalyticsManager;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeMapFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderHomeMapAnalyticsManager provideMobileOrderHomeMapAnalyticsManager(@NotNull l homeMapAnalytics, @NotNull MobileOrderHomeAnalyticsUtils utils, @NotNull MobileOrderFiltersRepository filtersRepository) {
        Intrinsics.checkNotNullParameter(homeMapAnalytics, "homeMapAnalytics");
        Intrinsics.checkNotNullParameter(utils, "utils");
        Intrinsics.checkNotNullParameter(filtersRepository, "filtersRepository");
        return new MobileOrderHomeMapAnalyticsManagerImpl(homeMapAnalytics, utils, filtersRepository);
    }
}
