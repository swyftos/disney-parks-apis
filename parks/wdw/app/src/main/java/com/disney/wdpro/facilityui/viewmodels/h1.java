package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import com.squareup.otto.StickyEventBus;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 implements jm0.e<g1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityManagerProvider;
    private final jm0.j<List<gp.b0>> propertiesProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.m> travelTimeProvider;
    private final jm0.j<String> waitTimesSortOrderRegexProvider;

    private h1(jm0.j<Context> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar3, jm0.j<List<gp.b0>> jVar4, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar5, jm0.j<String> jVar6, jm0.j<com.disney.wdpro.analytics.k> jVar7, jm0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar8, jm0.j<com.disney.wdpro.commons.monitor.v> jVar9) {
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

    public static h1 a(jm0.j<Context> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar3, jm0.j<List<gp.b0>> jVar4, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar5, jm0.j<String> jVar6, jm0.j<com.disney.wdpro.analytics.k> jVar7, jm0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar8, jm0.j<com.disney.wdpro.commons.monitor.v> jVar9) {
        return new h1(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static g1 c(Context context, StickyEventBus stickyEventBus, com.disney.wdpro.facilityui.manager.p pVar, List<gp.b0> list, com.disney.wdpro.facilityui.fragments.y0 y0Var, String str, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.facilityui.maps.provider.m mVar, com.disney.wdpro.commons.monitor.v vVar) {
        return new g1(context, stickyEventBus, pVar, list, y0Var, str, kVar, mVar, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g1 get() {
        return c((Context) this.contextProvider.get(), (StickyEventBus) this.busProvider.get(), (com.disney.wdpro.facilityui.manager.p) this.facilityManagerProvider.get(), (List) this.propertiesProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (String) this.waitTimesSortOrderRegexProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.facilityui.maps.provider.m) this.travelTimeProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get());
    }
}
