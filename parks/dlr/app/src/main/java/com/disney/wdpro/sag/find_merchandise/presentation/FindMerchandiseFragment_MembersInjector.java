package com.disney.wdpro.sag.find_merchandise.presentation;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FindMerchandiseFragment_MembersInjector implements sk0.b<FindMerchandiseFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel>> findMerchViewModelFactoryProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.aligator.c> navigatorProvider;
    private final tk0.j<ProfileConfiguration> profileConfigurationProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<com.disney.wdpro.fnb.commons.hybrid.presentation.g>> viewModelFactoryProvider;

    private FindMerchandiseFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.fnb.commons.k<com.disney.wdpro.fnb.commons.hybrid.presentation.g>> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel>> jVar4, tk0.j<ProfileConfiguration> jVar5, tk0.j<com.disney.wdpro.aligator.c> jVar6, tk0.j<com.disney.wdpro.commons.monitor.l> jVar7) {
        this.busProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.findMerchViewModelFactoryProvider = jVar4;
        this.profileConfigurationProvider = jVar5;
        this.navigatorProvider = jVar6;
        this.locationMonitorProvider = jVar7;
    }

    public static sk0.b<FindMerchandiseFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.fnb.commons.k<com.disney.wdpro.fnb.commons.hybrid.presentation.g>> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel>> jVar4, tk0.j<ProfileConfiguration> jVar5, tk0.j<com.disney.wdpro.aligator.c> jVar6, tk0.j<com.disney.wdpro.commons.monitor.l> jVar7) {
        return new FindMerchandiseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectFindMerchViewModelFactory(FindMerchandiseFragment findMerchandiseFragment, com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel> kVar) {
        findMerchandiseFragment.findMerchViewModelFactory = kVar;
    }

    public static void injectLocationMonitor(FindMerchandiseFragment findMerchandiseFragment, com.disney.wdpro.commons.monitor.l lVar) {
        findMerchandiseFragment.locationMonitor = lVar;
    }

    public static void injectNavigator(FindMerchandiseFragment findMerchandiseFragment, com.disney.wdpro.aligator.c cVar) {
        findMerchandiseFragment.navigator = cVar;
    }

    public static void injectProfileConfiguration(FindMerchandiseFragment findMerchandiseFragment, ProfileConfiguration profileConfiguration) {
        findMerchandiseFragment.profileConfiguration = profileConfiguration;
    }

    public void injectMembers(FindMerchandiseFragment findMerchandiseFragment) {
        com.disney.wdpro.fnb.commons.b.a(findMerchandiseFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.fnb.commons.hybrid.presentation.f.b(findMerchandiseFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
        com.disney.wdpro.fnb.commons.hybrid.presentation.f.a(findMerchandiseFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        injectFindMerchViewModelFactory(findMerchandiseFragment, (com.disney.wdpro.fnb.commons.k) this.findMerchViewModelFactoryProvider.get());
        injectProfileConfiguration(findMerchandiseFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectNavigator(findMerchandiseFragment, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
        injectLocationMonitor(findMerchandiseFragment, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
    }
}
