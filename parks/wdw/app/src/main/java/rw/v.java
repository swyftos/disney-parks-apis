package rw;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements jm0.e<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> {
    private final q module;
    private final jm0.j<hr.b<zr.b>> screenContentProvider;

    private v(q qVar, jm0.j<hr.b<zr.b>> jVar) {
        this.module = qVar;
        this.screenContentProvider = jVar;
    }

    public static v a(q qVar, jm0.j<hr.b<zr.b>> jVar) {
        return new v(qVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e c(q qVar, hr.b<zr.b> bVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e) jm0.i.e(qVar.e(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e get() {
        return c(this.module, (hr.b) this.screenContentProvider.get());
    }
}
