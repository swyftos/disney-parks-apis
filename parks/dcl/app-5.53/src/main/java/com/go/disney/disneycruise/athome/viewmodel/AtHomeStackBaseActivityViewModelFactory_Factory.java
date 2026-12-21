package com.go.disney.disneycruise.athome.viewmodel;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeStackBaseActivityViewModelFactory_Factory implements Factory<AtHomeStackBaseActivityViewModelFactory> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final Provider<ProfileEventHandler> profileEventHandlerProvider;

    private AtHomeStackBaseActivityViewModelFactory_Factory(Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<ProfileEventHandler> profileEventHandlerProvider, Provider<LightBoxSessionManager> lightBoxSessionManagerProvider, Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider) {
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.profileEventHandlerProvider = profileEventHandlerProvider;
        this.lightBoxSessionManagerProvider = lightBoxSessionManagerProvider;
        this.atHomeAnalyticsUtilsProvider = atHomeAnalyticsUtilsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeStackBaseActivityViewModelFactory m524get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get(), (ProfileEventHandler) this.profileEventHandlerProvider.get(), (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get(), (AtHomeAnalyticsUtils) this.atHomeAnalyticsUtilsProvider.get());
    }

    public static AtHomeStackBaseActivityViewModelFactory_Factory create(Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<ProfileEventHandler> profileEventHandlerProvider, Provider<LightBoxSessionManager> lightBoxSessionManagerProvider, Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider) {
        return new AtHomeStackBaseActivityViewModelFactory_Factory(authenticationManagerProvider, atHomeConfigPreferenceProvider, atHomeAnalyticsProvider, atHomeGuestDataProvider, profileEventHandlerProvider, lightBoxSessionManagerProvider, atHomeAnalyticsUtilsProvider);
    }

    public static AtHomeStackBaseActivityViewModelFactory newInstance(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, AtHomeAnalytics atHomeAnalytics, AtHomeGuestData atHomeGuestData, ProfileEventHandler profileEventHandler, LightBoxSessionManager lightBoxSessionManager, AtHomeAnalyticsUtils atHomeAnalyticsUtils) {
        return new AtHomeStackBaseActivityViewModelFactory(authenticationManager, atHomeConfigPreference, atHomeAnalytics, atHomeGuestData, profileEventHandler, lightBoxSessionManager, atHomeAnalyticsUtils);
    }
}
