package com.disney.wdpro.mmdp.data.task.di;

import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmpdPreCachingModule_ProvideEnrollmentStatusCacheTtl$mmdp_data_releaseFactory implements e<Long> {
    private final j<MmdpConfigurationProvider> configurationProvider;
    private final MmpdPreCachingModule module;

    private MmpdPreCachingModule_ProvideEnrollmentStatusCacheTtl$mmdp_data_releaseFactory(MmpdPreCachingModule mmpdPreCachingModule, j<MmdpConfigurationProvider> jVar) {
        this.module = mmpdPreCachingModule;
        this.configurationProvider = jVar;
    }

    public static MmpdPreCachingModule_ProvideEnrollmentStatusCacheTtl$mmdp_data_releaseFactory create(MmpdPreCachingModule mmpdPreCachingModule, j<MmdpConfigurationProvider> jVar) {
        return new MmpdPreCachingModule_ProvideEnrollmentStatusCacheTtl$mmdp_data_releaseFactory(mmpdPreCachingModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Long m118get() {
        return this.module.provideEnrollmentStatusCacheTtl$mmdp_data_release((MmdpConfigurationProvider) this.configurationProvider.get());
    }
}
