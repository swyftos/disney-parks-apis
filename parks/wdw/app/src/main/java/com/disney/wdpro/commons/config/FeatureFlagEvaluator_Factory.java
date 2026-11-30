package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: classes35.dex */
public final class FeatureFlagEvaluator_Factory implements jm0.e<FeatureFlagEvaluator> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;

    private FeatureFlagEvaluator_Factory(jm0.j<RemoteConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static FeatureFlagEvaluator_Factory create(jm0.j<RemoteConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new FeatureFlagEvaluator_Factory(jVar, jVar2);
    }

    public static FeatureFlagEvaluator newInstance(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new FeatureFlagEvaluator(remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FeatureFlagEvaluator m97get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
