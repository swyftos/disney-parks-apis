package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.j0> facilityFacetHeightDelegateAdapterProvider;
    private final m module;

    private i0(m mVar, dl0.j<at.j0> jVar) {
        this.module = mVar;
        this.facilityFacetHeightDelegateAdapterProvider = jVar;
    }

    public static i0 a(m mVar, dl0.j<at.j0> jVar) {
        return new i0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.j0 j0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.v(j0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.j0) this.facilityFacetHeightDelegateAdapterProvider.get());
    }
}
