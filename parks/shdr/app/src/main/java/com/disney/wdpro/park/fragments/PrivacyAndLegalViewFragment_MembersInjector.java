package com.disney.wdpro.park.fragments;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.model.LegalEntry;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PrivacyAndLegalViewFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<List<LegalEntry>> privacyAndLegalEntriesProvider;

    public PrivacyAndLegalViewFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<List<LegalEntry>> provider6) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.privacyAndLegalEntriesProvider = provider6;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<List<LegalEntry>> provider6) {
        return new PrivacyAndLegalViewFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static void injectPrivacyAndLegalEntries(PrivacyAndLegalViewFragment privacyAndLegalViewFragment, List<LegalEntry> list) {
        privacyAndLegalViewFragment.privacyAndLegalEntries = list;
    }

    public void injectMembers(PrivacyAndLegalViewFragment privacyAndLegalViewFragment) {
        BaseFragment_MembersInjector.injectBus(privacyAndLegalViewFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(privacyAndLegalViewFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(privacyAndLegalViewFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(privacyAndLegalViewFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(privacyAndLegalViewFragment, this.navigationListenerProvider.get());
        injectPrivacyAndLegalEntries(privacyAndLegalViewFragment, this.privacyAndLegalEntriesProvider.get());
    }
}
