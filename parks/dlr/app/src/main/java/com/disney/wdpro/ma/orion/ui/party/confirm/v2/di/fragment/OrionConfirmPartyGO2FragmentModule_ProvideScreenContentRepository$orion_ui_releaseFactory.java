package com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment;

import com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2.OrionGeniePlusV2PartySelectionScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2FragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent>> {
    private final OrionConfirmPartyGO2FragmentModule module;
    private final j<OrionGeniePlusV2PartySelectionScreenContentRepository> screenContentRepositoryProvider;

    private OrionConfirmPartyGO2FragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionGeniePlusV2PartySelectionScreenContentRepository> jVar) {
        this.module = orionConfirmPartyGO2FragmentModule;
        this.screenContentRepositoryProvider = jVar;
    }

    public static OrionConfirmPartyGO2FragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionGeniePlusV2PartySelectionScreenContentRepository> jVar) {
        return new OrionConfirmPartyGO2FragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionConfirmPartyGO2FragmentModule, jVar);
    }

    public static MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent> provideScreenContentRepository$orion_ui_release(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, OrionGeniePlusV2PartySelectionScreenContentRepository orionGeniePlusV2PartySelectionScreenContentRepository) {
        return (MAScreenContentSuspendRepository) i.e(orionConfirmPartyGO2FragmentModule.provideScreenContentRepository$orion_ui_release(orionGeniePlusV2PartySelectionScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent> m698get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (OrionGeniePlusV2PartySelectionScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
