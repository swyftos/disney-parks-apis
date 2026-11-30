package h70;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class t implements tk0.e<com.disney.wdpro.support.badging.i> {
    private final tk0.j<com.disney.wdpro.support.badging.j> badgesManagerImplProvider;
    private final q module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private t(q qVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.support.badging.j> jVar2) {
        this.module = qVar;
        this.proxyFactoryProvider = jVar;
        this.badgesManagerImplProvider = jVar2;
    }

    public static t a(q qVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.support.badging.j> jVar2) {
        return new t(qVar, jVar, jVar2);
    }

    public static com.disney.wdpro.support.badging.i c(q qVar, ProxyFactory proxyFactory, com.disney.wdpro.support.badging.j jVar) {
        return (com.disney.wdpro.support.badging.i) tk0.i.e(qVar.c(proxyFactory, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.badging.i get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.support.badging.j) this.badgesManagerImplProvider.get());
    }
}
