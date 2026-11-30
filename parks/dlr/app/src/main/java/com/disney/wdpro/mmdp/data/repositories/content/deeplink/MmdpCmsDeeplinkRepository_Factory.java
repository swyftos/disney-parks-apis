package com.disney.wdpro.mmdp.data.repositories.content.deeplink;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpCmsDeeplinkRepository_Factory implements e<MmdpCmsDeeplinkRepository> {
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicDataProvider;

    private MmdpCmsDeeplinkRepository_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static MmdpCmsDeeplinkRepository_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar) {
        return new MmdpCmsDeeplinkRepository_Factory(jVar);
    }

    public static MmdpCmsDeeplinkRepository newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        return new MmdpCmsDeeplinkRepository(mmdpDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpCmsDeeplinkRepository m89get() {
        return newInstance((MmdpDynamicData) this.dynamicDataProvider.get());
    }
}
