package u90;

import com.disney.wdpro.commons.monitor.l;
import com.squareup.otto.Bus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class c implements e<b> {
    private final j<Bus> busProvider;
    private final j<l> locationMonitorProvider;
    private final j<com.disney.wdpro.wayfindingui.manager.b> wayfindingConfigProvider;
    private final j<com.disney.wdpro.wayfindingui.manager.c> wayfindingUIManagerProvider;

    private c(j<Bus> jVar, j<l> jVar2, j<com.disney.wdpro.wayfindingui.manager.b> jVar3, j<com.disney.wdpro.wayfindingui.manager.c> jVar4) {
        this.busProvider = jVar;
        this.locationMonitorProvider = jVar2;
        this.wayfindingConfigProvider = jVar3;
        this.wayfindingUIManagerProvider = jVar4;
    }

    public static c a(j<Bus> jVar, j<l> jVar2, j<com.disney.wdpro.wayfindingui.manager.b> jVar3, j<com.disney.wdpro.wayfindingui.manager.c> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(Bus bus, l lVar, com.disney.wdpro.wayfindingui.manager.b bVar, com.disney.wdpro.wayfindingui.manager.c cVar) {
        return new b(bus, lVar, bVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((Bus) this.busProvider.get(), (l) this.locationMonitorProvider.get(), (com.disney.wdpro.wayfindingui.manager.b) this.wayfindingConfigProvider.get(), (com.disney.wdpro.wayfindingui.manager.c) this.wayfindingUIManagerProvider.get());
    }
}
