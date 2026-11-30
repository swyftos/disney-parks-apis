package w00;

import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class j3 implements dl0.e<ProxyFactory> {
    private final dl0.j<InvocationCallableFactory> invocationCallableFactoryProvider;
    private final k1 module;

    private j3(k1 k1Var, dl0.j<InvocationCallableFactory> jVar) {
        this.module = k1Var;
        this.invocationCallableFactoryProvider = jVar;
    }

    public static j3 a(k1 k1Var, dl0.j<InvocationCallableFactory> jVar) {
        return new j3(k1Var, jVar);
    }

    public static ProxyFactory c(k1 k1Var, InvocationCallableFactory invocationCallableFactory) {
        return (ProxyFactory) dl0.i.e(k1Var.x0(invocationCallableFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProxyFactory get() {
        return c(this.module, (InvocationCallableFactory) this.invocationCallableFactoryProvider.get());
    }
}
