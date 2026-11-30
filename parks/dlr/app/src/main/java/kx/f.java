package kx;

import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a> {
    private final j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.b> implProvider;
    private final e module;

    private f(e eVar, j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.b> jVar) {
        this.module = eVar;
        this.implProvider = jVar;
    }

    public static com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a a(e eVar, com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.b bVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a) i.e(eVar.a(bVar));
    }

    public static f b(e eVar, j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.b> jVar) {
        return new f(eVar, jVar);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a get() {
        return a(this.module, (com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.b) this.implProvider.get());
    }
}
