package com.disney.wdpro.mmdp.data.use_case.configuration;

import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpIsViewGooglePassesCtaEnabledUseCase_Factory implements e<MmdpIsViewGooglePassesCtaEnabledUseCase> {
    private final j<MmdpConfigurationProvider> configurationProvider;

    private MmdpIsViewGooglePassesCtaEnabledUseCase_Factory(j<MmdpConfigurationProvider> jVar) {
        this.configurationProvider = jVar;
    }

    public static MmdpIsViewGooglePassesCtaEnabledUseCase_Factory create(j<MmdpConfigurationProvider> jVar) {
        return new MmdpIsViewGooglePassesCtaEnabledUseCase_Factory(jVar);
    }

    public static MmdpIsViewGooglePassesCtaEnabledUseCase newInstance(MmdpConfigurationProvider mmdpConfigurationProvider) {
        return new MmdpIsViewGooglePassesCtaEnabledUseCase(mmdpConfigurationProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpIsViewGooglePassesCtaEnabledUseCase m125get() {
        return newInstance((MmdpConfigurationProvider) this.configurationProvider.get());
    }
}
