package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.h0> cuisineAdapterProvider;
    private final m module;

    private u(m mVar, dl0.j<at.h0> jVar) {
        this.module = mVar;
        this.cuisineAdapterProvider = jVar;
    }

    public static u a(m mVar, dl0.j<at.h0> jVar) {
        return new u(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.h0 h0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.h(h0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.h0) this.cuisineAdapterProvider.get());
    }
}
