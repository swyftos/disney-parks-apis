package com.disney.wdpro.ma.orion.ui.party.change.v2.di.fragment;

import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderInformationV2Repository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionOrderInformationV2UseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderInformationV2UseCase$orion_ui_releaseFactory implements e<OrionOrderInformationV2UseCase> {
    private final OrionChangePartyGO2FragmentDomainModule module;
    private final j<OrionOrderInformationV2Repository> repositoryProvider;

    private OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderInformationV2UseCase$orion_ui_releaseFactory(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionOrderInformationV2Repository> jVar) {
        this.module = orionChangePartyGO2FragmentDomainModule;
        this.repositoryProvider = jVar;
    }

    public static OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderInformationV2UseCase$orion_ui_releaseFactory create(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionOrderInformationV2Repository> jVar) {
        return new OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderInformationV2UseCase$orion_ui_releaseFactory(orionChangePartyGO2FragmentDomainModule, jVar);
    }

    public static OrionOrderInformationV2UseCase providesOrionOrderInformationV2UseCase$orion_ui_release(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, OrionOrderInformationV2Repository orionOrderInformationV2Repository) {
        return (OrionOrderInformationV2UseCase) i.e(orionChangePartyGO2FragmentDomainModule.providesOrionOrderInformationV2UseCase$orion_ui_release(orionOrderInformationV2Repository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationV2UseCase m640get() {
        return providesOrionOrderInformationV2UseCase$orion_ui_release(this.module, (OrionOrderInformationV2Repository) this.repositoryProvider.get());
    }
}
