package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.o0> facilityImageDelegateAdapterProvider;
    private final m module;

    private j0(m mVar, dl0.j<at.o0> jVar) {
        this.module = mVar;
        this.facilityImageDelegateAdapterProvider = jVar;
    }

    public static j0 a(m mVar, dl0.j<at.o0> jVar) {
        return new j0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.o0 o0Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.w(o0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.o0) this.facilityImageDelegateAdapterProvider.get());
    }
}
