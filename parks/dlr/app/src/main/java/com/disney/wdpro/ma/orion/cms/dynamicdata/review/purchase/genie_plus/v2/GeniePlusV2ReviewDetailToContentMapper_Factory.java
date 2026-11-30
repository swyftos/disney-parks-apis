package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class GeniePlusV2ReviewDetailToContentMapper_Factory implements e<GeniePlusV2ReviewDetailToContentMapper> {
    private final j<MAAssetCache<OrionCMSGeniePlusV2Document>> assetCacheProvider;
    private final j<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent>> emptyStateMapperProvider;
    private final j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> errorBannersMapperProvider;
    private final j<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent>> experienceLoadingFailedErrorMapperProvider;
    private final j<ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent>> importantDetailsContentMapperProvider;
    private final j<ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent>> singleOptionDialogMapperProvider;
    private final j<ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent>> twoOptionDialogMapperProvider;

    private GeniePlusV2ReviewDetailToContentMapper_Factory(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent>> jVar2, j<ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent>> jVar3, j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> jVar4, j<ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent>> jVar5, j<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent>> jVar6, j<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent>> jVar7) {
        this.assetCacheProvider = jVar;
        this.twoOptionDialogMapperProvider = jVar2;
        this.singleOptionDialogMapperProvider = jVar3;
        this.errorBannersMapperProvider = jVar4;
        this.importantDetailsContentMapperProvider = jVar5;
        this.emptyStateMapperProvider = jVar6;
        this.experienceLoadingFailedErrorMapperProvider = jVar7;
    }

    public static GeniePlusV2ReviewDetailToContentMapper_Factory create(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent>> jVar2, j<ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent>> jVar3, j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> jVar4, j<ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent>> jVar5, j<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent>> jVar6, j<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent>> jVar7) {
        return new GeniePlusV2ReviewDetailToContentMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static GeniePlusV2ReviewDetailToContentMapper newInstance(MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache, ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent> modelMapper, ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> modelMapper2, ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> modelMapper3, ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> modelMapper4, ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent> modelMapper5, ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent> modelMapper6) {
        return new GeniePlusV2ReviewDetailToContentMapper(mAAssetCache, modelMapper, modelMapper2, modelMapper3, modelMapper4, modelMapper5, modelMapper6);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2ReviewDetailToContentMapper m237get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get(), (ModelMapper) this.twoOptionDialogMapperProvider.get(), (ModelMapper) this.singleOptionDialogMapperProvider.get(), (ModelMapper) this.errorBannersMapperProvider.get(), (ModelMapper) this.importantDetailsContentMapperProvider.get(), (ModelMapper) this.emptyStateMapperProvider.get(), (ModelMapper) this.experienceLoadingFailedErrorMapperProvider.get());
    }
}
