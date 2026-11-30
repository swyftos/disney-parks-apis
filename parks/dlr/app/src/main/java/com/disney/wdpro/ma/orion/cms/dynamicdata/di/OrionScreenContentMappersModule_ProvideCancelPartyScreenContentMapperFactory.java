package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideCancelPartyScreenContentMapperFactory implements e<ModelMapper<CancelParty, OrionCancelPartyScreenContent>> {
    private final j<OrionCancelPartyScreenContentMapper> cancelPartyContentMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideCancelPartyScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCancelPartyScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.cancelPartyContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideCancelPartyScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCancelPartyScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideCancelPartyScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<CancelParty, OrionCancelPartyScreenContent> provideCancelPartyScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionCancelPartyScreenContentMapper orionCancelPartyScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideCancelPartyScreenContentMapper(orionCancelPartyScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<CancelParty, OrionCancelPartyScreenContent> m119get() {
        return provideCancelPartyScreenContentMapper(this.module, (OrionCancelPartyScreenContentMapper) this.cancelPartyContentMapperProvider.get());
    }
}
