package com.disney.wdpro.ma.orion.ui.experiences.di;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidator;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperiencesNavOutputsImpl_Factory implements e<OrionExperiencesNavOutputsImpl> {
    private final j<OrionExperienceAnalyticsHelper> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final j<OrionInternalDeepLinks> internalDeepLinksProvider;
    private final j<OrionInternalDeepLinks> orionInternalDeepLinksProvider;
    private final j<OrionPamDeepLinkFactory> pamDeepLinkFactoryProvider;
    private final j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;
    private final j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final j<OrionTipBoardRefreshValidator> refreshValidatorProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<x> timeProvider;
    private final j<OrionVQDeepLinkFactory> vqDeepLinkFactoryProvider;

    private OrionExperiencesNavOutputsImpl_Factory(j<x> jVar, j<Context> jVar2, j<ScreenNavigationHelper> jVar3, j<OrionExperienceAnalyticsHelper> jVar4, j<OrionExternalDeepLinkFactory> jVar5, j<OrionPamDeepLinkFactory> jVar6, j<OrionVQDeepLinkFactory> jVar7, j<OrionExperienceProductStringHelper> jVar8, j<OrionInternalDeepLinks> jVar9, j<OrionInternalDeepLinks> jVar10, j<PamFlowTypeRepository> jVar11, j<OrionTipBoardRefreshValidator> jVar12) {
        this.timeProvider = jVar;
        this.contextProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.deepLinkFactoryProvider = jVar5;
        this.pamDeepLinkFactoryProvider = jVar6;
        this.vqDeepLinkFactoryProvider = jVar7;
        this.productStringHelperProvider = jVar8;
        this.internalDeepLinksProvider = jVar9;
        this.orionInternalDeepLinksProvider = jVar10;
        this.pamFlowTypeRepositoryProvider = jVar11;
        this.refreshValidatorProvider = jVar12;
    }

    public static OrionExperiencesNavOutputsImpl_Factory create(j<x> jVar, j<Context> jVar2, j<ScreenNavigationHelper> jVar3, j<OrionExperienceAnalyticsHelper> jVar4, j<OrionExternalDeepLinkFactory> jVar5, j<OrionPamDeepLinkFactory> jVar6, j<OrionVQDeepLinkFactory> jVar7, j<OrionExperienceProductStringHelper> jVar8, j<OrionInternalDeepLinks> jVar9, j<OrionInternalDeepLinks> jVar10, j<PamFlowTypeRepository> jVar11, j<OrionTipBoardRefreshValidator> jVar12) {
        return new OrionExperiencesNavOutputsImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static OrionExperiencesNavOutputsImpl newInstance(x xVar, Context context, ScreenNavigationHelper screenNavigationHelper, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, OrionPamDeepLinkFactory orionPamDeepLinkFactory, OrionVQDeepLinkFactory orionVQDeepLinkFactory, OrionExperienceProductStringHelper orionExperienceProductStringHelper, OrionInternalDeepLinks orionInternalDeepLinks, OrionInternalDeepLinks orionInternalDeepLinks2, PamFlowTypeRepository pamFlowTypeRepository, OrionTipBoardRefreshValidator orionTipBoardRefreshValidator) {
        return new OrionExperiencesNavOutputsImpl(xVar, context, screenNavigationHelper, orionExperienceAnalyticsHelper, orionExternalDeepLinkFactory, orionPamDeepLinkFactory, orionVQDeepLinkFactory, orionExperienceProductStringHelper, orionInternalDeepLinks, orionInternalDeepLinks2, pamFlowTypeRepository, orionTipBoardRefreshValidator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperiencesNavOutputsImpl m283get() {
        return newInstance((x) this.timeProvider.get(), (Context) this.contextProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (OrionExperienceAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (OrionPamDeepLinkFactory) this.pamDeepLinkFactoryProvider.get(), (OrionVQDeepLinkFactory) this.vqDeepLinkFactoryProvider.get(), (OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (OrionInternalDeepLinks) this.internalDeepLinksProvider.get(), (OrionInternalDeepLinks) this.orionInternalDeepLinksProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get(), (OrionTipBoardRefreshValidator) this.refreshValidatorProvider.get());
    }
}
