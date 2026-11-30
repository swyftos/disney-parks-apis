package com.disney.wdpro.virtualqueue.core.di.configuration;

import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepository;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepositoryImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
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
    public VQConfigurationRepository m20get() {
        return provideConfigRepository(this.module, (VQConfigurationRepositoryImpl) this.implProvider.get());
    }
}
