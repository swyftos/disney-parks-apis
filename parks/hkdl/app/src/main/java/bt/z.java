package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.h> diningPlansDelegateAdapterProvider;
    private final m module;

    private z(m mVar, dl0.j<at.h> jVar) {
        this.module = mVar;
        this.diningPlansDelegateAdapterProvider = jVar;
    }

    public static z a(m mVar, dl0.j<at.h> jVar) {
        return new z(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.h hVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.m(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.h) this.diningPlansDelegateAdapterProvider.get());
    }
}
