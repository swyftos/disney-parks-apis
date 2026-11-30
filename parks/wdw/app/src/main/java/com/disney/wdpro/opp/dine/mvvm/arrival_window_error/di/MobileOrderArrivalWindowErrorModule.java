package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.AnalyticsDataProviderUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.AnalyticsDataProviderUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.BuildArrivalWindowErrorHeaderUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.BuildArrivalWindowErrorModelsUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.InitComponentsUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.MobileOrderArrivalWindowErrorUseCases;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.NavigateToMenuUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.ThawRecommendedOfferUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J8\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideRecommendArrivalWindowRepository", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "provideAnalyticsDataProviderUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/AnalyticsDataProviderUseCase;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/AnalyticsDataProviderUseCaseImpl;", "provideUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/MobileOrderArrivalWindowErrorUseCases;", "initComponentsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/InitComponentsUseCase;", "buildFacilityHeaderUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorHeaderUseCaseImpl;", "buildArrivalWindowErrorModelsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorModelsUseCase;", "navigateToMenuUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/NavigateToMenuUseCase;", "thawRecommendedOfferUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ThawRecommendedOfferUseCase;", "analyticsDataProviderUseCase", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderArrivalWindowErrorModule {
    public static final int $stable = 0;

    @NotNull
    public final AnalyticsDataProviderUseCase provideAnalyticsDataProviderUseCase(@NotNull AnalyticsDataProviderUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderArrivalWindowErrorRepository provideRecommendArrivalWindowRepository() {
        return new MobileOrderArrivalWindowErrorRepositoryImpl();
    }

    @NotNull
    public final MobileOrderArrivalWindowErrorUseCases provideUseCases(@NotNull InitComponentsUseCase initComponentsUseCase, @NotNull BuildArrivalWindowErrorHeaderUseCaseImpl buildFacilityHeaderUseCase, @NotNull BuildArrivalWindowErrorModelsUseCase buildArrivalWindowErrorModelsUseCase, @NotNull NavigateToMenuUseCase navigateToMenuUseCase, @NotNull ThawRecommendedOfferUseCase thawRecommendedOfferUseCase, @NotNull AnalyticsDataProviderUseCase analyticsDataProviderUseCase) {
        Intrinsics.checkNotNullParameter(initComponentsUseCase, "initComponentsUseCase");
        Intrinsics.checkNotNullParameter(buildFacilityHeaderUseCase, "buildFacilityHeaderUseCase");
        Intrinsics.checkNotNullParameter(buildArrivalWindowErrorModelsUseCase, "buildArrivalWindowErrorModelsUseCase");
        Intrinsics.checkNotNullParameter(navigateToMenuUseCase, "navigateToMenuUseCase");
        Intrinsics.checkNotNullParameter(thawRecommendedOfferUseCase, "thawRecommendedOfferUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataProviderUseCase, "analyticsDataProviderUseCase");
        return new MobileOrderArrivalWindowErrorUseCases(initComponentsUseCase, buildFacilityHeaderUseCase, buildArrivalWindowErrorModelsUseCase, navigateToMenuUseCase, thawRecommendedOfferUseCase, analyticsDataProviderUseCase);
    }
}
