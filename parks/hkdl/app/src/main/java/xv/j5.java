package xv;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManagerImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j5 implements dl0.e<CastAsGuestManager> {
    private final dl0.j<CastAsGuestManagerImpl> castAsGuestManagerProvider;
    private final e5 module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private j5(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<CastAsGuestManagerImpl> jVar2) {
        this.module = e5Var;
        this.proxyFactoryProvider = jVar;
        this.castAsGuestManagerProvider = jVar2;
    }

    public static j5 a(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<CastAsGuestManagerImpl> jVar2) {
        return new j5(e5Var, jVar, jVar2);
    }

    public static CastAsGuestManager c(e5 e5Var, ProxyFactory proxyFactory, CastAsGuestManagerImpl castAsGuestManagerImpl) {
        return (CastAsGuestManager) dl0.i.e(e5Var.e(proxyFactory, castAsGuestManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CastAsGuestManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CastAsGuestManagerImpl) this.castAsGuestManagerProvider.get());
    }
}
