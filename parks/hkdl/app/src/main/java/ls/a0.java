package ls;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a0 implements dl0.e<qt.i0> {
    private final d module;
    private final dl0.j<qt.t0> parkHoursManagerProvider;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private a0(d dVar, dl0.j<ProxyFactory> jVar, dl0.j<qt.t0> jVar2) {
        this.module = dVar;
        this.proxyFactoryProvider = jVar;
        this.parkHoursManagerProvider = jVar2;
    }

    public static a0 a(d dVar, dl0.j<ProxyFactory> jVar, dl0.j<qt.t0> jVar2) {
        return new a0(dVar, jVar, jVar2);
    }

    public static qt.i0 c(d dVar, ProxyFactory proxyFactory, qt.t0 t0Var) {
        return (qt.i0) dl0.i.e(dVar.x(proxyFactory, t0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt.i0 get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (qt.t0) this.parkHoursManagerProvider.get());
    }
}
