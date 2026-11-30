package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules.OrionDeepLinkReporter;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory implements jm0.e<c0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final OrionPamDeepLinkingModule module;
    private final jm0.j<OrionDeepLinkReporter> newRelicDeeplinkReporterProvider;
    private final jm0.j<OrionDeepLinkHelper> orionDeepLinkHelperProvider;
    private final jm0.j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;

    private OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory(OrionPamDeepLinkingModule orionPamDeepLinkingModule, jm0.j<Context> jVar, jm0.j<OrionDeepLinkReporter> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3, jm0.j<OrionDeepLinkHelper> jVar4, jm0.j<PamFlowTypeRepository> jVar5) {
        this.module = orionPamDeepLinkingModule;
        this.contextProvider = jVar;
        this.newRelicDeeplinkReporterProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.orionDeepLinkHelperProvider = jVar4;
        this.pamFlowTypeRepositoryProvider = jVar5;
    }

    public static OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory create(OrionPamDeepLinkingModule orionPamDeepLinkingModule, jm0.j<Context> jVar, jm0.j<OrionDeepLinkReporter> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3, jm0.j<OrionDeepLinkHelper> jVar4, jm0.j<PamFlowTypeRepository> jVar5) {
        return new OrionPamDeepLinkingModule_ProvideFacilityExperienceDeepLinks$orion_ui_releaseFactory(orionPamDeepLinkingModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static c0 provideFacilityExperienceDeepLinks$orion_ui_release(OrionPamDeepLinkingModule orionPamDeepLinkingModule, Context context, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, OrionDeepLinkHelper orionDeepLinkHelper, PamFlowTypeRepository pamFlowTypeRepository) {
        return (c0) jm0.i.e(orionPamDeepLinkingModule.provideFacilityExperienceDeepLinks$orion_ui_release(context, orionDeepLinkReporter, oVar, orionDeepLinkHelper, pamFlowTypeRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m204get() {
        return provideFacilityExperienceDeepLinks$orion_ui_release(this.module, (Context) this.contextProvider.get(), (OrionDeepLinkReporter) this.newRelicDeeplinkReporterProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionDeepLinkHelper) this.orionDeepLinkHelperProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get());
    }
}
