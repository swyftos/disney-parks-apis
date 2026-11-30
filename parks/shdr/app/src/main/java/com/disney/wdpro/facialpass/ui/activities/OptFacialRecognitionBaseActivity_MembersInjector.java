package com.disney.wdpro.facialpass.ui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facialpass.di.FacialPassConfiguration;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class OptFacialRecognitionBaseActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacialPassConfiguration> facialPassConfigurationProvider;
    private final Provider<FacialPassEnvironment> facialPassEnvironmentProvider;
    private final Provider<HybridNavigationEntriesProvider> hybridNavigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public OptFacialRecognitionBaseActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassConfiguration> provider6, Provider<FacialPassEnvironment> provider7, Provider<HybridNavigationEntriesProvider> provider8) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.facialPassConfigurationProvider = provider6;
        this.facialPassEnvironmentProvider = provider7;
        this.hybridNavigationEntriesProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassConfiguration> provider6, Provider<FacialPassEnvironment> provider7, Provider<HybridNavigationEntriesProvider> provider8) {
        return new OptFacialRecognitionBaseActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectFacialPassConfiguration(OptFacialRecognitionBaseActivity optFacialRecognitionBaseActivity, FacialPassConfiguration facialPassConfiguration) {
        optFacialRecognitionBaseActivity.facialPassConfiguration = facialPassConfiguration;
    }

    public static void injectFacialPassEnvironment(OptFacialRecognitionBaseActivity optFacialRecognitionBaseActivity, FacialPassEnvironment facialPassEnvironment) {
        optFacialRecognitionBaseActivity.facialPassEnvironment = facialPassEnvironment;
    }

    public static void injectHybridNavigationEntriesProvider(OptFacialRecognitionBaseActivity optFacialRecognitionBaseActivity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        optFacialRecognitionBaseActivity.hybridNavigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public void injectMembers(OptFacialRecognitionBaseActivity optFacialRecognitionBaseActivity) {
        BaseActivity_MembersInjector.injectBus(optFacialRecognitionBaseActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(optFacialRecognitionBaseActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(optFacialRecognitionBaseActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(optFacialRecognitionBaseActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(optFacialRecognitionBaseActivity, this.crashHelperProvider.get());
        injectFacialPassConfiguration(optFacialRecognitionBaseActivity, this.facialPassConfigurationProvider.get());
        injectFacialPassEnvironment(optFacialRecognitionBaseActivity, this.facialPassEnvironmentProvider.get());
        injectHybridNavigationEntriesProvider(optFacialRecognitionBaseActivity, this.hybridNavigationEntriesProvider.get());
    }
}
