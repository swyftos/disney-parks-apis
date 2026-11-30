package qo;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.monitor.l;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<c> {
    private final j<k> analyticsHelperProvider;
    private final j<l> locationMonitorProvider;

    private d(j<k> jVar, j<l> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.locationMonitorProvider = jVar2;
    }

    public static d a(j<k> jVar, j<l> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(k kVar, l lVar) {
        return new c(kVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((k) this.analyticsHelperProvider.get(), (l) this.locationMonitorProvider.get());
    }
}
