package b80;

import androidx.lifecycle.r1;
import java.util.List;
import ln0.i0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a0 implements dl0.e<r1> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<q70.t> badgeCounterViewModelProvider;
    private final dl0.j<ln0.x> configSourceProvider;
    private final dl0.j<List<ln0.k>> itemsProvider;
    private final z module;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<i0> strategyProvider;

    private a0(z zVar, dl0.j<List<ln0.k>> jVar, dl0.j<qm.j> jVar2, dl0.j<q70.t> jVar3, dl0.j<com.disney.wdpro.commons.n> jVar4, dl0.j<i0> jVar5, dl0.j<ln0.x> jVar6) {
        this.module = zVar;
        this.itemsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.badgeCounterViewModelProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.strategyProvider = jVar5;
        this.configSourceProvider = jVar6;
    }

    public static a0 a(z zVar, dl0.j<List<ln0.k>> jVar, dl0.j<qm.j> jVar2, dl0.j<q70.t> jVar3, dl0.j<com.disney.wdpro.commons.n> jVar4, dl0.j<i0> jVar5, dl0.j<ln0.x> jVar6) {
        return new a0(zVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static r1 c(z zVar, List<ln0.k> list, qm.j jVar, q70.t tVar, com.disney.wdpro.commons.n nVar, i0 i0Var, ln0.x xVar) {
        return (r1) dl0.i.e(zVar.a(list, jVar, tVar, nVar, i0Var, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (List) this.itemsProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (q70.t) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (i0) this.strategyProvider.get(), (ln0.x) this.configSourceProvider.get());
    }
}
