package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.h0> thrillAdapterProvider;

    private g1(m mVar, dl0.j<at.h0> jVar) {
        this.module = mVar;
        this.thrillAdapterProvider = jVar;
    }

    public static g1 a(m mVar, dl0.j<at.h0> jVar) {
        return new g1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.h0 h0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.T(h0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.h0) this.thrillAdapterProvider.get());
    }
}
