package iu;

import android.content.Context;
import com.squareup.otto.StickyEventBus;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g2 implements dl0.e<f2> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final dl0.j<qt.m> facilityManagerProvider;
    private final dl0.j<List<au.a0>> propertiesProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final dl0.j<wt.m> travelTimeProvider;
    private final dl0.j<String> waitTimesSortOrderRegexProvider;

    private g2(dl0.j<Context> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<qt.m> jVar3, dl0.j<List<au.a0>> jVar4, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar5, dl0.j<String> jVar6, dl0.j<qm.j> jVar7, dl0.j<wt.m> jVar8, dl0.j<com.disney.wdpro.commons.monitor.v> jVar9) {
        this.contextProvider = jVar;
        this.busProvider = jVar2;
        this.facilityManagerProvider = jVar3;
        this.propertiesProvider = jVar4;
        this.facilityConfigProvider = jVar5;
        this.waitTimesSortOrderRegexProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.travelTimeProvider = jVar8;
        this.reachabilityMonitorProvider = jVar9;
    }

    public static g2 a(dl0.j<Context> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<qt.m> jVar3, dl0.j<List<au.a0>> jVar4, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar5, dl0.j<String> jVar6, dl0.j<qm.j> jVar7, dl0.j<wt.m> jVar8, dl0.j<com.disney.wdpro.commons.monitor.v> jVar9) {
        return new g2(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static f2 c(Context context, StickyEventBus stickyEventBus, qt.m mVar, List<au.a0> list, com.disney.wdpro.facilityui.fragments.y0 y0Var, String str, qm.j jVar, wt.m mVar2, com.disney.wdpro.commons.monitor.v vVar) {
        return new f2(context, stickyEventBus, mVar, list, y0Var, str, jVar, mVar2, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f2 get() {
        return c((Context) this.contextProvider.get(), (StickyEventBus) this.busProvider.get(), (qt.m) this.facilityManagerProvider.get(), (List) this.propertiesProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (String) this.waitTimesSortOrderRegexProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (wt.m) this.travelTimeProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get());
    }
}
