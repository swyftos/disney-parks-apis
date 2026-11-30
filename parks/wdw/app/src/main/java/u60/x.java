package u60;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes26.dex */
public final class x implements jm0.e<y60.d> {
    private final r module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;
    private final jm0.j<y60.e> userApiClientProvider;

    private x(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<y60.e> jVar2) {
        this.module = rVar;
        this.proxyFactoryProvider = jVar;
        this.userApiClientProvider = jVar2;
    }

    public static x a(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<y60.e> jVar2) {
        return new x(rVar, jVar, jVar2);
    }

    public static y60.d c(r rVar, ProxyFactory proxyFactory, y60.e eVar) {
        return (y60.d) jm0.i.e(rVar.g(proxyFactory, eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y60.d get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (y60.e) this.userApiClientProvider.get());
    }
}
