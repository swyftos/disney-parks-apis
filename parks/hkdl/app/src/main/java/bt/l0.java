package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.b1> facilityTitleDelegateAdapterProvider;
    private final m module;

    private l0(m mVar, dl0.j<at.b1> jVar) {
        this.module = mVar;
        this.facilityTitleDelegateAdapterProvider = jVar;
    }

    public static l0 a(m mVar, dl0.j<at.b1> jVar) {
        return new l0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.b1 b1Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.y(b1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.b1) this.facilityTitleDelegateAdapterProvider.get());
    }
}
