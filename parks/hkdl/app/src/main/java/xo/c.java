package xo;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements e<b> {
    private final j<ta0.b> ageSignalsManagerProvider;
    private final j<bp.a> appVersionUtilsProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private c(j<RemoteConfiguration> jVar, j<bp.a> jVar2, j<l0> jVar3, j<ta0.b> jVar4) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.ioDispatcherProvider = jVar3;
        this.ageSignalsManagerProvider = jVar4;
    }

    public static c a(j<RemoteConfiguration> jVar, j<bp.a> jVar2, j<l0> jVar3, j<ta0.b> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(RemoteConfiguration remoteConfiguration, bp.a aVar, l0 l0Var, ta0.b bVar) {
        return new b(remoteConfiguration, aVar, l0Var, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((RemoteConfiguration) this.remoteConfigurationProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (l0) this.ioDispatcherProvider.get(), (ta0.b) this.ageSignalsManagerProvider.get());
    }
}
