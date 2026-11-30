package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes33.dex */
public final class PartyMixViewModel_Factory implements jm0.e<PartyMixViewModel> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<ConfirmSessionProvider> confirmSessionProvider;
    private final jm0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final jm0.j<DineBookingManager> diningBookingManagerProvider;
    private final jm0.j<PartyMixNavigator> navigatorProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<PartyMixResourceWrapper> resourceWrapperProvider;

    private PartyMixViewModel_Factory(jm0.j<StickyEventBus> jVar, jm0.j<PartyMixNavigator> jVar2, jm0.j<ConfirmSessionProvider> jVar3, jm0.j<DineBookingManager> jVar4, jm0.j<ProfileManager> jVar5, jm0.j<AuthenticationManager> jVar6, jm0.j<PartyMixResourceWrapper> jVar7, jm0.j<DineAnalyticsHelper> jVar8, jm0.j<RemoteConfiguration> jVar9) {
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

    public static PartyMixViewModel_Factory create(jm0.j<StickyEventBus> jVar, jm0.j<PartyMixNavigator> jVar2, jm0.j<ConfirmSessionProvider> jVar3, jm0.j<DineBookingManager> jVar4, jm0.j<ProfileManager> jVar5, jm0.j<AuthenticationManager> jVar6, jm0.j<PartyMixResourceWrapper> jVar7, jm0.j<DineAnalyticsHelper> jVar8, jm0.j<RemoteConfiguration> jVar9) {
        return new PartyMixViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static PartyMixViewModel newInstance(StickyEventBus stickyEventBus, PartyMixNavigator partyMixNavigator, ConfirmSessionProvider confirmSessionProvider, DineBookingManager dineBookingManager, ProfileManager profileManager, AuthenticationManager authenticationManager, PartyMixResourceWrapper partyMixResourceWrapper, DineAnalyticsHelper dineAnalyticsHelper, RemoteConfiguration remoteConfiguration) {
        return new PartyMixViewModel(stickyEventBus, partyMixNavigator, confirmSessionProvider, dineBookingManager, profileManager, authenticationManager, partyMixResourceWrapper, dineAnalyticsHelper, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyMixViewModel m183get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (PartyMixNavigator) this.navigatorProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (DineBookingManager) this.diningBookingManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (PartyMixResourceWrapper) this.resourceWrapperProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
