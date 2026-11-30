package ew;

/* JADX INFO: loaded from: classes32.dex */
public final class v implements tk0.e<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> {
    private final q module;
    private final tk0.j<tq.b<lr.b>> screenContentProvider;

    private v(q qVar, tk0.j<tq.b<lr.b>> jVar) {
        this.module = qVar;
        this.screenContentProvider = jVar;
    }

    public static v a(q qVar, tk0.j<tq.b<lr.b>> jVar) {
        return new v(qVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e c(q qVar, tq.b<lr.b> bVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e) tk0.i.e(qVar.e(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e get() {
        return c(this.module, (tq.b) this.screenContentProvider.get());
    }
}
