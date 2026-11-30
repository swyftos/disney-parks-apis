package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.a> characterAppearanceDelegateAdapterProvider;
    private final m module;

    private s(m mVar, dl0.j<at.a> jVar) {
        this.module = mVar;
        this.characterAppearanceDelegateAdapterProvider = jVar;
    }

    public static s a(m mVar, dl0.j<at.a> jVar) {
        return new s(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.a aVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.f(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.a) this.characterAppearanceDelegateAdapterProvider.get());
    }
}
