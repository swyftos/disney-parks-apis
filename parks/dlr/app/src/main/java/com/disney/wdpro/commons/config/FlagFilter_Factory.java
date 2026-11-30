package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FlagFilter_Factory implements tk0.e<FlagFilter> {
    private final tk0.j<FeatureFlagEvaluator> featureFlagEvaluatorProvider;

    private FlagFilter_Factory(tk0.j<FeatureFlagEvaluator> jVar) {
        this.featureFlagEvaluatorProvider = jVar;
    }

    public static FlagFilter_Factory create(tk0.j<FeatureFlagEvaluator> jVar) {
        return new FlagFilter_Factory(jVar);
    }

    public static FlagFilter newInstance(FeatureFlagEvaluator featureFlagEvaluator) {
        return new FlagFilter(featureFlagEvaluator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlagFilter m62get() {
        return newInstance((FeatureFlagEvaluator) this.featureFlagEvaluatorProvider.get());
    }
}
