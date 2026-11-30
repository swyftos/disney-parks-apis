package com.disney.wdpro.mmdp.data.use_case.configuration;

import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpIsEnrollmentStatusApiEnabledUseCase_Factory implements e<MmdpIsEnrollmentStatusApiEnabledUseCase> {
    private final j<MmdpConfigurationProvider> configurationProvider;

    private MmdpIsEnrollmentStatusApiEnabledUseCase_Factory(j<MmdpConfigurationProvider> jVar) {
        this.configurationProvider = jVar;
    }

    public static MmdpIsEnrollmentStatusApiEnabledUseCase_Factory create(j<MmdpConfigurationProvider> jVar) {
        return new MmdpIsEnrollmentStatusApiEnabledUseCase_Factory(jVar);
    }

    public static MmdpIsEnrollmentStatusApiEnabledUseCase newInstance(MmdpConfigurationProvider mmdpConfigurationProvider) {
        return new MmdpIsEnrollmentStatusApiEnabledUseCase(mmdpConfigurationProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpIsEnrollmentStatusApiEnabledUseCase m124get() {
        return newInstance((MmdpConfigurationProvider) this.configurationProvider.get());
    }
}
