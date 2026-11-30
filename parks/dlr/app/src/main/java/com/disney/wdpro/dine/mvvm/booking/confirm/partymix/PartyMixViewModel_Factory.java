package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class PartyMixViewModel_Factory implements tk0.e<PartyMixViewModel> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<ConfirmSessionProvider> confirmSessionProvider;
    private final tk0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final tk0.j<DineBookingManager> diningBookingManagerProvider;
    private final tk0.j<PartyMixNavigator> navigatorProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<PartyMixResourceWrapper> resourceWrapperProvider;

    private PartyMixViewModel_Factory(tk0.j<StickyEventBus> jVar, tk0.j<PartyMixNavigator> jVar2, tk0.j<ConfirmSessionProvider> jVar3, tk0.j<DineBookingManager> jVar4, tk0.j<ProfileManager> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<PartyMixResourceWrapper> jVar7, tk0.j<DineAnalyticsHelper> jVar8, tk0.j<RemoteConfiguration> jVar9) {
        this.busProvider = jVar;
        this.navigatorProvider = jVar2;
        this.confirmSessionProvider = jVar3;
        this.diningBookingManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.resourceWrapperProvider = jVar7;
        this.dineAnalyticsHelperProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
    }

    public static PartyMixViewModel_Factory create(tk0.j<StickyEventBus> jVar, tk0.j<PartyMixNavigator> jVar2, tk0.j<ConfirmSessionProvider> jVar3, tk0.j<DineBookingManager> jVar4, tk0.j<ProfileManager> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<PartyMixResourceWrapper> jVar7, tk0.j<DineAnalyticsHelper> jVar8, tk0.j<RemoteConfiguration> jVar9) {
        return new PartyMixViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static PartyMixViewModel newInstance(StickyEventBus stickyEventBus, PartyMixNavigator partyMixNavigator, ConfirmSessionProvider confirmSessionProvider, DineBookingManager dineBookingManager, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar, PartyMixResourceWrapper partyMixResourceWrapper, DineAnalyticsHelper dineAnalyticsHelper, RemoteConfiguration remoteConfiguration) {
        return new PartyMixViewModel(stickyEventBus, partyMixNavigator, confirmSessionProvider, dineBookingManager, profileManager, fVar, partyMixResourceWrapper, dineAnalyticsHelper, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyMixViewModel m144get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (PartyMixNavigator) this.navigatorProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (DineBookingManager) this.diningBookingManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (PartyMixResourceWrapper) this.resourceWrapperProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
