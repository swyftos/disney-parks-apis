package xv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z> {
    private final tk0.j<hy.a> deeplinkNavigatorProvider;
    private final d module;
    private final tk0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private m(d dVar, tk0.j<com.disney.wdpro.aligator.c> jVar, tk0.j<hy.a> jVar2) {
        this.module = dVar;
        this.navigatorProvider = jVar;
        this.deeplinkNavigatorProvider = jVar2;
    }

    public static m a(d dVar, tk0.j<com.disney.wdpro.aligator.c> jVar, tk0.j<hy.a> jVar2) {
        return new m(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z c(d dVar, com.disney.wdpro.aligator.c cVar, hy.a aVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z) tk0.i.e(dVar.i(cVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get(), (hy.a) this.deeplinkNavigatorProvider.get());
    }
}
