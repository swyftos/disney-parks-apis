package y20;

import com.disney.wdpro.commons.config.RemoteConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class r implements dl0.e<q> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<u> parkLibSecretConfigProvider;
    private final dl0.j<RemoteConfiguration> remoteConfigurationProvider;

    private r(dl0.j<RemoteConfiguration> jVar, dl0.j<u> jVar2, dl0.j<bp.a> jVar3) {
        this.remoteConfigurationProvider = jVar;
        this.parkLibSecretConfigProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static r a(dl0.j<RemoteConfiguration> jVar, dl0.j<u> jVar2, dl0.j<bp.a> jVar3) {
        return new r(jVar, jVar2, jVar3);
    }

    public static q c(RemoteConfiguration remoteConfiguration, u uVar, bp.a aVar) {
        return new q(remoteConfiguration, uVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((RemoteConfiguration) this.remoteConfigurationProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
