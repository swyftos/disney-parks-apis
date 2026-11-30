package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.l> eventDatesDelegateAdapterProvider;
    private final m module;

    private e0(m mVar, dl0.j<at.l> jVar) {
        this.module = mVar;
        this.eventDatesDelegateAdapterProvider = jVar;
    }

    public static e0 a(m mVar, dl0.j<at.l> jVar) {
        return new e0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.l lVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.r(lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.l) this.eventDatesDelegateAdapterProvider.get());
    }
}
