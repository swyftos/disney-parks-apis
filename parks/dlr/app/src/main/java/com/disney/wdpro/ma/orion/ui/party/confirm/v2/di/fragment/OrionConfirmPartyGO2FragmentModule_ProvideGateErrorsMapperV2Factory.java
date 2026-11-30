package com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment;

import com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2.OrionGeniePlusV2PartySelectionScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2FragmentModule_ProvideGateErrorsMapperV2Factory implements e<ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent>> {
    private final j<OrionGeniePlusV2PartySelectionScreenContentMapper> mapperProvider;
    private final OrionConfirmPartyGO2FragmentModule module;

    private OrionConfirmPartyGO2FragmentModule_ProvideGateErrorsMapperV2Factory(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionGeniePlusV2PartySelectionScreenContentMapper> jVar) {
        this.module = orionConfirmPartyGO2FragmentModule;
        this.mapperProvider = jVar;
    }

    public static OrionConfirmPartyGO2FragmentModule_ProvideGateErrorsMapperV2Factory create(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionGeniePlusV2PartySelectionScreenContentMapper> jVar) {
        return new OrionConfirmPartyGO2FragmentModule_ProvideGateErrorsMapperV2Factory(orionConfirmPartyGO2FragmentModule, jVar);
    }

    public static ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent> provideGateErrorsMapperV2(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, OrionGeniePlusV2PartySelectionScreenContentMapper orionGeniePlusV2PartySelectionScreenContentMapper) {
        return (ModelMapper) i.e(orionConfirmPartyGO2FragmentModule.provideGateErrorsMapperV2(orionGeniePlusV2PartySelectionScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent> m694get() {
        return provideGateErrorsMapperV2(this.module, (OrionGeniePlusV2PartySelectionScreenContentMapper) this.mapperProvider.get());
    }
}
