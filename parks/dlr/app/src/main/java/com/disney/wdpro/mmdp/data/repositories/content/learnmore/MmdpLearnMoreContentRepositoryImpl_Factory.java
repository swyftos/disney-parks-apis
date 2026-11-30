package com.disney.wdpro.mmdp.data.repositories.content.learnmore;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreContentRepositoryImpl_Factory implements e<MmdpLearnMoreContentRepositoryImpl> {
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicDataProvider;

    private MmdpLearnMoreContentRepositoryImpl_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static MmdpLearnMoreContentRepositoryImpl_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar) {
        return new MmdpLearnMoreContentRepositoryImpl_Factory(jVar);
    }

    public static MmdpLearnMoreContentRepositoryImpl newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        return new MmdpLearnMoreContentRepositoryImpl(mmdpDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLearnMoreContentRepositoryImpl m92get() {
        return newInstance((MmdpDynamicData) this.dynamicDataProvider.get());
    }
}
