package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.FeatureFlagEvaluator;
import com.disney.wdpro.commons.config.FlagFilter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class t0 implements e<FlagFilter> {
    private final j<FeatureFlagEvaluator> featureFlagEvaluatorProvider;
    private final r0 module;

    private t0(r0 r0Var, j<FeatureFlagEvaluator> jVar) {
        this.module = r0Var;
        this.featureFlagEvaluatorProvider = jVar;
    }

    public static t0 a(r0 r0Var, j<FeatureFlagEvaluator> jVar) {
        return new t0(r0Var, jVar);
    }

    public static FlagFilter c(r0 r0Var, FeatureFlagEvaluator featureFlagEvaluator) {
        return (FlagFilter) i.e(r0Var.b(featureFlagEvaluator));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FlagFilter get() {
        return c(this.module, (FeatureFlagEvaluator) this.featureFlagEvaluatorProvider.get());
    }
}
