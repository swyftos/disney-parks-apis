package com.disney.wdpro.mmdp.data.repositories.content.allset;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetContentCachedRepository_Factory implements e<MmdpAllSetContentCachedRepository> {
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicDataProvider;

    private MmdpAllSetContentCachedRepository_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static MmdpAllSetContentCachedRepository_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar) {
        return new MmdpAllSetContentCachedRepository_Factory(jVar);
    }

    public static MmdpAllSetContentCachedRepository newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        return new MmdpAllSetContentCachedRepository(mmdpDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAllSetContentCachedRepository m86get() {
        return newInstance((MmdpDynamicData) this.dynamicDataProvider.get());
    }
}
