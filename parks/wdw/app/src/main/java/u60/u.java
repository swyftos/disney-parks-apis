package u60;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes26.dex */
public final class u implements jm0.e<y60.a> {
    private final jm0.j<y60.b> apiClientProvider;
    private final r module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private u(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<y60.b> jVar2) {
        this.module = rVar;
        this.proxyFactoryProvider = jVar;
        this.apiClientProvider = jVar2;
    }

    public static u a(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<y60.b> jVar2) {
        return new u(rVar, jVar, jVar2);
    }

    public static y60.a c(r rVar, ProxyFactory proxyFactory, y60.b bVar) {
        return (y60.a) jm0.i.e(rVar.d(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y60.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (y60.b) this.apiClientProvider.get());
    }
}
