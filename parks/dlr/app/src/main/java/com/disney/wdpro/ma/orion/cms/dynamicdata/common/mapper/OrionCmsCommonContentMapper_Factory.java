package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCmsCommonContentMapper_Factory implements e<OrionCmsCommonContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> assetTypeMapperProvider;
    private final j<o> crashHelperProvider;

    private OrionCmsCommonContentMapper_Factory(j<o> jVar, j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> jVar2, j<MAAssetCache<OrionCMSDocument>> jVar3) {
        this.crashHelperProvider = jVar;
        this.assetTypeMapperProvider = jVar2;
        this.assetCacheProvider = jVar3;
    }

    public static OrionCmsCommonContentMapper_Factory create(j<o> jVar, j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> jVar2, j<MAAssetCache<OrionCMSDocument>> jVar3) {
        return new OrionCmsCommonContentMapper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionCmsCommonContentMapper newInstance(o oVar, ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper, MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionCmsCommonContentMapper(oVar, modelMapper, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCmsCommonContentMapper m18get() {
        return newInstance((o) this.crashHelperProvider.get(), (ModelMapper) this.assetTypeMapperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
