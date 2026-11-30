package com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionCmsTextWithIconMapper;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionTipBoardScreenContentMapper_Factory implements e<OrionTipBoardScreenContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionCmsTextWithIconMapper> textWithIconMapperProvider;

    private OrionTipBoardScreenContentMapper_Factory(j<o> jVar, j<OrionCmsTextWithIconMapper> jVar2, j<MAAssetCache<OrionCMSDocument>> jVar3) {
        this.crashHelperProvider = jVar;
        this.textWithIconMapperProvider = jVar2;
        this.assetCacheProvider = jVar3;
    }

    public static OrionTipBoardScreenContentMapper_Factory create(j<o> jVar, j<OrionCmsTextWithIconMapper> jVar2, j<MAAssetCache<OrionCMSDocument>> jVar3) {
        return new OrionTipBoardScreenContentMapper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionTipBoardScreenContentMapper newInstance(o oVar, OrionCmsTextWithIconMapper orionCmsTextWithIconMapper, MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionTipBoardScreenContentMapper(oVar, orionCmsTextWithIconMapper, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardScreenContentMapper m244get() {
        return newInstance((o) this.crashHelperProvider.get(), (OrionCmsTextWithIconMapper) this.textWithIconMapperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
