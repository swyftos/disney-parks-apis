package com.disney.cruise.disneycruise.viewmodels;

import com.disney.cruise.disneycruise.analytics.LandingPageAnalytics;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LandingPageViewModel_Factory implements Factory<LandingPageViewModel> {
    private final Provider<AdobeIdentityHelper> adobeIdentityHelperProvider;
    private final Provider<LandingPageAnalytics> analyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<GtmConfig> gtmConfigProvider;

    private LandingPageViewModel_Factory(Provider<LandingPageAnalytics> analyticsProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<GtmConfig> gtmConfigProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        this.analyticsProvider = analyticsProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.adobeIdentityHelperProvider = adobeIdentityHelperProvider;
    }

    @Override // javax.inject.Provider
    public LandingPageViewModel get() {
        return newInstance(this.analyticsProvider.get(), this.authenticationManagerProvider.get(), this.gtmConfigProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.adobeIdentityHelperProvider.get());
    }

    public static LandingPageViewModel_Factory create(Provider<LandingPageAnalytics> analyticsProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<GtmConfig> gtmConfigProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        return new LandingPageViewModel_Factory(analyticsProvider, authenticationManagerProvider, gtmConfigProvider, atHomeConfigPreferenceProvider, adobeIdentityHelperProvider);
    }

    public static LandingPageViewModel newInstance(LandingPageAnalytics analytics, AuthenticationManager authenticationManager, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, AdobeIdentityHelper adobeIdentityHelper) {
        return new LandingPageViewModel(analytics, authenticationManager, gtmConfig, atHomeConfigPreference, adobeIdentityHelper);
    }
}
