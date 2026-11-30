package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class q1 implements dl0.e<js.b> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private q1(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static q1 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2) {
        return new q1(k1Var, jVar, jVar2);
    }

    public static js.b c(k1 k1Var, ep.w wVar, com.disney.wdpro.commons.x xVar) {
        return (js.b) dl0.i.e(k1Var.E(wVar, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.b get() {
        return c(this.module, (ep.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
