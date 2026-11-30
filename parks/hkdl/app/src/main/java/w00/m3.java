package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m3 implements dl0.e<js.d0> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private m3(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static m3 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2) {
        return new m3(k1Var, jVar, jVar2);
    }

    public static js.d0 c(k1 k1Var, ep.w wVar, com.disney.wdpro.commons.x xVar) {
        return (js.d0) dl0.i.e(k1Var.A0(wVar, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.d0 get() {
        return c(this.module, (ep.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
