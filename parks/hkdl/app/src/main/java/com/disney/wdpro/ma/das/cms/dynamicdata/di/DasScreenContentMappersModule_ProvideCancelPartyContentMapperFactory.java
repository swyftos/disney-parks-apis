package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelGuestCmsToCancelSpecificContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelPartySpecificContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasScreenContentMappersModule_ProvideCancelPartyContentMapperFactory implements e<ModelMapper<CancelParty, DasCancelPartySpecificContent>> {
    private final j<DasCancelGuestCmsToCancelSpecificContentMapper> contentMapperProvider;
    private final DasScreenContentMappersModule module;

    private DasScreenContentMappersModule_ProvideCancelPartyContentMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasCancelGuestCmsToCancelSpecificContentMapper> jVar) {
        this.module = dasScreenContentMappersModule;
        this.contentMapperProvider = jVar;
    }

    public static DasScreenContentMappersModule_ProvideCancelPartyContentMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasCancelGuestCmsToCancelSpecificContentMapper> jVar) {
        return new DasScreenContentMappersModule_ProvideCancelPartyContentMapperFactory(dasScreenContentMappersModule, jVar);
    }

    public static ModelMapper<CancelParty, DasCancelPartySpecificContent> provideCancelPartyContentMapper(DasScreenContentMappersModule dasScreenContentMappersModule, DasCancelGuestCmsToCancelSpecificContentMapper dasCancelGuestCmsToCancelSpecificContentMapper) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.provideCancelPartyContentMapper(dasCancelGuestCmsToCancelSpecificContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<CancelParty, DasCancelPartySpecificContent> m29get() {
        return provideCancelPartyContentMapper(this.module, (DasCancelGuestCmsToCancelSpecificContentMapper) this.contentMapperProvider.get());
    }
}
