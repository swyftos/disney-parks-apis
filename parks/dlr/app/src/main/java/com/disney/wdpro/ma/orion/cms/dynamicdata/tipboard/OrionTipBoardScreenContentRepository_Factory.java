package com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard;

import com.disney.wdpro.ma.assets.adapter.background.MABackgroundToDrawableSpecMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionCMSBrcCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionTipBoardScreenContentRepository_Factory implements e<OrionTipBoardScreenContentRepository> {
    private final j<MABackgroundToDrawableSpecMapper> backgroundMapperProvider;
    private final j<MagicAccessDynamicData<OrionCMSBrcCommonDocument>> brcCommonDaoProvider;
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSBannerGeniePlusV2Document>> documentBannerV2DaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> documentBundleBannerDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final j<ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent>> screenContentMapperProvider;

    private OrionTipBoardScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionCMSBannerGeniePlusV2Document>> jVar2, j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar3, j<MagicAccessDynamicData<OrionCMSBrcCommonDocument>> jVar4, j<ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent>> jVar5, j<MABackgroundToDrawableSpecMapper> jVar6, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar7, j<MAParkAppConfiguration> jVar8) {
        this.dynamicDataDatasourceProvider = jVar;
        this.documentBannerV2DaoProvider = jVar2;
        this.documentBundleBannerDaoProvider = jVar3;
        this.brcCommonDaoProvider = jVar4;
        this.screenContentMapperProvider = jVar5;
        this.backgroundMapperProvider = jVar6;
        this.configDaoProvider = jVar7;
        this.maParkAppConfigurationProvider = jVar8;
    }

    public static OrionTipBoardScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionCMSBannerGeniePlusV2Document>> jVar2, j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar3, j<MagicAccessDynamicData<OrionCMSBrcCommonDocument>> jVar4, j<ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent>> jVar5, j<MABackgroundToDrawableSpecMapper> jVar6, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar7, j<MAParkAppConfiguration> jVar8) {
        return new OrionTipBoardScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionTipBoardScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSBannerGeniePlusV2Document> magicAccessDynamicData2, MagicAccessDynamicData<OrionCMSBundleBannerDocument> magicAccessDynamicData3, MagicAccessDynamicData<OrionCMSBrcCommonDocument> magicAccessDynamicData4, ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent> modelMapper, MABackgroundToDrawableSpecMapper mABackgroundToDrawableSpecMapper, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData5, MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionTipBoardScreenContentRepository(magicAccessDynamicData, magicAccessDynamicData2, magicAccessDynamicData3, magicAccessDynamicData4, modelMapper, mABackgroundToDrawableSpecMapper, magicAccessDynamicData5, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardScreenContentRepository m245get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (MagicAccessDynamicData) this.documentBannerV2DaoProvider.get(), (MagicAccessDynamicData) this.documentBundleBannerDaoProvider.get(), (MagicAccessDynamicData) this.brcCommonDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get(), (MABackgroundToDrawableSpecMapper) this.backgroundMapperProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
