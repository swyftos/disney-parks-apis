package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class CompleteFiltersUseCase_Factory implements e<CompleteFiltersUseCase> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<MobileOrderLocationsRepository> repositoryProvider;

    private CompleteFiltersUseCase_Factory(j<MobileOrderLocationsRepository> jVar, j<MobileOrderFiltersRepository> jVar2) {
        this.repositoryProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
    }

    public static CompleteFiltersUseCase_Factory create(j<MobileOrderLocationsRepository> jVar, j<MobileOrderFiltersRepository> jVar2) {
        return new CompleteFiltersUseCase_Factory(jVar, jVar2);
    }

    public static CompleteFiltersUseCase newInstance(MobileOrderLocationsRepository mobileOrderLocationsRepository, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return new CompleteFiltersUseCase(mobileOrderLocationsRepository, mobileOrderFiltersRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CompleteFiltersUseCase m149get() {
        return newInstance((MobileOrderLocationsRepository) this.repositoryProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
