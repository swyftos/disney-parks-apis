package w00;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f4 implements dl0.e<RemoteConfiguration> {
    private final dl0.j<ep.w> finderDbProvider;
    private final dl0.j<a20.a> launchDarklyClientManagerProvider;
    private final k1 module;
    private final dl0.j<RemoteConfigProvider> remoteConfigProvider;
    private final dl0.j<y20.u> secretConfigProvider;
    private final dl0.j<Vendomatic> vendomaticProvider;

    private f4(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<RemoteConfigProvider> jVar2, dl0.j<Vendomatic> jVar3, dl0.j<y20.u> jVar4, dl0.j<a20.a> jVar5) {
        this.module = k1Var;
        this.finderDbProvider = jVar;
        this.remoteConfigProvider = jVar2;
        this.vendomaticProvider = jVar3;
        this.secretConfigProvider = jVar4;
        this.launchDarklyClientManagerProvider = jVar5;
    }

    public static f4 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<RemoteConfigProvider> jVar2, dl0.j<Vendomatic> jVar3, dl0.j<y20.u> jVar4, dl0.j<a20.a> jVar5) {
        return new f4(k1Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RemoteConfiguration c(k1 k1Var, ep.w wVar, RemoteConfigProvider remoteConfigProvider, Vendomatic vendomatic, y20.u uVar, a20.a aVar) {
        return (RemoteConfiguration) dl0.i.e(k1Var.T0(wVar, remoteConfigProvider, vendomatic, uVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfiguration get() {
        return c(this.module, (ep.w) this.finderDbProvider.get(), (RemoteConfigProvider) this.remoteConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (y20.u) this.secretConfigProvider.get(), (a20.a) this.launchDarklyClientManagerProvider.get());
    }
}
