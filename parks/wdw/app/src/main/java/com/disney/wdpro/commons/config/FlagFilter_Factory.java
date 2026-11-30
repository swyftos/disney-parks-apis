package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: classes35.dex */
public final class FlagFilter_Factory implements jm0.e<FlagFilter> {
    private final jm0.j<FeatureFlagEvaluator> featureFlagEvaluatorProvider;

    private FlagFilter_Factory(jm0.j<FeatureFlagEvaluator> jVar) {
        this.featureFlagEvaluatorProvider = jVar;
    }

    public static FlagFilter_Factory create(jm0.j<FeatureFlagEvaluator> jVar) {
        return new FlagFilter_Factory(jVar);
    }

    public static FlagFilter newInstance(FeatureFlagEvaluator featureFlagEvaluator) {
        return new FlagFilter(featureFlagEvaluator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlagFilter m98get() {
        return newInstance((FeatureFlagEvaluator) this.featureFlagEvaluatorProvider.get());
    }
}
