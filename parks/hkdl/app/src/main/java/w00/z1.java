package w00;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.dashboard.CardSource;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class z1 implements dl0.e<m10.k> {
    private final dl0.j<Set<CardSource>> cardSourcesProvider;
    private final dl0.j<m10.h> diskCacheProvider;
    private final k1 module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private z1(k1 k1Var, dl0.j<Set<CardSource>> jVar, dl0.j<m10.h> jVar2, dl0.j<ProxyFactory> jVar3) {
        this.module = k1Var;
        this.cardSourcesProvider = jVar;
        this.diskCacheProvider = jVar2;
        this.proxyFactoryProvider = jVar3;
    }

    public static z1 a(k1 k1Var, dl0.j<Set<CardSource>> jVar, dl0.j<m10.h> jVar2, dl0.j<ProxyFactory> jVar3) {
        return new z1(k1Var, jVar, jVar2, jVar3);
    }

    public static m10.k c(k1 k1Var, Set<CardSource> set, m10.h hVar, ProxyFactory proxyFactory) {
        return (m10.k) dl0.i.e(k1Var.N(set, hVar, proxyFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m10.k get() {
        return c(this.module, (Set) this.cardSourcesProvider.get(), (m10.h) this.diskCacheProvider.get(), (ProxyFactory) this.proxyFactoryProvider.get());
    }
}
