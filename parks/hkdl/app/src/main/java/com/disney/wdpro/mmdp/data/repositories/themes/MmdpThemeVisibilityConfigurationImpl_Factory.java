package com.disney.wdpro.mmdp.data.repositories.themes;

import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpThemeVisibilityConfigurationImpl_Factory implements e<MmdpThemeVisibilityConfigurationImpl> {
    private final j<MmdpDynamicData<MmdpConfigDocument>> dynamicConfigDynamicDataDAOProvider;
    private final j<MmdpSecretConfig> secretConfigProvider;

    private MmdpThemeVisibilityConfigurationImpl_Factory(j<MmdpSecretConfig> jVar, j<MmdpDynamicData<MmdpConfigDocument>> jVar2) {
        this.secretConfigProvider = jVar;
        this.dynamicConfigDynamicDataDAOProvider = jVar2;
    }

    public static MmdpThemeVisibilityConfigurationImpl_Factory create(j<MmdpSecretConfig> jVar, j<MmdpDynamicData<MmdpConfigDocument>> jVar2) {
        return new MmdpThemeVisibilityConfigurationImpl_Factory(jVar, jVar2);
    }

    public static MmdpThemeVisibilityConfigurationImpl newInstance(MmdpSecretConfig mmdpSecretConfig, MmdpDynamicData<MmdpConfigDocument> mmdpDynamicData) {
        return new MmdpThemeVisibilityConfigurationImpl(mmdpSecretConfig, mmdpDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpThemeVisibilityConfigurationImpl m115get() {
        return newInstance((MmdpSecretConfig) this.secretConfigProvider.get(), (MmdpDynamicData) this.dynamicConfigDynamicDataDAOProvider.get());
    }
}
