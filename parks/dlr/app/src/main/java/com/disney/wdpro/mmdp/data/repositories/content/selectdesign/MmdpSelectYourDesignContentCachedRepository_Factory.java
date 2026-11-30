package com.disney.wdpro.mmdp.data.repositories.content.selectdesign;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentModalCardSelectionScreen;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpSelectYourDesignContentCachedRepository_Factory implements e<MmdpSelectYourDesignContentCachedRepository> {
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicDataProvider;
    private final j<ModelMapper<MmdpDocumentModalCardSelectionScreen, MmdpSelectYourDesignScreenContent>> modelMapperProvider;

    private MmdpSelectYourDesignContentCachedRepository_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<MmdpDocumentModalCardSelectionScreen, MmdpSelectYourDesignScreenContent>> jVar2) {
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static MmdpSelectYourDesignContentCachedRepository_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<MmdpDocumentModalCardSelectionScreen, MmdpSelectYourDesignScreenContent>> jVar2) {
        return new MmdpSelectYourDesignContentCachedRepository_Factory(jVar, jVar2);
    }

    public static MmdpSelectYourDesignContentCachedRepository newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, ModelMapper<MmdpDocumentModalCardSelectionScreen, MmdpSelectYourDesignScreenContent> modelMapper) {
        return new MmdpSelectYourDesignContentCachedRepository(mmdpDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpSelectYourDesignContentCachedRepository m98get() {
        return newInstance((MmdpDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
