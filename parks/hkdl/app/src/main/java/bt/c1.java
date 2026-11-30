package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.t0> scheduleDelegateAdapterProvider;

    private c1(m mVar, dl0.j<at.t0> jVar) {
        this.module = mVar;
        this.scheduleDelegateAdapterProvider = jVar;
    }

    public static c1 a(m mVar, dl0.j<at.t0> jVar) {
        return new c1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.t0 t0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.P(t0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.t0) this.scheduleDelegateAdapterProvider.get());
    }
}
