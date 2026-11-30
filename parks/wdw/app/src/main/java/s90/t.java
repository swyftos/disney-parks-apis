package s90;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes30.dex */
public final class t implements jm0.e<com.disney.wdpro.facilityui.maps.provider.m> {
    private final jm0.j<ProxyFactory> factoryProvider;
    private final r module;
    private final jm0.j<t90.a> wayfindingDataProvider;

    private t(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<t90.a> jVar2) {
        this.module = rVar;
        this.factoryProvider = jVar;
        this.wayfindingDataProvider = jVar2;
    }

    public static t a(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<t90.a> jVar2) {
        return new t(rVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.maps.provider.m c(r rVar, ProxyFactory proxyFactory, t90.a aVar) {
        return (com.disney.wdpro.facilityui.maps.provider.m) jm0.i.e(rVar.c(proxyFactory, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.maps.provider.m get() {
        return c(this.module, (ProxyFactory) this.factoryProvider.get(), (t90.a) this.wayfindingDataProvider.get());
    }
}
