package ex;

import com.disney.wdpro.hawkeye.ui.hub.manage.settings.n;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class g implements tk0.e<com.disney.wdpro.hawkeye.ui.hub.manage.settings.g> {
    private final j<n> implProvider;
    private final d module;

    private g(d dVar, j<n> jVar) {
        this.module = dVar;
        this.implProvider = jVar;
    }

    public static g a(d dVar, j<n> jVar) {
        return new g(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.settings.g c(d dVar, n nVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.settings.g) i.e(dVar.c(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.settings.g get() {
        return c(this.module, (n) this.implProvider.get());
    }
}
