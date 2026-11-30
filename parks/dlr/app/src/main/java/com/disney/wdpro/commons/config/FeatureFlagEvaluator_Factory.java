package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FeatureFlagEvaluator_Factory implements tk0.e<FeatureFlagEvaluator> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;

    private FeatureFlagEvaluator_Factory(tk0.j<RemoteConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static FeatureFlagEvaluator_Factory create(tk0.j<RemoteConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new FeatureFlagEvaluator_Factory(jVar, jVar2);
    }

    public static FeatureFlagEvaluator newInstance(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new FeatureFlagEvaluator(remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FeatureFlagEvaluator m61get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
