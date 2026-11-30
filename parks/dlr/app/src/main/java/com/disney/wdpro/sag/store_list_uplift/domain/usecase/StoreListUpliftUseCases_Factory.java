package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftUseCases_Factory implements e<StoreListUpliftUseCases> {
    private final j<BuildStoreListFullScreenErrorUseCase> buildFullScreenErrorProvider;
    private final j<BuildNeedHelpSectionUseCase> buildNeedHelpSectionProvider;
    private final j<BuildStoreListToolbarUseCase> buildStoreListToolbarProvider;
    private final j<GetClosestFacilityLocationUseCase> getClosestFacilityLocationProvider;
    private final j<GetFacilityStoresUseCase> getFacilityStoresProvider;
    private final j<GetParticipantStoresUseCase> getParticipantStoresProvider;

    private StoreListUpliftUseCases_Factory(j<GetFacilityStoresUseCase> jVar, j<GetParticipantStoresUseCase> jVar2, j<BuildStoreListToolbarUseCase> jVar3, j<BuildNeedHelpSectionUseCase> jVar4, j<GetClosestFacilityLocationUseCase> jVar5, j<BuildStoreListFullScreenErrorUseCase> jVar6) {
        this.getFacilityStoresProvider = jVar;
        this.getParticipantStoresProvider = jVar2;
        this.buildStoreListToolbarProvider = jVar3;
        this.buildNeedHelpSectionProvider = jVar4;
        this.getClosestFacilityLocationProvider = jVar5;
        this.buildFullScreenErrorProvider = jVar6;
    }

    public static StoreListUpliftUseCases_Factory create(j<GetFacilityStoresUseCase> jVar, j<GetParticipantStoresUseCase> jVar2, j<BuildStoreListToolbarUseCase> jVar3, j<BuildNeedHelpSectionUseCase> jVar4, j<GetClosestFacilityLocationUseCase> jVar5, j<BuildStoreListFullScreenErrorUseCase> jVar6) {
        return new StoreListUpliftUseCases_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static StoreListUpliftUseCases newInstance(GetFacilityStoresUseCase getFacilityStoresUseCase, GetParticipantStoresUseCase getParticipantStoresUseCase, BuildStoreListToolbarUseCase buildStoreListToolbarUseCase, BuildNeedHelpSectionUseCase buildNeedHelpSectionUseCase, GetClosestFacilityLocationUseCase getClosestFacilityLocationUseCase, BuildStoreListFullScreenErrorUseCase buildStoreListFullScreenErrorUseCase) {
        return new StoreListUpliftUseCases(getFacilityStoresUseCase, getParticipantStoresUseCase, buildStoreListToolbarUseCase, buildNeedHelpSectionUseCase, getClosestFacilityLocationUseCase, buildStoreListFullScreenErrorUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftUseCases m309get() {
        return newInstance((GetFacilityStoresUseCase) this.getFacilityStoresProvider.get(), (GetParticipantStoresUseCase) this.getParticipantStoresProvider.get(), (BuildStoreListToolbarUseCase) this.buildStoreListToolbarProvider.get(), (BuildNeedHelpSectionUseCase) this.buildNeedHelpSectionProvider.get(), (GetClosestFacilityLocationUseCase) this.getClosestFacilityLocationProvider.get(), (BuildStoreListFullScreenErrorUseCase) this.buildFullScreenErrorProvider.get());
    }
}
