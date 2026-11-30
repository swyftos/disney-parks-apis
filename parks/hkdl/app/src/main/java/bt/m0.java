package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m0 implements dl0.e<com.disney.wdpro.commons.adapter.c> {
    private final dl0.j<at.z> disneyFastPassServiceDelegateAdapterProvider;
    private final m module;

    private m0(m mVar, dl0.j<at.z> jVar) {
        this.module = mVar;
        this.disneyFastPassServiceDelegateAdapterProvider = jVar;
    }

    public static m0 a(m mVar, dl0.j<at.z> jVar) {
        return new m0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, at.z zVar) {
        return (com.disney.wdpro.commons.adapter.c) dl0.i.e(mVar.z(zVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (at.z) this.disneyFastPassServiceDelegateAdapterProvider.get());
    }
}
