package com.disney.wdpro.opp.dine.mvvm.home.presentation.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.CompleteFiltersUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FilterLocationsUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FreezeArrivalTimeWindowUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.GetHomeListTogglesUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.GetQuickFiltersUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.IsGuestOnPropertyUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationServicesStateUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.ToggleFilterUseCase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeActivityModule_ProvideHomeUseCasesFactory implements e<MobileOrderHomeUseCases> {
    private final j<CompleteFiltersUseCase> completeFiltersUseCaseProvider;
    private final j<FetchHomeLocationsUseCase> fetchListLocationsUseCaseProvider;
    private final j<FilterLocationsUseCase> filterLocationsUseCaseProvider;
    private final j<FreezeArrivalTimeWindowUseCase> freezeArrivalTimeWindowUseCaseProvider;
    private final j<GetHomeListTogglesUseCase> getHomeListTogglesUseCaseProvider;
    private final j<GetQuickFiltersUseCase> getQuickFiltersUseCaseProvider;
    private final j<IsGuestOnPropertyUseCase> isGuestOnPropertyUseCaseProvider;
    private final j<LocationServicesStateUseCase> locationServicesStateUseCaseProvider;
    private final MobileOrderHomeActivityModule module;
    private final j<ToggleFilterUseCase> toggleFilterUseCaseProvider;

    private MobileOrderHomeActivityModule_ProvideHomeUseCasesFactory(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, j<FetchHomeLocationsUseCase> jVar, j<GetHomeListTogglesUseCase> jVar2, j<GetQuickFiltersUseCase> jVar3, j<CompleteFiltersUseCase> jVar4, j<ToggleFilterUseCase> jVar5, j<IsGuestOnPropertyUseCase> jVar6, j<FreezeArrivalTimeWindowUseCase> jVar7, j<FilterLocationsUseCase> jVar8, j<LocationServicesStateUseCase> jVar9) {
        this.module = mobileOrderHomeActivityModule;
        this.fetchListLocationsUseCaseProvider = jVar;
        this.getHomeListTogglesUseCaseProvider = jVar2;
        this.getQuickFiltersUseCaseProvider = jVar3;
        this.completeFiltersUseCaseProvider = jVar4;
        this.toggleFilterUseCaseProvider = jVar5;
        this.isGuestOnPropertyUseCaseProvider = jVar6;
        this.freezeArrivalTimeWindowUseCaseProvider = jVar7;
        this.filterLocationsUseCaseProvider = jVar8;
        this.locationServicesStateUseCaseProvider = jVar9;
    }

    public static MobileOrderHomeActivityModule_ProvideHomeUseCasesFactory create(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, j<FetchHomeLocationsUseCase> jVar, j<GetHomeListTogglesUseCase> jVar2, j<GetQuickFiltersUseCase> jVar3, j<CompleteFiltersUseCase> jVar4, j<ToggleFilterUseCase> jVar5, j<IsGuestOnPropertyUseCase> jVar6, j<FreezeArrivalTimeWindowUseCase> jVar7, j<FilterLocationsUseCase> jVar8, j<LocationServicesStateUseCase> jVar9) {
        return new MobileOrderHomeActivityModule_ProvideHomeUseCasesFactory(mobileOrderHomeActivityModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static MobileOrderHomeUseCases provideHomeUseCases(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, FetchHomeLocationsUseCase fetchHomeLocationsUseCase, GetHomeListTogglesUseCase getHomeListTogglesUseCase, GetQuickFiltersUseCase getQuickFiltersUseCase, CompleteFiltersUseCase completeFiltersUseCase, ToggleFilterUseCase toggleFilterUseCase, IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase, FilterLocationsUseCase filterLocationsUseCase, LocationServicesStateUseCase locationServicesStateUseCase) {
        return (MobileOrderHomeUseCases) i.e(mobileOrderHomeActivityModule.provideHomeUseCases(fetchHomeLocationsUseCase, getHomeListTogglesUseCase, getQuickFiltersUseCase, completeFiltersUseCase, toggleFilterUseCase, isGuestOnPropertyUseCase, freezeArrivalTimeWindowUseCase, filterLocationsUseCase, locationServicesStateUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeUseCases m164get() {
        return provideHomeUseCases(this.module, (FetchHomeLocationsUseCase) this.fetchListLocationsUseCaseProvider.get(), (GetHomeListTogglesUseCase) this.getHomeListTogglesUseCaseProvider.get(), (GetQuickFiltersUseCase) this.getQuickFiltersUseCaseProvider.get(), (CompleteFiltersUseCase) this.completeFiltersUseCaseProvider.get(), (ToggleFilterUseCase) this.toggleFilterUseCaseProvider.get(), (IsGuestOnPropertyUseCase) this.isGuestOnPropertyUseCaseProvider.get(), (FreezeArrivalTimeWindowUseCase) this.freezeArrivalTimeWindowUseCaseProvider.get(), (FilterLocationsUseCase) this.filterLocationsUseCaseProvider.get(), (LocationServicesStateUseCase) this.locationServicesStateUseCaseProvider.get());
    }
}
