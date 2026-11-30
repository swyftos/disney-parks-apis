package xv;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t5 implements dl0.e<ProfileManager> {
    private final dl0.j<ew.d> hkdlProfileManagerImplProvider;
    private final e5 module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private t5(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<ew.d> jVar2) {
        this.module = e5Var;
        this.proxyFactoryProvider = jVar;
        this.hkdlProfileManagerImplProvider = jVar2;
    }

    public static t5 a(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<ew.d> jVar2) {
        return new t5(e5Var, jVar, jVar2);
    }

    public static ProfileManager c(e5 e5Var, ProxyFactory proxyFactory, ew.d dVar) {
        return (ProfileManager) dl0.i.e(e5Var.o(proxyFactory, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ew.d) this.hkdlProfileManagerImplProvider.get());
    }
}
