package xv;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l implements dl0.e<CardSource> {
    private final c module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.s> sourceProvider;

    private l(c cVar, dl0.j<ProxyFactory> jVar, dl0.j<com.disney.wdpro.park.dashboard.sources.s> jVar2) {
        this.module = cVar;
        this.proxyFactoryProvider = jVar;
        this.sourceProvider = jVar2;
    }

    public static l a(c cVar, dl0.j<ProxyFactory> jVar, dl0.j<com.disney.wdpro.park.dashboard.sources.s> jVar2) {
        return new l(cVar, jVar, jVar2);
    }

    public static CardSource c(c cVar, ProxyFactory proxyFactory, com.disney.wdpro.park.dashboard.sources.s sVar) {
        return (CardSource) dl0.i.e(cVar.i(proxyFactory, sVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.park.dashboard.sources.s) this.sourceProvider.get());
    }
}
