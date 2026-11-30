package j70;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class t implements dl0.e<q70.h> {
    private final dl0.j<q70.i> badgesManagerImplProvider;
    private final q module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private t(q qVar, dl0.j<ProxyFactory> jVar, dl0.j<q70.i> jVar2) {
        this.module = qVar;
        this.proxyFactoryProvider = jVar;
        this.badgesManagerImplProvider = jVar2;
    }

    public static t a(q qVar, dl0.j<ProxyFactory> jVar, dl0.j<q70.i> jVar2) {
        return new t(qVar, jVar, jVar2);
    }

    public static q70.h c(q qVar, ProxyFactory proxyFactory, q70.i iVar) {
        return (q70.h) dl0.i.e(qVar.c(proxyFactory, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q70.h get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (q70.i) this.badgesManagerImplProvider.get());
    }
}
