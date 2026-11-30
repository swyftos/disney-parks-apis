package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.i1> ndreDelegateAdapterProvider;

    private t0(m mVar, dl0.j<at.i1> jVar) {
        this.module = mVar;
        this.ndreDelegateAdapterProvider = jVar;
    }

    public static t0 a(m mVar, dl0.j<at.i1> jVar) {
        return new t0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.i1 i1Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.G(i1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.i1) this.ndreDelegateAdapterProvider.get());
    }
}
