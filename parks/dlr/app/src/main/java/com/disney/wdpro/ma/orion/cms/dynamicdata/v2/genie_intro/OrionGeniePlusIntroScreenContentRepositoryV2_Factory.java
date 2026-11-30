package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusIntroScreenContentRepositoryV2_Factory implements e<OrionGeniePlusIntroScreenContentRepositoryV2> {
    private final j<ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2>> contentMapperProvider;
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> documentDaoProvider;

    private OrionGeniePlusIntroScreenContentRepositoryV2_Factory(j<ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2>> jVar, j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar2) {
        this.contentMapperProvider = jVar;
        this.documentDaoProvider = jVar2;
    }

    public static OrionGeniePlusIntroScreenContentRepositoryV2_Factory create(j<ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2>> jVar, j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar2) {
        return new OrionGeniePlusIntroScreenContentRepositoryV2_Factory(jVar, jVar2);
    }

    public static OrionGeniePlusIntroScreenContentRepositoryV2 newInstance(ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2> modelMapper, MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData) {
        return new OrionGeniePlusIntroScreenContentRepositoryV2(modelMapper, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusIntroScreenContentRepositoryV2 m247get() {
        return newInstance((ModelMapper) this.contentMapperProvider.get(), (MagicAccessDynamicData) this.documentDaoProvider.get());
    }
}
