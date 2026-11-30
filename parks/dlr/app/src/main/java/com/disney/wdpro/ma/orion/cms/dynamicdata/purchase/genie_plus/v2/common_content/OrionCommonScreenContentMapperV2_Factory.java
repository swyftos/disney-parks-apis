package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCommonScreenContentMapperV2_Factory implements e<OrionCommonScreenContentMapperV2> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors>> gateErrorsMapperProvider;
    private final j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> geniePlusProductMapperProvider;
    private final j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> loaderMapperProvider;

    private OrionCommonScreenContentMapperV2_Factory(j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> jVar, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> jVar3, j<MAAssetCache<OrionCMSDocument>> jVar4) {
        this.loaderMapperProvider = jVar;
        this.gateErrorsMapperProvider = jVar2;
        this.geniePlusProductMapperProvider = jVar3;
        this.assetCacheProvider = jVar4;
    }

    public static OrionCommonScreenContentMapperV2_Factory create(j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> jVar, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> jVar3, j<MAAssetCache<OrionCMSDocument>> jVar4) {
        return new OrionCommonScreenContentMapperV2_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionCommonScreenContentMapperV2 newInstance(ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> modelMapper, ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors> modelMapper2, ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> modelMapper3, MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionCommonScreenContentMapperV2(modelMapper, modelMapper2, modelMapper3, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonScreenContentMapperV2 m222get() {
        return newInstance((ModelMapper) this.loaderMapperProvider.get(), (ModelMapper) this.gateErrorsMapperProvider.get(), (ModelMapper) this.geniePlusProductMapperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
