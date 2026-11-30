package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FeatureFlagEvaluator_Factory implements dl0.e<FeatureFlagEvaluator> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<RemoteConfiguration> remoteConfigurationProvider;

    private FeatureFlagEvaluator_Factory(dl0.j<RemoteConfiguration> jVar, dl0.j<bp.a> jVar2) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static FeatureFlagEvaluator_Factory create(dl0.j<RemoteConfiguration> jVar, dl0.j<bp.a> jVar2) {
        return new FeatureFlagEvaluator_Factory(jVar, jVar2);
    }

    public static FeatureFlagEvaluator newInstance(RemoteConfiguration remoteConfiguration, bp.a aVar) {
        return new FeatureFlagEvaluator(remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FeatureFlagEvaluator m237get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
