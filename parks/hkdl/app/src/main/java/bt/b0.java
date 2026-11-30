package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.j> entertainmentDurationDelegateAdapterProvider;
    private final m module;

    private b0(m mVar, dl0.j<at.j> jVar) {
        this.module = mVar;
        this.entertainmentDurationDelegateAdapterProvider = jVar;
    }

    public static b0 a(m mVar, dl0.j<at.j> jVar) {
        return new b0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.j jVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.o(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.j) this.entertainmentDurationDelegateAdapterProvider.get());
    }
}
