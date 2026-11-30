package com.disney.wdpro.ma.orion.cms.dynamicdata.intro;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionLandingIntro;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionIntroScreenContentRepository_Factory implements e<OrionIntroScreenContentRepository> {
    private final j<ModelMapper<OrionLandingIntro, OrionIntroScreenContent>> contentMapperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> documentDaoProvider;

    private OrionIntroScreenContentRepository_Factory(j<ModelMapper<OrionLandingIntro, OrionIntroScreenContent>> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        this.contentMapperProvider = jVar;
        this.documentDaoProvider = jVar2;
    }

    public static OrionIntroScreenContentRepository_Factory create(j<ModelMapper<OrionLandingIntro, OrionIntroScreenContent>> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        return new OrionIntroScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionIntroScreenContentRepository newInstance(ModelMapper<OrionLandingIntro, OrionIntroScreenContent> modelMapper, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new OrionIntroScreenContentRepository(modelMapper, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIntroScreenContentRepository m189get() {
        return newInstance((ModelMapper) this.contentMapperProvider.get(), (MagicAccessDynamicData) this.documentDaoProvider.get());
    }
}
