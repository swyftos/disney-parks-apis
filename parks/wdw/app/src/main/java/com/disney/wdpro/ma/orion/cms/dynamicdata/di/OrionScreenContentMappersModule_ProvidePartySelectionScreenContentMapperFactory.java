package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.PartySelection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvidePartySelectionScreenContentMapperFactory implements e<ModelMapper<PartySelection, OrionPartySelectionScreenContent>> {
    private final OrionScreenContentMappersModule module;
    private final j<OrionPartySelectionScreenContentMapper> partySelectionContentMapperProvider;

    private OrionScreenContentMappersModule_ProvidePartySelectionScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPartySelectionScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.partySelectionContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvidePartySelectionScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPartySelectionScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvidePartySelectionScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<PartySelection, OrionPartySelectionScreenContent> providePartySelectionScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionPartySelectionScreenContentMapper orionPartySelectionScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.providePartySelectionScreenContentMapper(orionPartySelectionScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<PartySelection, OrionPartySelectionScreenContent> m142get() {
        return providePartySelectionScreenContentMapper(this.module, (OrionPartySelectionScreenContentMapper) this.partySelectionContentMapperProvider.get());
    }
}
