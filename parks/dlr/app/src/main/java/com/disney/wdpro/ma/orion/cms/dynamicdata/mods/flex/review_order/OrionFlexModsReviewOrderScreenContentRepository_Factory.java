package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.review_order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionFlexModsReviewOrderScreenContentRepository_Factory implements e<OrionFlexModsReviewOrderScreenContentRepository> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> assetTypeMapperProvider;
    private final j<ModelMapper<CommonContent, OrionCommonContent>> commonContentMapperProvider;
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;

    private OrionFlexModsReviewOrderScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> jVar3, j<MAAssetCache<OrionCMSDocument>> jVar4, j<o> jVar5) {
        this.dynamicDataDaoProvider = jVar;
        this.commonContentMapperProvider = jVar2;
        this.assetTypeMapperProvider = jVar3;
        this.assetCacheProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OrionFlexModsReviewOrderScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> jVar3, j<MAAssetCache<OrionCMSDocument>> jVar4, j<o> jVar5) {
        return new OrionFlexModsReviewOrderScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionFlexModsReviewOrderScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<CommonContent, OrionCommonContent> modelMapper, ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper2, MAAssetCache<OrionCMSDocument> mAAssetCache, o oVar) {
        return new OrionFlexModsReviewOrderScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2, mAAssetCache, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewOrderScreenContentRepository m202get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.commonContentMapperProvider.get(), (ModelMapper) this.assetTypeMapperProvider.get(), (MAAssetCache) this.assetCacheProvider.get(), (o) this.crashHelperProvider.get());
    }
}
