package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionV2AssetAndParagraphScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionV2ParagraphWithHeaderAndLinkScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusIntroScreenContentMapperV2_Factory implements e<OrionGeniePlusIntroScreenContentMapperV2> {
    private final j<OrionV2AssetAndParagraphScreenContentMapper> assetAndParagraphMapperProvider;
    private final j<MAAssetCache<OrionCMSGeniePlusV2Document>> assetCacheProvider;
    private final j<o> crashHelperProvider;
    private final j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> loaderMapperProvider;
    private final j<OrionV2ParagraphWithHeaderAndLinkScreenContentMapper> paragraphMapperProvider;

    private OrionGeniePlusIntroScreenContentMapperV2_Factory(j<o> jVar, j<OrionV2ParagraphWithHeaderAndLinkScreenContentMapper> jVar2, j<OrionV2AssetAndParagraphScreenContentMapper> jVar3, j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar4, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> jVar5) {
        this.crashHelperProvider = jVar;
        this.paragraphMapperProvider = jVar2;
        this.assetAndParagraphMapperProvider = jVar3;
        this.assetCacheProvider = jVar4;
        this.loaderMapperProvider = jVar5;
    }

    public static OrionGeniePlusIntroScreenContentMapperV2_Factory create(j<o> jVar, j<OrionV2ParagraphWithHeaderAndLinkScreenContentMapper> jVar2, j<OrionV2AssetAndParagraphScreenContentMapper> jVar3, j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar4, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> jVar5) {
        return new OrionGeniePlusIntroScreenContentMapperV2_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionGeniePlusIntroScreenContentMapperV2 newInstance(o oVar, OrionV2ParagraphWithHeaderAndLinkScreenContentMapper orionV2ParagraphWithHeaderAndLinkScreenContentMapper, OrionV2AssetAndParagraphScreenContentMapper orionV2AssetAndParagraphScreenContentMapper, MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache, ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> modelMapper) {
        return new OrionGeniePlusIntroScreenContentMapperV2(oVar, orionV2ParagraphWithHeaderAndLinkScreenContentMapper, orionV2AssetAndParagraphScreenContentMapper, mAAssetCache, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusIntroScreenContentMapperV2 m246get() {
        return newInstance((o) this.crashHelperProvider.get(), (OrionV2ParagraphWithHeaderAndLinkScreenContentMapper) this.paragraphMapperProvider.get(), (OrionV2AssetAndParagraphScreenContentMapper) this.assetAndParagraphMapperProvider.get(), (MAAssetCache) this.assetCacheProvider.get(), (ModelMapper) this.loaderMapperProvider.get());
    }
}
