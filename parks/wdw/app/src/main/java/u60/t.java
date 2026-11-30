package u60;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes26.dex */
public final class t implements jm0.e<com.disney.wdpro.reservations_linking_ui.manager.a> {
    private final jm0.j<com.disney.wdpro.reservations_linking_ui.manager.b> friendManagerProvider;
    private final r module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private t(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.reservations_linking_ui.manager.b> jVar2) {
        this.module = rVar;
        this.proxyFactoryProvider = jVar;
        this.friendManagerProvider = jVar2;
    }

    public static t a(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.reservations_linking_ui.manager.b> jVar2) {
        return new t(rVar, jVar, jVar2);
    }

    public static com.disney.wdpro.reservations_linking_ui.manager.a c(r rVar, ProxyFactory proxyFactory, com.disney.wdpro.reservations_linking_ui.manager.b bVar) {
        return (com.disney.wdpro.reservations_linking_ui.manager.a) jm0.i.e(rVar.c(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.reservations_linking_ui.manager.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.reservations_linking_ui.manager.b) this.friendManagerProvider.get());
    }
}
