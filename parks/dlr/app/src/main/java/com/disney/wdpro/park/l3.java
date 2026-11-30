package com.disney.wdpro.park;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l3 implements tk0.e<com.disney.wdpro.commons.deeplink.a0> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<Function1<Uri, IntentNavigationEntry>> deepLinkFinderNavigationFunctionProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.c> facilityDetailsMapNavigationProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailsNavigationProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.k> facilityTypeContainerProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    private l3(n1 n1Var, tk0.j<Context> jVar, tk0.j<Function1<Uri, IntentNavigationEntry>> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar3, tk0.j<yn.l> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<com.disney.wdpro.commons.utils.a> jVar6, tk0.j<LiveConfigurations> jVar7, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar8, tk0.j<com.disney.wdpro.commons.settings.f> jVar9, tk0.j<yn.i> jVar10, tk0.j<com.disney.wdpro.facilityui.fragments.finder.c> jVar11, tk0.j<com.disney.wdpro.commons.n> jVar12) {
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

    public static l3 a(n1 n1Var, tk0.j<Context> jVar, tk0.j<Function1<Uri, IntentNavigationEntry>> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar3, tk0.j<yn.l> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<com.disney.wdpro.commons.utils.a> jVar6, tk0.j<LiveConfigurations> jVar7, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar8, tk0.j<com.disney.wdpro.commons.settings.f> jVar9, tk0.j<yn.i> jVar10, tk0.j<com.disney.wdpro.facilityui.fragments.finder.c> jVar11, tk0.j<com.disney.wdpro.commons.n> jVar12) {
        return new l3(n1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static com.disney.wdpro.commons.deeplink.a0 c(n1 n1Var, Context context, Function1<Uri, IntentNavigationEntry> function1, com.disney.wdpro.facilityui.manager.k kVar, sk0.a<yn.l> aVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.utils.a aVar2, LiveConfigurations liveConfigurations, com.disney.wdpro.facilityui.fragments.finder.d dVar, com.disney.wdpro.commons.settings.f fVar, yn.i iVar, com.disney.wdpro.facilityui.fragments.finder.c cVar, com.disney.wdpro.commons.n nVar) {
        return (com.disney.wdpro.commons.deeplink.a0) tk0.i.e(n1Var.w0(context, function1, kVar, aVar, oVar, aVar2, liveConfigurations, dVar, fVar, iVar, cVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.a0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (Function1) this.deepLinkFinderNavigationFunctionProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facilityTypeContainerProvider.get(), tk0.d.c(this.facilityRepositoryProvider), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailsNavigationProvider.get(), (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get(), (yn.i) this.experienceRepositoryProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.c) this.facilityDetailsMapNavigationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
