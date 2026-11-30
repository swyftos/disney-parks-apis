package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.b0> facilityExpeditedAccessDelegateAdapterProvider;
    private final m module;

    private g0(m mVar, dl0.j<at.b0> jVar) {
        this.module = mVar;
        this.facilityExpeditedAccessDelegateAdapterProvider = jVar;
    }

    public static g0 a(m mVar, dl0.j<at.b0> jVar) {
        return new g0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.b0 b0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.t(b0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.b0) this.facilityExpeditedAccessDelegateAdapterProvider.get());
    }
}
