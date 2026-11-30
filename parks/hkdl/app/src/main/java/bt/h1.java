package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.z0> facilityTipBoardDelegateAdapterProvider;
    private final m module;

    private h1(m mVar, dl0.j<at.z0> jVar) {
        this.module = mVar;
        this.facilityTipBoardDelegateAdapterProvider = jVar;
    }

    public static h1 a(m mVar, dl0.j<at.z0> jVar) {
        return new h1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.z0 z0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.U(z0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.z0) this.facilityTipBoardDelegateAdapterProvider.get());
    }
}
