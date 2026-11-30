package ew;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<com.disney.wdpro.hawkeye.ui.hub.manage.factory.a> {
    private final d module;
    private final j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.b> supportedMediaTypeScreenFactoryProvider;

    private f(d dVar, j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.b> jVar) {
        this.module = dVar;
        this.supportedMediaTypeScreenFactoryProvider = jVar;
    }

    public static f a(d dVar, j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.b> jVar) {
        return new f(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.factory.a c(d dVar, com.disney.wdpro.hawkeye.ui.hub.manage.factory.b bVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.factory.a) i.e(dVar.b(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.factory.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.hub.manage.factory.b) this.supportedMediaTypeScreenFactoryProvider.get());
    }
}
