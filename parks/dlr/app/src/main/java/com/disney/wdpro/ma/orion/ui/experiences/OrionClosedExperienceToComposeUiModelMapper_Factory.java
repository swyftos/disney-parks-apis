package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionClosedExperienceToComposeUiModelMapper_Factory implements tk0.e<OrionClosedExperienceToComposeUiModelMapper> {
    private final tk0.j<OrionExperienceAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final tk0.j<ScreenNavigationHelper> navigationHelperProvider;

    private OrionClosedExperienceToComposeUiModelMapper_Factory(tk0.j<ScreenNavigationHelper> jVar, tk0.j<OrionExternalDeepLinkFactory> jVar2, tk0.j<OrionExperienceAnalyticsHelper> jVar3) {
        this.navigationHelperProvider = jVar;
        this.deepLinkFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static OrionClosedExperienceToComposeUiModelMapper_Factory create(tk0.j<ScreenNavigationHelper> jVar, tk0.j<OrionExternalDeepLinkFactory> jVar2, tk0.j<OrionExperienceAnalyticsHelper> jVar3) {
        return new OrionClosedExperienceToComposeUiModelMapper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionClosedExperienceToComposeUiModelMapper newInstance(ScreenNavigationHelper screenNavigationHelper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper) {
        return new OrionClosedExperienceToComposeUiModelMapper(screenNavigationHelper, orionExternalDeepLinkFactory, orionExperienceAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionClosedExperienceToComposeUiModelMapper m224get() {
        return newInstance((ScreenNavigationHelper) this.navigationHelperProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (OrionExperienceAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
