package com.disney.wdpro.ma.das.cms.dynamicdata.legal;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.RawLegalDetailsContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsScreenContent;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasLegalScreenContentRepository_Factory implements e<DasLegalScreenContentRepository> {
    private final j<ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent>> contentMapperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataProvider;

    private DasLegalScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent>> jVar2) {
        this.dynamicDataProvider = jVar;
        this.contentMapperProvider = jVar2;
    }

    public static DasLegalScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent>> jVar2) {
        return new DasLegalScreenContentRepository_Factory(jVar, jVar2);
    }

    public static DasLegalScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent> modelMapper) {
        return new DasLegalScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasLegalScreenContentRepository m42get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.contentMapperProvider.get());
    }
}
