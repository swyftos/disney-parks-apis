package o20;

import android.content.Context;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> appContextProvider;
    private final dl0.j<c10.c> brazeHelperProvider;
    private final dl0.j<n> crashHelperProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private g(dl0.j<Context> jVar, dl0.j<c10.c> jVar2, dl0.j<qm.j> jVar3, dl0.j<n> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        this.appContextProvider = jVar;
        this.brazeHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.locationMonitorProvider = jVar5;
    }

    public static g a(dl0.j<Context> jVar, dl0.j<c10.c> jVar2, dl0.j<qm.j> jVar3, dl0.j<n> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(Context context, c10.c cVar, qm.j jVar, n nVar, com.disney.wdpro.commons.monitor.l lVar) {
        return new f(context, cVar, jVar, nVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((Context) this.appContextProvider.get(), (c10.c) this.brazeHelperProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (n) this.crashHelperProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
    }
}
