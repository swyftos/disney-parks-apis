package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.x> facilityDiscountsDelegateAdapterProvider;
    private final m module;

    private a0(m mVar, dl0.j<at.x> jVar) {
        this.module = mVar;
        this.facilityDiscountsDelegateAdapterProvider = jVar;
    }

    public static a0 a(m mVar, dl0.j<at.x> jVar) {
        return new a0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.x xVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.n(xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.x) this.facilityDiscountsDelegateAdapterProvider.get());
    }
}
