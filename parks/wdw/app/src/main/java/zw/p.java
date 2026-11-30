package zw;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements jm0.e<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e> {
    private final j module;
    private final jm0.j<hr.b<zr.b>> screenContentProvider;

    private p(j jVar, jm0.j<hr.b<zr.b>> jVar2) {
        this.module = jVar;
        this.screenContentProvider = jVar2;
    }

    public static p a(j jVar, jm0.j<hr.b<zr.b>> jVar2) {
        return new p(jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e c(j jVar, hr.b<zr.b> bVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e) jm0.i.e(jVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.e get() {
        return c(this.module, (hr.b) this.screenContentProvider.get());
    }
}
