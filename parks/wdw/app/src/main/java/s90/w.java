package s90;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes30.dex */
public final class w implements jm0.e<o90.a> {
    private final jm0.j<ProxyFactory> factoryProvider;
    private final jm0.j<o90.b> implProvider;
    private final r module;

    private w(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<o90.b> jVar2) {
        this.module = rVar;
        this.factoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static w a(r rVar, jm0.j<ProxyFactory> jVar, jm0.j<o90.b> jVar2) {
        return new w(rVar, jVar, jVar2);
    }

    public static o90.a c(r rVar, ProxyFactory proxyFactory, o90.b bVar) {
        return (o90.a) jm0.i.e(rVar.f(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o90.a get() {
        return c(this.module, (ProxyFactory) this.factoryProvider.get(), (o90.b) this.implProvider.get());
    }
}
