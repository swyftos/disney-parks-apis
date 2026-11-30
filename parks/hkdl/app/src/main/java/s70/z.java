package s70;

import bp.a;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import dl0.e;
import dl0.i;
import dl0.j;
import y20.q;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class z implements e<y20.z> {
    private final j<a> appVersionUtilsProvider;
    private final j<q> implProvider;
    private final t module;
    private final j<u> parkLibSecretConfigProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private z(t tVar, j<q> jVar, j<RemoteConfiguration> jVar2, j<u> jVar3, j<a> jVar4) {
        this.module = tVar;
        this.implProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static z a(t tVar, j<q> jVar, j<RemoteConfiguration> jVar2, j<u> jVar3, j<a> jVar4) {
        return new z(tVar, jVar, jVar2, jVar3, jVar4);
    }

    public static y20.z c(t tVar, q qVar, RemoteConfiguration remoteConfiguration, u uVar, a aVar) {
        return (y20.z) i.e(tVar.f(qVar, remoteConfiguration, uVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.z get() {
        return c(this.module, (q) this.implProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
