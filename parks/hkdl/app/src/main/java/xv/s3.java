package xv;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s3 implements dl0.e<y20.w> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<FlutterParkEngineManager> flutterParkEngineManagerProvider;
    private final c2 module;
    private final dl0.j<y20.u> parkLibSecretConfigProvider;
    private final dl0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final dl0.j<y20.z> tripExploreNavBarOmnibusConfigProvider;

    private s3(c2 c2Var, dl0.j<y20.u> jVar, dl0.j<FlutterParkEngineManager> jVar2, dl0.j<RemoteConfiguration> jVar3, dl0.j<y20.z> jVar4, dl0.j<bp.a> jVar5) {
        this.module = c2Var;
        this.parkLibSecretConfigProvider = jVar;
        this.flutterParkEngineManagerProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
        this.tripExploreNavBarOmnibusConfigProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static s3 a(c2 c2Var, dl0.j<y20.u> jVar, dl0.j<FlutterParkEngineManager> jVar2, dl0.j<RemoteConfiguration> jVar3, dl0.j<y20.z> jVar4, dl0.j<bp.a> jVar5) {
        return new s3(c2Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static y20.w c(c2 c2Var, y20.u uVar, FlutterParkEngineManager flutterParkEngineManager, RemoteConfiguration remoteConfiguration, y20.z zVar, bp.a aVar) {
        return (y20.w) dl0.i.e(c2Var.P(uVar, flutterParkEngineManager, remoteConfiguration, zVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.w get() {
        return c(this.module, (y20.u) this.parkLibSecretConfigProvider.get(), (FlutterParkEngineManager) this.flutterParkEngineManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (y20.z) this.tripExploreNavBarOmnibusConfigProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
