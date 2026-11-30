package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.o> facilityAccessibilityInfoDelegateAdapterProvider;
    private final m module;

    private n(m mVar, dl0.j<at.o> jVar) {
        this.module = mVar;
        this.facilityAccessibilityInfoDelegateAdapterProvider = jVar;
    }

    public static n a(m mVar, dl0.j<at.o> jVar) {
        return new n(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.o oVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.a(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.o) this.facilityAccessibilityInfoDelegateAdapterProvider.get());
    }
}
