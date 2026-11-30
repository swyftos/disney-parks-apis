package ls;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<qt.a> {
    private final dl0.j<qt.e> annualPassBlockoutManagerProvider;
    private final d module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private f(d dVar, dl0.j<ProxyFactory> jVar, dl0.j<qt.e> jVar2) {
        this.module = dVar;
        this.proxyFactoryProvider = jVar;
        this.annualPassBlockoutManagerProvider = jVar2;
    }

    public static f a(d dVar, dl0.j<ProxyFactory> jVar, dl0.j<qt.e> jVar2) {
        return new f(dVar, jVar, jVar2);
    }

    public static qt.a c(d dVar, ProxyFactory proxyFactory, qt.e eVar) {
        return (qt.a) dl0.i.e(dVar.c(proxyFactory, eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (qt.e) this.annualPassBlockoutManagerProvider.get());
    }
}
