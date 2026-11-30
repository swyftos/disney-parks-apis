package u60;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes26.dex */
public final class w implements jm0.e<com.disney.wdpro.reservations_linking_ui.manager.d> {
    private final r module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;
    private final jm0.j<com.disney.wdpro.reservations_linking_ui.manager.e> reservationsManagerProvider;

    private w(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.reservations_linking_ui.manager.e> jVar2) {
        this.module = rVar;
        this.proxyFactoryProvider = jVar;
        this.reservationsManagerProvider = jVar2;
    }

    public static w a(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.reservations_linking_ui.manager.e> jVar2) {
        return new w(rVar, jVar, jVar2);
    }

    public static com.disney.wdpro.reservations_linking_ui.manager.d c(r rVar, ProxyFactory proxyFactory, com.disney.wdpro.reservations_linking_ui.manager.e eVar) {
        return (com.disney.wdpro.reservations_linking_ui.manager.d) jm0.i.e(rVar.f(proxyFactory, eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.reservations_linking_ui.manager.d get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.reservations_linking_ui.manager.e) this.reservationsManagerProvider.get());
    }
}
