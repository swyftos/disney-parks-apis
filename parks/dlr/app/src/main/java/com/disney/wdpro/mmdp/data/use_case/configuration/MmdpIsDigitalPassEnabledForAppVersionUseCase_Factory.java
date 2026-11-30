package com.disney.wdpro.mmdp.data.use_case.configuration;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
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
