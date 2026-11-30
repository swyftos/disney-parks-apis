package w00;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f2 implements dl0.e<oo.a> {
    private final dl0.j<oo.b> deepLinkManagerProvider;
    private final k1 module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private f2(k1 k1Var, dl0.j<ProxyFactory> jVar, dl0.j<oo.b> jVar2) {
        this.module = k1Var;
        this.proxyFactoryProvider = jVar;
        this.deepLinkManagerProvider = jVar2;
    }

    public static f2 a(k1 k1Var, dl0.j<ProxyFactory> jVar, dl0.j<oo.b> jVar2) {
        return new f2(k1Var, jVar, jVar2);
    }

    public static oo.a c(k1 k1Var, ProxyFactory proxyFactory, oo.b bVar) {
        return (oo.a) dl0.i.e(k1Var.T(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (oo.b) this.deepLinkManagerProvider.get());
    }
}
