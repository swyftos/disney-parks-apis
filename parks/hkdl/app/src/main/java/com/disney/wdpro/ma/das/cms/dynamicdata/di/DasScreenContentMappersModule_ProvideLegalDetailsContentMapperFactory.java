package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.RawLegalDetailsContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsScreenContent;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasScreenContentMappersModule_ProvideLegalDetailsContentMapperFactory implements e<ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent>> {
    private final DasScreenContentMappersModule module;

    private DasScreenContentMappersModule_ProvideLegalDetailsContentMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule) {
        this.module = dasScreenContentMappersModule;
    }

    public static DasScreenContentMappersModule_ProvideLegalDetailsContentMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule) {
        return new DasScreenContentMappersModule_ProvideLegalDetailsContentMapperFactory(dasScreenContentMappersModule);
    }

    public static ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent> provideLegalDetailsContentMapper(DasScreenContentMappersModule dasScreenContentMappersModule) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.provideLegalDetailsContentMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent> m32get() {
        return provideLegalDetailsContentMapper(this.module);
    }
}
