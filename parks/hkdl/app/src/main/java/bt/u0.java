package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final dl0.j<at.h0> photoPassCategoryAdapterProvider;

    private u0(m mVar, dl0.j<at.h0> jVar) {
        this.module = mVar;
        this.photoPassCategoryAdapterProvider = jVar;
    }

    public static u0 a(m mVar, dl0.j<at.h0> jVar) {
        return new u0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.h0 h0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.H(h0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.h0) this.photoPassCategoryAdapterProvider.get());
    }
}
