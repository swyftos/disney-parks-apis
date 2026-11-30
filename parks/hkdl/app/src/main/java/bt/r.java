package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.r> facilityCTADelegateAdapterProvider;
    private final m module;

    private r(m mVar, dl0.j<at.r> jVar) {
        this.module = mVar;
        this.facilityCTADelegateAdapterProvider = jVar;
    }

    public static r a(m mVar, dl0.j<at.r> jVar) {
        return new r(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.r rVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.e(rVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.r) this.facilityCTADelegateAdapterProvider.get());
    }
}
