package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.f1> hotelAddressDelegateAdapterProvider;
    private final m module;

    private o0(m mVar, dl0.j<at.f1> jVar) {
        this.module = mVar;
        this.hotelAddressDelegateAdapterProvider = jVar;
    }

    public static o0 a(m mVar, dl0.j<at.f1> jVar) {
        return new o0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.f1 f1Var) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.B(f1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.f1) this.hotelAddressDelegateAdapterProvider.get());
    }
}
