package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.l1> pricesDelegateAdapterProvider;

    private i1(m mVar, dl0.j<at.l1> jVar) {
        this.module = mVar;
        this.pricesDelegateAdapterProvider = jVar;
    }

    public static i1 a(m mVar, dl0.j<at.l1> jVar) {
        return new i1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.l1 l1Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.V(l1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.l1) this.pricesDelegateAdapterProvider.get());
    }
}
