package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.t> facilityDescriptionDelegateAdapterProvider;
    private final m module;

    private v(m mVar, dl0.j<at.t> jVar) {
        this.module = mVar;
        this.facilityDescriptionDelegateAdapterProvider = jVar;
    }

    public static v a(m mVar, dl0.j<at.t> jVar) {
        return new v(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.t tVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.i(tVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.t) this.facilityDescriptionDelegateAdapterProvider.get());
    }
}
