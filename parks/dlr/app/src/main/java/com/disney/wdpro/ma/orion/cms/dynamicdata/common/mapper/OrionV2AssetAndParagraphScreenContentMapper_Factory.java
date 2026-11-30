package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionV2AssetAndParagraphScreenContentMapper_Factory implements e<OrionV2AssetAndParagraphScreenContentMapper> {
    private final j<MAAssetCache<OrionCMSGeniePlusV2Document>> assetCacheProvider;
    private final j<OrionV2ParagraphWithHeaderAndLinkScreenContentMapper> paragraphScreenContentMapperProvider;

    private OrionV2AssetAndParagraphScreenContentMapper_Factory(j<OrionV2ParagraphWithHeaderAndLinkScreenContentMapper> jVar, j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar2) {
        this.paragraphScreenContentMapperProvider = jVar;
        this.assetCacheProvider = jVar2;
    }

    public static OrionV2AssetAndParagraphScreenContentMapper_Factory create(j<OrionV2ParagraphWithHeaderAndLinkScreenContentMapper> jVar, j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar2) {
        return new OrionV2AssetAndParagraphScreenContentMapper_Factory(jVar, jVar2);
    }

    public static OrionV2AssetAndParagraphScreenContentMapper newInstance(OrionV2ParagraphWithHeaderAndLinkScreenContentMapper orionV2ParagraphWithHeaderAndLinkScreenContentMapper, MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache) {
        return new OrionV2AssetAndParagraphScreenContentMapper(orionV2ParagraphWithHeaderAndLinkScreenContentMapper, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionV2AssetAndParagraphScreenContentMapper m25get() {
        return newInstance((OrionV2ParagraphWithHeaderAndLinkScreenContentMapper) this.paragraphScreenContentMapperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
