package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.m0> howToGetFPDelegateAdapterProvider;
    private final m module;

    private q0(m mVar, dl0.j<at.m0> jVar) {
        this.module = mVar;
        this.howToGetFPDelegateAdapterProvider = jVar;
    }

    public static q0 a(m mVar, dl0.j<at.m0> jVar) {
        return new q0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.m0 m0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.D(m0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.m0) this.howToGetFPDelegateAdapterProvider.get());
    }
}
