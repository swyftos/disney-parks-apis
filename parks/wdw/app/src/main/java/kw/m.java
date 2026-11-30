package kw;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z> {
    private final jm0.j<uy.a> deeplinkNavigatorProvider;
    private final d module;
    private final jm0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private m(d dVar, jm0.j<com.disney.wdpro.aligator.c> jVar, jm0.j<uy.a> jVar2) {
        this.module = dVar;
        this.navigatorProvider = jVar;
        this.deeplinkNavigatorProvider = jVar2;
    }

    public static m a(d dVar, jm0.j<com.disney.wdpro.aligator.c> jVar, jm0.j<uy.a> jVar2) {
        return new m(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z c(d dVar, com.disney.wdpro.aligator.c cVar, uy.a aVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z) jm0.i.e(dVar.i(cVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get(), (uy.a) this.deeplinkNavigatorProvider.get());
    }
}
