package com.disney.wdpro.virtualqueue.core.di.configuration;

import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepository;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQConfigurationDynamicDataModule_ProvideConfigRepositoryFactory implements e<VQConfigurationRepository> {
    private final j<VQConfigurationRepositoryImpl> implProvider;
    private final VQConfigurationDynamicDataModule module;

    private VQConfigurationDynamicDataModule_ProvideConfigRepositoryFactory(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule, j<VQConfigurationRepositoryImpl> jVar) {
        this.module = vQConfigurationDynamicDataModule;
        this.implProvider = jVar;
    }

    public static VQConfigurationDynamicDataModule_ProvideConfigRepositoryFactory create(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule, j<VQConfigurationRepositoryImpl> jVar) {
        return new VQConfigurationDynamicDataModule_ProvideConfigRepositoryFactory(vQConfigurationDynamicDataModule, jVar);
    }

    public static VQConfigurationRepository provideConfigRepository(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule, VQConfigurationRepositoryImpl vQConfigurationRepositoryImpl) {
        return (VQConfigurationRepository) i.e(vQConfigurationDynamicDataModule.provideConfigRepository(vQConfigurationRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VQConfigurationRepository m134get() {
        return provideConfigRepository(this.module, (VQConfigurationRepositoryImpl) this.implProvider.get());
    }
}
