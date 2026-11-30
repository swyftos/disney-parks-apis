package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import com.squareup.otto.StickyEventBus;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g2 implements tk0.e<f2> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<List<ro.a0>> propertiesProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.m> travelTimeProvider;
    private final tk0.j<String> waitTimesSortOrderRegexProvider;

    private g2(tk0.j<Context> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar3, tk0.j<List<ro.a0>> jVar4, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar5, tk0.j<String> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar8, tk0.j<com.disney.wdpro.commons.monitor.v> jVar9) {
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

    public static g2 a(tk0.j<Context> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar3, tk0.j<List<ro.a0>> jVar4, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar5, tk0.j<String> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar8, tk0.j<com.disney.wdpro.commons.monitor.v> jVar9) {
        return new g2(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static f2 c(Context context, StickyEventBus stickyEventBus, com.disney.wdpro.facilityui.manager.n nVar, List<ro.a0> list, com.disney.wdpro.facilityui.fragments.y0 y0Var, String str, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.facilityui.maps.provider.m mVar, com.disney.wdpro.commons.monitor.v vVar) {
        return new f2(context, stickyEventBus, nVar, list, y0Var, str, kVar, mVar, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f2 get() {
        return c((Context) this.contextProvider.get(), (StickyEventBus) this.busProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (List) this.propertiesProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (String) this.waitTimesSortOrderRegexProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.facilityui.maps.provider.m) this.travelTimeProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get());
    }
}
