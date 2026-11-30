package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c3 implements dl0.e<js.a0> {
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private c3(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<js.m> jVar3) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
    }

    public static c3 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<js.m> jVar3) {
        return new c3(k1Var, jVar, jVar2, jVar3);
    }

    public static js.a0 c(k1 k1Var, ep.w wVar, com.disney.wdpro.commons.x xVar, js.m mVar) {
        return (js.a0) dl0.i.e(k1Var.q0(wVar, xVar, mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.a0 get() {
        return c(this.module, (ep.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (js.m) this.facilityRepositoryProvider.get());
    }
}
