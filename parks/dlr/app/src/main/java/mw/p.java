package mw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements tk0.e<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e> {
    private final j module;
    private final tk0.j<tq.b<lr.b>> screenContentProvider;

    private p(j jVar, tk0.j<tq.b<lr.b>> jVar2) {
        this.module = jVar;
        this.screenContentProvider = jVar2;
    }

    public static p a(j jVar, tk0.j<tq.b<lr.b>> jVar2) {
        return new p(jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e c(j jVar, tq.b<lr.b> bVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e) tk0.i.e(jVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e get() {
        return c(this.module, (tq.b) this.screenContentProvider.get());
    }
}
