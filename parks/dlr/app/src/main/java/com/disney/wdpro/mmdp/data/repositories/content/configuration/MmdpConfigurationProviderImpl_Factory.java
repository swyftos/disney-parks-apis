package com.disney.wdpro.mmdp.data.repositories.content.configuration;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpConfigurationProviderImpl_Factory implements e<MmdpConfigurationProviderImpl> {
    private final j<MmdpDynamicData<MmdpConfigDocument>> configDynamicDataProvider;
    private final j<o> crashHelperProvider;

    private MmdpConfigurationProviderImpl_Factory(j<MmdpDynamicData<MmdpConfigDocument>> jVar, j<o> jVar2) {
        this.configDynamicDataProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MmdpConfigurationProviderImpl_Factory create(j<MmdpDynamicData<MmdpConfigDocument>> jVar, j<o> jVar2) {
        return new MmdpConfigurationProviderImpl_Factory(jVar, jVar2);
    }

    public static MmdpConfigurationProviderImpl newInstance(MmdpDynamicData<MmdpConfigDocument> mmdpDynamicData, o oVar) {
        return new MmdpConfigurationProviderImpl(mmdpDynamicData, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpConfigurationProviderImpl m88get() {
        return newInstance((MmdpDynamicData) this.configDynamicDataProvider.get(), (o) this.crashHelperProvider.get());
    }
}
