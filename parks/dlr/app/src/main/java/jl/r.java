package jl;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class r implements tk0.e<com.disney.wdpro.async_messaging.auth.a> {
    private final tk0.j<com.disney.wdpro.async_messaging.auth.b> jsonWebTokenManagerImplProvider;
    private final l module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private r(l lVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.async_messaging.auth.b> jVar2) {
        this.module = lVar;
        this.proxyFactoryProvider = jVar;
        this.jsonWebTokenManagerImplProvider = jVar2;
    }

    public static r a(l lVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.async_messaging.auth.b> jVar2) {
        return new r(lVar, jVar, jVar2);
    }

    public static com.disney.wdpro.async_messaging.auth.a c(l lVar, ProxyFactory proxyFactory, com.disney.wdpro.async_messaging.auth.b bVar) {
        return (com.disney.wdpro.async_messaging.auth.a) tk0.i.e(lVar.f(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.auth.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.async_messaging.auth.b) this.jsonWebTokenManagerImplProvider.get());
    }
}
