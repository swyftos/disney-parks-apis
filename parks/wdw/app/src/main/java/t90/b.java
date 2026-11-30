package t90;

import com.disney.wdpro.commons.monitor.l;
import jm0.e;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes30.dex */
public final class b implements e<a> {
    private final j<l0> backgroundDispatcherProvider;
    private final j<l> locationMonitorProvider;
    private final j<com.disney.wdpro.wayfindingui.manager.c> wayfindingUIManagerProvider;

    private b(j<l> jVar, j<com.disney.wdpro.wayfindingui.manager.c> jVar2, j<l0> jVar3) {
        this.locationMonitorProvider = jVar;
        this.wayfindingUIManagerProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
    }

    public static b a(j<l> jVar, j<com.disney.wdpro.wayfindingui.manager.c> jVar2, j<l0> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(l lVar, com.disney.wdpro.wayfindingui.manager.c cVar, l0 l0Var) {
        return new a(lVar, cVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((l) this.locationMonitorProvider.get(), (com.disney.wdpro.wayfindingui.manager.c) this.wayfindingUIManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
