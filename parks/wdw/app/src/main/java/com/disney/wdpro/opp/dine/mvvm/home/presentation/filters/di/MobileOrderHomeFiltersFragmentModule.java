package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManagerImpl;
import cq.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/di/MobileOrderHomeFiltersFragmentModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcq/h;", "analyticsScreen", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManager;", "providesFilterSheetAnalyticsManager", "(Lcq/h;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;)Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManager;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeFiltersFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderHomeFiltersSheetAnalyticsManager providesFilterSheetAnalyticsManager(@NotNull h analyticsScreen, @NotNull MobileOrderFiltersRepository filtersRepository) {
        Intrinsics.checkNotNullParameter(analyticsScreen, "analyticsScreen");
        Intrinsics.checkNotNullParameter(filtersRepository, "filtersRepository");
        return new MobileOrderHomeFiltersSheetAnalyticsManagerImpl(analyticsScreen, filtersRepository);
    }
}
