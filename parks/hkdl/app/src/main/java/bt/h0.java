package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.h0> expTypeAdapterProvider;
    private final m module;

    private h0(m mVar, dl0.j<at.h0> jVar) {
        this.module = mVar;
        this.expTypeAdapterProvider = jVar;
    }

    public static h0 a(m mVar, dl0.j<at.h0> jVar) {
        return new h0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.h0 h0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.u(h0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.h0) this.expTypeAdapterProvider.get());
    }
}
