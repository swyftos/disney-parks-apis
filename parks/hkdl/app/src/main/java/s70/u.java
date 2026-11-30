package s70;

import bp.a;
import com.disney.wdpro.commons.config.FeatureFlagEvaluator;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class u implements e<FeatureFlagEvaluator> {
    private final j<a> appVersionUtilsProvider;
    private final t module;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private u(t tVar, j<RemoteConfiguration> jVar, j<a> jVar2) {
        this.module = tVar;
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static u a(t tVar, j<RemoteConfiguration> jVar, j<a> jVar2) {
        return new u(tVar, jVar, jVar2);
    }

    public static FeatureFlagEvaluator c(t tVar, RemoteConfiguration remoteConfiguration, a aVar) {
        return (FeatureFlagEvaluator) i.e(tVar.a(remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FeatureFlagEvaluator get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
