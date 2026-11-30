package com.disney.wdpro.ma.orion.ui.party.change.v2.di.fragment;

import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderInformationV2Repository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderInformationV2RepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyGO2FragmentDomainModule_ProvideOrionOrderInformationV2Repository$orion_ui_releaseFactory implements e<OrionOrderInformationV2Repository> {
    private final OrionChangePartyGO2FragmentDomainModule module;
    private final j<OrionOrderInformationV2RepositoryImpl> orionOrderInformationV2RepositoryImplProvider;

    private OrionChangePartyGO2FragmentDomainModule_ProvideOrionOrderInformationV2Repository$orion_ui_releaseFactory(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionOrderInformationV2RepositoryImpl> jVar) {
        this.module = orionChangePartyGO2FragmentDomainModule;
        this.orionOrderInformationV2RepositoryImplProvider = jVar;
    }

    public static OrionChangePartyGO2FragmentDomainModule_ProvideOrionOrderInformationV2Repository$orion_ui_releaseFactory create(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionOrderInformationV2RepositoryImpl> jVar) {
        return new OrionChangePartyGO2FragmentDomainModule_ProvideOrionOrderInformationV2Repository$orion_ui_releaseFactory(orionChangePartyGO2FragmentDomainModule, jVar);
    }

    public static OrionOrderInformationV2Repository provideOrionOrderInformationV2Repository$orion_ui_release(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, OrionOrderInformationV2RepositoryImpl orionOrderInformationV2RepositoryImpl) {
        return (OrionOrderInformationV2Repository) i.e(orionChangePartyGO2FragmentDomainModule.provideOrionOrderInformationV2Repository$orion_ui_release(orionOrderInformationV2RepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationV2Repository m638get() {
        return provideOrionOrderInformationV2Repository$orion_ui_release(this.module, (OrionOrderInformationV2RepositoryImpl) this.orionOrderInformationV2RepositoryImplProvider.get());
    }
}
