package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.r0> facilityPriceRangeDelegateAdapterProvider;
    private final m module;

    private x0(m mVar, dl0.j<at.r0> jVar) {
        this.module = mVar;
        this.facilityPriceRangeDelegateAdapterProvider = jVar;
    }

    public static x0 a(m mVar, dl0.j<at.r0> jVar) {
        return new x0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.r0 r0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.K(r0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.r0) this.facilityPriceRangeDelegateAdapterProvider.get());
    }
}
