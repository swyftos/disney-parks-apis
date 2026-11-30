package com.disney.wdpro.sag.find_merchandise.presentation;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes27.dex */
public final class FindMerchandiseFragment_MembersInjector implements im0.b<FindMerchandiseFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel>> findMerchViewModelFactoryProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.aligator.c> navigatorProvider;
    private final jm0.j<ProfileConfiguration> profileConfigurationProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<com.disney.wdpro.fnb.commons.hybrid.presentation.g>> viewModelFactoryProvider;

    private FindMerchandiseFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.fnb.commons.k<com.disney.wdpro.fnb.commons.hybrid.presentation.g>> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel>> jVar4, jm0.j<ProfileConfiguration> jVar5, jm0.j<com.disney.wdpro.aligator.c> jVar6, jm0.j<com.disney.wdpro.commons.monitor.l> jVar7) {
        this.busProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.findMerchViewModelFactoryProvider = jVar4;
        this.profileConfigurationProvider = jVar5;
        this.navigatorProvider = jVar6;
        this.locationMonitorProvider = jVar7;
    }

    public static im0.b<FindMerchandiseFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.fnb.commons.k<com.disney.wdpro.fnb.commons.hybrid.presentation.g>> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel>> jVar4, jm0.j<ProfileConfiguration> jVar5, jm0.j<com.disney.wdpro.aligator.c> jVar6, jm0.j<com.disney.wdpro.commons.monitor.l> jVar7) {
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
