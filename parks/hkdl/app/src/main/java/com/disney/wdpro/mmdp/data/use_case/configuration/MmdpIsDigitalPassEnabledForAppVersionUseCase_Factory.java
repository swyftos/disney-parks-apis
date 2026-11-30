package com.disney.wdpro.mmdp.data.use_case.configuration;

import bp.a;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpIsDigitalPassEnabledForAppVersionUseCase_Factory implements e<MmdpIsDigitalPassEnabledForAppVersionUseCase> {
    private final j<a> appVersionUtilsProvider;
    private final j<MmdpConfigurationProvider> configurationProvider;

    private MmdpIsDigitalPassEnabledForAppVersionUseCase_Factory(j<a> jVar, j<MmdpConfigurationProvider> jVar2) {
        this.appVersionUtilsProvider = jVar;
        this.configurationProvider = jVar2;
    }

    public static MmdpIsDigitalPassEnabledForAppVersionUseCase_Factory create(j<a> jVar, j<MmdpConfigurationProvider> jVar2) {
        return new MmdpIsDigitalPassEnabledForAppVersionUseCase_Factory(jVar, jVar2);
    }

    public static MmdpIsDigitalPassEnabledForAppVersionUseCase newInstance(a aVar, MmdpConfigurationProvider mmdpConfigurationProvider) {
        return new MmdpIsDigitalPassEnabledForAppVersionUseCase(aVar, mmdpConfigurationProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpIsDigitalPassEnabledForAppVersionUseCase m123get() {
        return newInstance((a) this.appVersionUtilsProvider.get(), (MmdpConfigurationProvider) this.configurationProvider.get());
    }
}
