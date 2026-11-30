package s90;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes30.dex */
public final class v implements jm0.e<com.disney.wdpro.wayfindingui.manager.c> {
    private final r module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;
    private final jm0.j<com.disney.wdpro.wayfindingui.manager.f> wayfindingUIManagerImplProvider;

    private v(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.wayfindingui.manager.f> jVar2) {
        this.module = rVar;
        this.proxyFactoryProvider = jVar;
        this.wayfindingUIManagerImplProvider = jVar2;
    }

    public static v a(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.wayfindingui.manager.f> jVar2) {
        return new v(rVar, jVar, jVar2);
    }

    public static com.disney.wdpro.wayfindingui.manager.c c(r rVar, ProxyFactory proxyFactory, com.disney.wdpro.wayfindingui.manager.f fVar) {
        return (com.disney.wdpro.wayfindingui.manager.c) jm0.i.e(rVar.e(proxyFactory, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.wayfindingui.manager.c get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.wayfindingui.manager.f) this.wayfindingUIManagerImplProvider.get());
    }
}
