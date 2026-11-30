package com.disney.wdpro.park;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes22.dex */
public final class k3 implements jm0.e<com.disney.wdpro.commons.deeplink.c0> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<Function1<Uri, IntentNavigationEntry>> deepLinkFinderNavigationFunctionProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.finder.c> facilityDetailsMapNavigationProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailsNavigationProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    private k3(n1 n1Var, jm0.j<Context> jVar, jm0.j<Function1<Uri, IntentNavigationEntry>> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar3, jm0.j<oo.m> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<com.disney.wdpro.commons.utils.a> jVar6, jm0.j<LiveConfigurations> jVar7, jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar8, jm0.j<com.disney.wdpro.commons.settings.f> jVar9, jm0.j<oo.j> jVar10, jm0.j<com.disney.wdpro.facilityui.fragments.finder.c> jVar11, jm0.j<com.disney.wdpro.commons.n> jVar12) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.deepLinkFinderNavigationFunctionProvider = jVar2;
        this.facilityTypeContainerProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
        this.liveConfigurationsProvider = jVar7;
        this.facilityDetailsNavigationProvider = jVar8;
        this.secretConfigProvider = jVar9;
        this.experienceRepositoryProvider = jVar10;
        this.facilityDetailsMapNavigationProvider = jVar11;
        this.parkAppConfigurationProvider = jVar12;
    }

    public static k3 a(n1 n1Var, jm0.j<Context> jVar, jm0.j<Function1<Uri, IntentNavigationEntry>> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar3, jm0.j<oo.m> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<com.disney.wdpro.commons.utils.a> jVar6, jm0.j<LiveConfigurations> jVar7, jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar8, jm0.j<com.disney.wdpro.commons.settings.f> jVar9, jm0.j<oo.j> jVar10, jm0.j<com.disney.wdpro.facilityui.fragments.finder.c> jVar11, jm0.j<com.disney.wdpro.commons.n> jVar12) {
        return new k3(n1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static com.disney.wdpro.commons.deeplink.c0 c(n1 n1Var, Context context, Function1<Uri, IntentNavigationEntry> function1, com.disney.wdpro.facilityui.manager.m mVar, im0.a<oo.m> aVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.utils.a aVar2, LiveConfigurations liveConfigurations, com.disney.wdpro.facilityui.fragments.finder.d dVar, com.disney.wdpro.commons.settings.f fVar, oo.j jVar, com.disney.wdpro.facilityui.fragments.finder.c cVar, com.disney.wdpro.commons.n nVar) {
        return (com.disney.wdpro.commons.deeplink.c0) jm0.i.e(n1Var.v0(context, function1, mVar, aVar, oVar, aVar2, liveConfigurations, dVar, fVar, jVar, cVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.c0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (Function1) this.deepLinkFinderNavigationFunctionProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), jm0.d.c(this.facilityRepositoryProvider), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailsNavigationProvider.get(), (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get(), (oo.j) this.experienceRepositoryProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.c) this.facilityDetailsMapNavigationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
