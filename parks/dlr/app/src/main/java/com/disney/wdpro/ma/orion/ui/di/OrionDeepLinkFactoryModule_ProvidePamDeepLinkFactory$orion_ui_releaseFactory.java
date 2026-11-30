package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeepLinkFactoryModule_ProvidePamDeepLinkFactory$orion_ui_releaseFactory implements tk0.e<OrionPamDeepLinkFactory> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<OrionDeepLinkFactoryModule.PamDeepLinkScheme> deepLinkSchemeProvider;
    private final OrionDeepLinkFactoryModule module;
    private final tk0.j<OrionInternalDeepLinks> orionInternalDeepLinksProvider;
    private final tk0.j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;

    private OrionDeepLinkFactoryModule_ProvidePamDeepLinkFactory$orion_ui_releaseFactory(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<OrionInternalDeepLinks> jVar3, tk0.j<OrionDeepLinkFactoryModule.PamDeepLinkScheme> jVar4, tk0.j<PamFlowTypeRepository> jVar5) {
        this.module = orionDeepLinkFactoryModule;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.orionInternalDeepLinksProvider = jVar3;
        this.deepLinkSchemeProvider = jVar4;
        this.pamFlowTypeRepositoryProvider = jVar5;
    }

    public static OrionDeepLinkFactoryModule_ProvidePamDeepLinkFactory$orion_ui_releaseFactory create(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<OrionInternalDeepLinks> jVar3, tk0.j<OrionDeepLinkFactoryModule.PamDeepLinkScheme> jVar4, tk0.j<PamFlowTypeRepository> jVar5) {
        return new OrionDeepLinkFactoryModule_ProvidePamDeepLinkFactory$orion_ui_releaseFactory(orionDeepLinkFactoryModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionPamDeepLinkFactory providePamDeepLinkFactory$orion_ui_release(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, Context context, com.disney.wdpro.analytics.o oVar, OrionInternalDeepLinks orionInternalDeepLinks, OrionDeepLinkFactoryModule.PamDeepLinkScheme pamDeepLinkScheme, PamFlowTypeRepository pamFlowTypeRepository) {
        return (OrionPamDeepLinkFactory) tk0.i.e(orionDeepLinkFactoryModule.providePamDeepLinkFactory$orion_ui_release(context, oVar, orionInternalDeepLinks, pamDeepLinkScheme, pamFlowTypeRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamDeepLinkFactory m197get() {
        return providePamDeepLinkFactory$orion_ui_release(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionInternalDeepLinks) this.orionInternalDeepLinksProvider.get(), (OrionDeepLinkFactoryModule.PamDeepLinkScheme) this.deepLinkSchemeProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get());
    }
}
