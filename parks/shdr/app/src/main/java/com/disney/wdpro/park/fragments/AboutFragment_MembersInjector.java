package com.disney.wdpro.park.fragments;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.dashboard.models.LicenseItem;
import com.disney.wdpro.park.helpers.LegalNavigation;
import com.disney.wdpro.park.model.LegalEntry;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AboutFragment_MembersInjector implements MembersInjector {
    private final Provider<List<LegalEntry>> aboutLegalEntriesProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<LicenseItem> licenseItemProvider;
    private final Provider<LegalNavigation> licenseNavigationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public AboutFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<List<LegalEntry>> provider6, Provider<LicenseItem> provider7, Provider<LegalNavigation> provider8) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.aboutLegalEntriesProvider = provider6;
        this.licenseItemProvider = provider7;
        this.licenseNavigationProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<List<LegalEntry>> provider6, Provider<LicenseItem> provider7, Provider<LegalNavigation> provider8) {
        return new AboutFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAboutLegalEntries(AboutFragment aboutFragment, List<LegalEntry> list) {
        aboutFragment.aboutLegalEntries = list;
    }

    public static void injectLicenseItem(AboutFragment aboutFragment, LicenseItem licenseItem) {
        aboutFragment.licenseItem = licenseItem;
    }

    public static void injectLicenseNavigation(AboutFragment aboutFragment, LegalNavigation legalNavigation) {
        aboutFragment.licenseNavigation = legalNavigation;
    }

    public void injectMembers(AboutFragment aboutFragment) {
        BaseFragment_MembersInjector.injectBus(aboutFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(aboutFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(aboutFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(aboutFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(aboutFragment, this.navigationListenerProvider.get());
        injectAboutLegalEntries(aboutFragment, this.aboutLegalEntriesProvider.get());
        injectLicenseItem(aboutFragment, this.licenseItemProvider.get());
        injectLicenseNavigation(aboutFragment, this.licenseNavigationProvider.get());
    }
}
