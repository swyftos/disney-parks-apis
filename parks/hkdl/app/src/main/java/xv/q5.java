package xv;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.IdentityManagerImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q5 implements dl0.e<IdentityManager> {
    private final dl0.j<IdentityManagerImpl> identityManagerProvider;
    private final e5 module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private q5(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<IdentityManagerImpl> jVar2) {
        this.module = e5Var;
        this.proxyFactoryProvider = jVar;
        this.identityManagerProvider = jVar2;
    }

    public static q5 a(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<IdentityManagerImpl> jVar2) {
        return new q5(e5Var, jVar, jVar2);
    }

    public static IdentityManager c(e5 e5Var, ProxyFactory proxyFactory, IdentityManagerImpl identityManagerImpl) {
        return (IdentityManager) dl0.i.e(e5Var.l(proxyFactory, identityManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public IdentityManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (IdentityManagerImpl) this.identityManagerProvider.get());
    }
}
