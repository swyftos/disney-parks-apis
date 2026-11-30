package w00;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class z3 implements dl0.e<qt.m> {
    private final dl0.j<qt.d0> cbFacilityUIManagerProvider;
    private final dl0.j<ProxyFactory> factoryProvider;
    private final k1 module;

    private z3(k1 k1Var, dl0.j<ProxyFactory> jVar, dl0.j<qt.d0> jVar2) {
        this.module = k1Var;
        this.factoryProvider = jVar;
        this.cbFacilityUIManagerProvider = jVar2;
    }

    public static z3 a(k1 k1Var, dl0.j<ProxyFactory> jVar, dl0.j<qt.d0> jVar2) {
        return new z3(k1Var, jVar, jVar2);
    }

    public static qt.m c(k1 k1Var, ProxyFactory proxyFactory, qt.d0 d0Var) {
        return (qt.m) dl0.i.e(k1Var.N0(proxyFactory, d0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt.m get() {
        return c(this.module, (ProxyFactory) this.factoryProvider.get(), (qt.d0) this.cbFacilityUIManagerProvider.get());
    }
}
