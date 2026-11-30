package com.disney.wdpro.mmdp.data.repositories.content.configuration;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpConfigurationProviderImpl_Factory implements e<MmdpConfigurationProviderImpl> {
    private final j<MmdpDynamicData<MmdpConfigDocument>> configDynamicDataProvider;
    private final j<n> crashHelperProvider;

    private MmdpConfigurationProviderImpl_Factory(j<MmdpDynamicData<MmdpConfigDocument>> jVar, j<n> jVar2) {
        this.configDynamicDataProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MmdpConfigurationProviderImpl_Factory create(j<MmdpDynamicData<MmdpConfigDocument>> jVar, j<n> jVar2) {
        return new MmdpConfigurationProviderImpl_Factory(jVar, jVar2);
    }

    public static MmdpConfigurationProviderImpl newInstance(MmdpDynamicData<MmdpConfigDocument> mmdpDynamicData, n nVar) {
        return new MmdpConfigurationProviderImpl(mmdpDynamicData, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpConfigurationProviderImpl m88get() {
        return newInstance((MmdpDynamicData) this.configDynamicDataProvider.get(), (n) this.crashHelperProvider.get());
    }
}
