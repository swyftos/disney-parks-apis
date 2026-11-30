package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FlagFilter_Factory implements dl0.e<FlagFilter> {
    private final dl0.j<FeatureFlagEvaluator> featureFlagEvaluatorProvider;

    private FlagFilter_Factory(dl0.j<FeatureFlagEvaluator> jVar) {
        this.featureFlagEvaluatorProvider = jVar;
    }

    public static FlagFilter_Factory create(dl0.j<FeatureFlagEvaluator> jVar) {
        return new FlagFilter_Factory(jVar);
    }

    public static FlagFilter newInstance(FeatureFlagEvaluator featureFlagEvaluator) {
        return new FlagFilter(featureFlagEvaluator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlagFilter m238get() {
        return newInstance((FeatureFlagEvaluator) this.featureFlagEvaluatorProvider.get());
    }
}
