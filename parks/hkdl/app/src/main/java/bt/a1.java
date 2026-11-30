package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.h0> reservationOfferingsAdapterProvider;

    private a1(m mVar, dl0.j<at.h0> jVar) {
        this.module = mVar;
        this.reservationOfferingsAdapterProvider = jVar;
    }

    public static a1 a(m mVar, dl0.j<at.h0> jVar) {
        return new a1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.h0 h0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.N(h0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.h0) this.reservationOfferingsAdapterProvider.get());
    }
}
