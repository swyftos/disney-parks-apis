package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.PrimaryGuest;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionCmsToSpecficContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionSpecificContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasScreenContentMappersModule_ProvidePrimarySelectionMapperFactory implements e<ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent>> {
    private final j<DasPrimarySelectionCmsToSpecficContentMapper> contentMapperProvider;
    private final DasScreenContentMappersModule module;

    private DasScreenContentMappersModule_ProvidePrimarySelectionMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasPrimarySelectionCmsToSpecficContentMapper> jVar) {
        this.module = dasScreenContentMappersModule;
        this.contentMapperProvider = jVar;
    }

    public static DasScreenContentMappersModule_ProvidePrimarySelectionMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasPrimarySelectionCmsToSpecficContentMapper> jVar) {
        return new DasScreenContentMappersModule_ProvidePrimarySelectionMapperFactory(dasScreenContentMappersModule, jVar);
    }

    public static ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent> providePrimarySelectionMapper(DasScreenContentMappersModule dasScreenContentMappersModule, DasPrimarySelectionCmsToSpecficContentMapper dasPrimarySelectionCmsToSpecficContentMapper) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.providePrimarySelectionMapper(dasPrimarySelectionCmsToSpecficContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent> m230get() {
        return providePrimarySelectionMapper(this.module, (DasPrimarySelectionCmsToSpecficContentMapper) this.contentMapperProvider.get());
    }
}
