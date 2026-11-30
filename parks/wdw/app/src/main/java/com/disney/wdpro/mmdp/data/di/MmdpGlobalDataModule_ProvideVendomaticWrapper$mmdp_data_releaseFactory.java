package com.disney.wdpro.mmdp.data.di;

import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProviderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpGlobalDataModule_ProvideVendomaticWrapper$mmdp_data_releaseFactory implements e<MmdpConfigurationProvider> {
    private final j<MmdpConfigurationProviderImpl> implProvider;
    private final MmdpGlobalDataModule module;

    private MmdpGlobalDataModule_ProvideVendomaticWrapper$mmdp_data_releaseFactory(MmdpGlobalDataModule mmdpGlobalDataModule, j<MmdpConfigurationProviderImpl> jVar) {
        this.module = mmdpGlobalDataModule;
        this.implProvider = jVar;
    }

    public static MmdpGlobalDataModule_ProvideVendomaticWrapper$mmdp_data_releaseFactory create(MmdpGlobalDataModule mmdpGlobalDataModule, j<MmdpConfigurationProviderImpl> jVar) {
        return new MmdpGlobalDataModule_ProvideVendomaticWrapper$mmdp_data_releaseFactory(mmdpGlobalDataModule, jVar);
    }

    public static MmdpConfigurationProvider provideVendomaticWrapper$mmdp_data_release(MmdpGlobalDataModule mmdpGlobalDataModule, MmdpConfigurationProviderImpl mmdpConfigurationProviderImpl) {
        return (MmdpConfigurationProvider) i.e(mmdpGlobalDataModule.provideVendomaticWrapper$mmdp_data_release(mmdpConfigurationProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpConfigurationProvider m71get() {
        return provideVendomaticWrapper$mmdp_data_release(this.module, (MmdpConfigurationProviderImpl) this.implProvider.get());
    }
}
