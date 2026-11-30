package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.d> diningMealPeriodsDelegateAdapterProvider;
    private final m module;

    private r0(m mVar, dl0.j<at.d> jVar) {
        this.module = mVar;
        this.diningMealPeriodsDelegateAdapterProvider = jVar;
    }

    public static r0 a(m mVar, dl0.j<at.d> jVar) {
        return new r0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.E(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.d) this.diningMealPeriodsDelegateAdapterProvider.get());
    }
}
