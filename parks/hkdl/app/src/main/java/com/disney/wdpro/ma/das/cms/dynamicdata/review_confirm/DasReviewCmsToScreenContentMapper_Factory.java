package com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCmsTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasTextWithIcon;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasReviewCmsToScreenContentMapper_Factory implements e<DasReviewCmsToScreenContentMapper> {
    private final j<MAAssetCache<DasCMSDocument>> assetCacheProvider;
    private final j<ModelMapper<DasCmsTextWithIcon, DasTextWithIcon>> assetTypeMapperProvider;
    private final j<n> crashHelperProvider;

    private DasReviewCmsToScreenContentMapper_Factory(j<n> jVar, j<ModelMapper<DasCmsTextWithIcon, DasTextWithIcon>> jVar2, j<MAAssetCache<DasCMSDocument>> jVar3) {
        this.crashHelperProvider = jVar;
        this.assetTypeMapperProvider = jVar2;
        this.assetCacheProvider = jVar3;
    }

    public static DasReviewCmsToScreenContentMapper_Factory create(j<n> jVar, j<ModelMapper<DasCmsTextWithIcon, DasTextWithIcon>> jVar2, j<MAAssetCache<DasCMSDocument>> jVar3) {
        return new DasReviewCmsToScreenContentMapper_Factory(jVar, jVar2, jVar3);
    }

    public static DasReviewCmsToScreenContentMapper newInstance(n nVar, ModelMapper<DasCmsTextWithIcon, DasTextWithIcon> modelMapper, MAAssetCache<DasCMSDocument> mAAssetCache) {
        return new DasReviewCmsToScreenContentMapper(nVar, modelMapper, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasReviewCmsToScreenContentMapper m47get() {
        return newInstance((n) this.crashHelperProvider.get(), (ModelMapper) this.assetTypeMapperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
