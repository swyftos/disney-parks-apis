package com.disney.wdpro.mmdp.data.repositories.content.landing;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentLandingScreen;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingContentRepositoryImpl_Factory implements e<MmdpLandingContentRepositoryImpl> {
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicDataProvider;
    private final j<ModelMapper<MmdpDocumentLandingScreen, MmdpLandingScreenContent>> modelMapperProvider;

    private MmdpLandingContentRepositoryImpl_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<MmdpDocumentLandingScreen, MmdpLandingScreenContent>> jVar2) {
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static MmdpLandingContentRepositoryImpl_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<MmdpDocumentLandingScreen, MmdpLandingScreenContent>> jVar2) {
        return new MmdpLandingContentRepositoryImpl_Factory(jVar, jVar2);
    }

    public static MmdpLandingContentRepositoryImpl newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, ModelMapper<MmdpDocumentLandingScreen, MmdpLandingScreenContent> modelMapper) {
        return new MmdpLandingContentRepositoryImpl(mmdpDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLandingContentRepositoryImpl m90get() {
        return newInstance((MmdpDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
