package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.d1> adapterProvider;
    private final m module;

    private q1(m mVar, dl0.j<at.d1> jVar) {
        this.module = mVar;
        this.adapterProvider = jVar;
    }

    public static q1 a(m mVar, dl0.j<at.d1> jVar) {
        return new q1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.d1 d1Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.d0(d1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.d1) this.adapterProvider.get());
    }
}
