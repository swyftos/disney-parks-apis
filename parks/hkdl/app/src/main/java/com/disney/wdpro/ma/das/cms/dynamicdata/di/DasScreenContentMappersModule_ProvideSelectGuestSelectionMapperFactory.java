package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.SelectGuest;
import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasBookingPartySpecificContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasSelectGuestCmsToBookingPartySpecificContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasScreenContentMappersModule_ProvideSelectGuestSelectionMapperFactory implements e<ModelMapper<SelectGuest, DasBookingPartySpecificContent>> {
    private final j<DasSelectGuestCmsToBookingPartySpecificContentMapper> contentMapperProvider;
    private final DasScreenContentMappersModule module;

    private DasScreenContentMappersModule_ProvideSelectGuestSelectionMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasSelectGuestCmsToBookingPartySpecificContentMapper> jVar) {
        this.module = dasScreenContentMappersModule;
        this.contentMapperProvider = jVar;
    }

    public static DasScreenContentMappersModule_ProvideSelectGuestSelectionMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasSelectGuestCmsToBookingPartySpecificContentMapper> jVar) {
        return new DasScreenContentMappersModule_ProvideSelectGuestSelectionMapperFactory(dasScreenContentMappersModule, jVar);
    }

    public static ModelMapper<SelectGuest, DasBookingPartySpecificContent> provideSelectGuestSelectionMapper(DasScreenContentMappersModule dasScreenContentMappersModule, DasSelectGuestCmsToBookingPartySpecificContentMapper dasSelectGuestCmsToBookingPartySpecificContentMapper) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.provideSelectGuestSelectionMapper(dasSelectGuestCmsToBookingPartySpecificContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<SelectGuest, DasBookingPartySpecificContent> m35get() {
        return provideSelectGuestSelectionMapper(this.module, (DasSelectGuestCmsToBookingPartySpecificContentMapper) this.contentMapperProvider.get());
    }
}
