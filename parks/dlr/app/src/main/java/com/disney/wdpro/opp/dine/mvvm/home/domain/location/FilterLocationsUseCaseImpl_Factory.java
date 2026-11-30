package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FilterLocationsUseCaseImpl_Factory implements e<FilterLocationsUseCaseImpl> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<IsGuestOnPropertyUseCase> isGuestOnPropertyUseCaseProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private FilterLocationsUseCaseImpl_Factory(j<IsGuestOnPropertyUseCase> jVar, j<MobileOrderFiltersRepository> jVar2, j<OppTimeFormatter> jVar3) {
        this.isGuestOnPropertyUseCaseProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
        this.oppTimeFormatterProvider = jVar3;
    }

    public static FilterLocationsUseCaseImpl_Factory create(j<IsGuestOnPropertyUseCase> jVar, j<MobileOrderFiltersRepository> jVar2, j<OppTimeFormatter> jVar3) {
        return new FilterLocationsUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static FilterLocationsUseCaseImpl newInstance(IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, MobileOrderFiltersRepository mobileOrderFiltersRepository, OppTimeFormatter oppTimeFormatter) {
        return new FilterLocationsUseCaseImpl(isGuestOnPropertyUseCase, mobileOrderFiltersRepository, oppTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FilterLocationsUseCaseImpl m151get() {
        return newInstance((IsGuestOnPropertyUseCase) this.isGuestOnPropertyUseCaseProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get());
    }
}
