package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.s1> tourTimesDelegateAdapterProvider;

    private j1(m mVar, dl0.j<at.s1> jVar) {
        this.module = mVar;
        this.tourTimesDelegateAdapterProvider = jVar;
    }

    public static j1 a(m mVar, dl0.j<at.s1> jVar) {
        return new j1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.s1 s1Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.W(s1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.s1) this.tourTimesDelegateAdapterProvider.get());
    }
}
