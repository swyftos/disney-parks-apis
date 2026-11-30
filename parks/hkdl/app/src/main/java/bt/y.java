package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.i0> dineExpAdapterProvider;
    private final m module;

    private y(m mVar, dl0.j<at.i0> jVar) {
        this.module = mVar;
        this.dineExpAdapterProvider = jVar;
    }

    public static y a(m mVar, dl0.j<at.i0> jVar) {
        return new y(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.i0 i0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.l(i0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.i0) this.dineExpAdapterProvider.get());
    }
}
