package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules.OrionDeepLinkReporter;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory implements tk0.e<a0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final OrionPamDeepLinkingModule module;
    private final tk0.j<OrionDeepLinkReporter> newRelicDeeplinkReporterProvider;
    private final tk0.j<OrionDeepLinkHelper> orionDeepLinkHelperProvider;
    private final tk0.j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;

    private OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory(OrionPamDeepLinkingModule orionPamDeepLinkingModule, tk0.j<Context> jVar, tk0.j<OrionDeepLinkReporter> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<OrionDeepLinkHelper> jVar4, tk0.j<PamFlowTypeRepository> jVar5) {
        this.module = orionPamDeepLinkingModule;
        this.contextProvider = jVar;
        this.newRelicDeeplinkReporterProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.orionDeepLinkHelperProvider = jVar4;
        this.pamFlowTypeRepositoryProvider = jVar5;
    }

    public static OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory create(OrionPamDeepLinkingModule orionPamDeepLinkingModule, tk0.j<Context> jVar, tk0.j<OrionDeepLinkReporter> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<OrionDeepLinkHelper> jVar4, tk0.j<PamFlowTypeRepository> jVar5) {
        return new OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory(orionPamDeepLinkingModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a0 provideFacilityExperienceDeepLinks$orion_ui_release(OrionPamDeepLinkingModule orionPamDeepLinkingModule, Context context, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, OrionDeepLinkHelper orionDeepLinkHelper, PamFlowTypeRepository pamFlowTypeRepository) {
        return (a0) tk0.i.e(orionPamDeepLinkingModule.provideFacilityExperienceDeepLinks$orion_ui_release(context, orionDeepLinkReporter, oVar, orionDeepLinkHelper, pamFlowTypeRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m204get() {
        return provideFacilityExperienceDeepLinks$orion_ui_release(this.module, (Context) this.contextProvider.get(), (OrionDeepLinkReporter) this.newRelicDeeplinkReporterProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionDeepLinkHelper) this.orionDeepLinkHelperProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get());
    }
}
