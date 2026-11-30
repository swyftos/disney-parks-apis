package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: classes32.dex */
public final class t3 implements jm0.e<com.disney.wdpro.facilityui.fragments.y0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.t3> mobileOrderpinBubbleCtaProvider;
    private final k3 module;
    private final jm0.j<com.disney.wdpro.park.helpers.p> segmentationHelperProvider;
    private final jm0.j<com.disney.wdpro.wayfindingui.ui.ctas.b> wayfindingNavigationEntriesProvider;

    private t3(k3 k3Var, jm0.j<com.disney.wdpro.wayfindingui.ui.ctas.b> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.facilityui.fragments.t3> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<LiveConfigurations> jVar5, jm0.j<oo.j> jVar6, jm0.j<com.disney.wdpro.commons.utils.l> jVar7, jm0.j<com.disney.wdpro.analytics.o> jVar8, jm0.j<com.disney.wdpro.park.helpers.p> jVar9) {
        this.module = k3Var;
        this.wayfindingNavigationEntriesProvider = jVar;
        this.contextProvider = jVar2;
        this.mobileOrderpinBubbleCtaProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.experienceRepositoryProvider = jVar6;
        this.glueTextUtilProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.segmentationHelperProvider = jVar9;
    }

    public static t3 a(k3 k3Var, jm0.j<com.disney.wdpro.wayfindingui.ui.ctas.b> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.facilityui.fragments.t3> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<LiveConfigurations> jVar5, jm0.j<oo.j> jVar6, jm0.j<com.disney.wdpro.commons.utils.l> jVar7, jm0.j<com.disney.wdpro.analytics.o> jVar8, jm0.j<com.disney.wdpro.park.helpers.p> jVar9) {
        return new t3(k3Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static com.disney.wdpro.facilityui.fragments.y0 c(k3 k3Var, com.disney.wdpro.wayfindingui.ui.ctas.b bVar, Context context, com.disney.wdpro.facilityui.fragments.t3 t3Var, com.disney.wdpro.analytics.k kVar, LiveConfigurations liveConfigurations, oo.j jVar, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.helpers.p pVar) {
        return (com.disney.wdpro.facilityui.fragments.y0) jm0.i.e(k3Var.m(bVar, context, t3Var, kVar, liveConfigurations, jVar, lVar, oVar, pVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.y0 get() {
        return c(this.module, (com.disney.wdpro.wayfindingui.ui.ctas.b) this.wayfindingNavigationEntriesProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.t3) this.mobileOrderpinBubbleCtaProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (oo.j) this.experienceRepositoryProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.park.helpers.p) this.segmentationHelperProvider.get());
    }
}
