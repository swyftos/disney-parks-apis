package s70;

import com.disney.wdpro.commons.config.FeatureFlagEvaluator;
import com.disney.wdpro.commons.config.FlagFilter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class v implements e<FlagFilter> {
    private final j<FeatureFlagEvaluator> featureFlagEvaluatorProvider;
    private final t module;

    private v(t tVar, j<FeatureFlagEvaluator> jVar) {
        this.module = tVar;
        this.featureFlagEvaluatorProvider = jVar;
    }

    public static v a(t tVar, j<FeatureFlagEvaluator> jVar) {
        return new v(tVar, jVar);
    }

    public static FlagFilter c(t tVar, FeatureFlagEvaluator featureFlagEvaluator) {
        return (FlagFilter) i.e(tVar.b(featureFlagEvaluator));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FlagFilter get() {
        return c(this.module, (FeatureFlagEvaluator) this.featureFlagEvaluatorProvider.get());
    }
}
