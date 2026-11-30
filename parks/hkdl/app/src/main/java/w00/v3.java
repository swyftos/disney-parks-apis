package w00;

import com.disney.wdpro.commons.config.manager.RemoteConfigManager;
import com.disney.wdpro.commons.config.manager.RemoteConfigManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class v3 implements dl0.e<RemoteConfigManager> {
    private final k1 module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;
    private final dl0.j<RemoteConfigManagerImpl> vendomaticManagerProvider;

    private v3(k1 k1Var, dl0.j<ProxyFactory> jVar, dl0.j<RemoteConfigManagerImpl> jVar2) {
        this.module = k1Var;
        this.proxyFactoryProvider = jVar;
        this.vendomaticManagerProvider = jVar2;
    }

    public static v3 a(k1 k1Var, dl0.j<ProxyFactory> jVar, dl0.j<RemoteConfigManagerImpl> jVar2) {
        return new v3(k1Var, jVar, jVar2);
    }

    public static RemoteConfigManager c(k1 k1Var, ProxyFactory proxyFactory, RemoteConfigManagerImpl remoteConfigManagerImpl) {
        return (RemoteConfigManager) dl0.i.e(k1Var.J0(proxyFactory, remoteConfigManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RemoteConfigManagerImpl) this.vendomaticManagerProvider.get());
    }
}
