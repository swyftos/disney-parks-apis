package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.OrionSelectionConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsSelectionConfirmedViewModel_Factory implements tk0.e<OrionFlexModsSelectionConfirmedViewModel> {
    private final tk0.j<OrionSelectionConfirmedAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<OrionScreenContentRepository<OrionFlexModsSelectionConfirmedScreenContent>> contentRepositoryProvider;
    private final tk0.j<OrionLegalDetailsScreenNavigator> legalDetailsScreenNavigatorProvider;
    private final tk0.j<OrionGenieOnboarding> orionGenieOnboardingProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<OrionFlexModsSelectionConfirmedViewTypeFactory> viewTypeFactoryProvider;

    private OrionFlexModsSelectionConfirmedViewModel_Factory(tk0.j<OrionFlexModsSelectionConfirmedViewTypeFactory> jVar, tk0.j<OrionScreenContentRepository<OrionFlexModsSelectionConfirmedScreenContent>> jVar2, tk0.j<OrionLegalDetailsScreenNavigator> jVar3, tk0.j<OrionSelectionConfirmedAnalyticsHelper> jVar4, tk0.j<OrionGenieOnboarding> jVar5, tk0.j<x> jVar6) {
        this.viewTypeFactoryProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.legalDetailsScreenNavigatorProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.orionGenieOnboardingProvider = jVar5;
        this.timeProvider = jVar6;
    }

    public static OrionFlexModsSelectionConfirmedViewModel_Factory create(tk0.j<OrionFlexModsSelectionConfirmedViewTypeFactory> jVar, tk0.j<OrionScreenContentRepository<OrionFlexModsSelectionConfirmedScreenContent>> jVar2, tk0.j<OrionLegalDetailsScreenNavigator> jVar3, tk0.j<OrionSelectionConfirmedAnalyticsHelper> jVar4, tk0.j<OrionGenieOnboarding> jVar5, tk0.j<x> jVar6) {
        return new OrionFlexModsSelectionConfirmedViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionFlexModsSelectionConfirmedViewModel newInstance(OrionFlexModsSelectionConfirmedViewTypeFactory orionFlexModsSelectionConfirmedViewTypeFactory, OrionScreenContentRepository<OrionFlexModsSelectionConfirmedScreenContent> orionScreenContentRepository, OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, OrionSelectionConfirmedAnalyticsHelper orionSelectionConfirmedAnalyticsHelper, OrionGenieOnboarding orionGenieOnboarding, x xVar) {
        return new OrionFlexModsSelectionConfirmedViewModel(orionFlexModsSelectionConfirmedViewTypeFactory, orionScreenContentRepository, orionLegalDetailsScreenNavigator, orionSelectionConfirmedAnalyticsHelper, orionGenieOnboarding, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsSelectionConfirmedViewModel m397get() {
        return newInstance((OrionFlexModsSelectionConfirmedViewTypeFactory) this.viewTypeFactoryProvider.get(), (OrionScreenContentRepository) this.contentRepositoryProvider.get(), (OrionLegalDetailsScreenNavigator) this.legalDetailsScreenNavigatorProvider.get(), (OrionSelectionConfirmedAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionGenieOnboarding) this.orionGenieOnboardingProvider.get(), (x) this.timeProvider.get());
    }
}
