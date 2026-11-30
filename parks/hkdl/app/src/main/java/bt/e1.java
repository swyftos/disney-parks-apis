package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e1 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.w0> facilityShowTimesDelegateAdapterProvider;
    private final m module;

    private e1(m mVar, dl0.j<at.w0> jVar) {
        this.module = mVar;
        this.facilityShowTimesDelegateAdapterProvider = jVar;
    }

    public static e1 a(m mVar, dl0.j<at.w0> jVar) {
        return new e1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.w0 w0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.R(w0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.w0) this.facilityShowTimesDelegateAdapterProvider.get());
    }
}
