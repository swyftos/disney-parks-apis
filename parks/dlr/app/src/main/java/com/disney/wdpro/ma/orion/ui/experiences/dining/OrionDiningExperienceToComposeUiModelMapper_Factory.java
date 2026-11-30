package com.disney.wdpro.ma.orion.ui.experiences.dining;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.OrionDiningExperienceAnalyticsHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDiningExperienceToComposeUiModelMapper_Factory implements tk0.e<OrionDiningExperienceToComposeUiModelMapper> {
    private final j<OrionActionItemAccessibilityHelper> actionItemAccessibilityHelperProvider;
    private final j<OrionDiningExperienceAnalyticsHelper> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final j<OrionInternalDeepLinks> internalDeepLinksProvider;
    private final j<ScreenNavigationHelper> navigationHelperProvider;
    private final j<x> timeProvider;

    private OrionDiningExperienceToComposeUiModelMapper_Factory(j<ScreenNavigationHelper> jVar, j<OrionExternalDeepLinkFactory> jVar2, j<OrionInternalDeepLinks> jVar3, j<OrionActionItemAccessibilityHelper> jVar4, j<OrionDiningExperienceAnalyticsHelper> jVar5, j<x> jVar6, j<o> jVar7) {
        this.navigationHelperProvider = jVar;
        this.deepLinkFactoryProvider = jVar2;
        this.internalDeepLinksProvider = jVar3;
        this.actionItemAccessibilityHelperProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.timeProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static OrionDiningExperienceToComposeUiModelMapper_Factory create(j<ScreenNavigationHelper> jVar, j<OrionExternalDeepLinkFactory> jVar2, j<OrionInternalDeepLinks> jVar3, j<OrionActionItemAccessibilityHelper> jVar4, j<OrionDiningExperienceAnalyticsHelper> jVar5, j<x> jVar6, j<o> jVar7) {
        return new OrionDiningExperienceToComposeUiModelMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static OrionDiningExperienceToComposeUiModelMapper newInstance(ScreenNavigationHelper screenNavigationHelper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, OrionInternalDeepLinks orionInternalDeepLinks, OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper, x xVar, o oVar) {
        return new OrionDiningExperienceToComposeUiModelMapper(screenNavigationHelper, orionExternalDeepLinkFactory, orionInternalDeepLinks, orionActionItemAccessibilityHelper, orionDiningExperienceAnalyticsHelper, xVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDiningExperienceToComposeUiModelMapper m289get() {
        return newInstance((ScreenNavigationHelper) this.navigationHelperProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (OrionInternalDeepLinks) this.internalDeepLinksProvider.get(), (OrionActionItemAccessibilityHelper) this.actionItemAccessibilityHelperProvider.get(), (OrionDiningExperienceAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
