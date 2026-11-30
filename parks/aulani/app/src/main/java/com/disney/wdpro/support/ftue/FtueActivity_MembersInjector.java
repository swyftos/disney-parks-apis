package com.disney.wdpro.support.ftue;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueActivity_MembersInjector implements MembersInjector<FtueActivity> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<LocationSettingsHelper> locationSettingsProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelProviderFactoryProvider;

    public FtueActivity_MembersInjector(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider, Provider<ViewModelProvider.Factory> viewModelProviderFactoryProvider, Provider<LocationSettingsHelper> locationSettingsProvider) {
        this.busProvider = busProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.crashHelperProvider = crashHelperProvider;
        this.viewModelProviderFactoryProvider = viewModelProviderFactoryProvider;
        this.locationSettingsProvider = locationSettingsProvider;
    }

    public static MembersInjector<FtueActivity> create(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider, Provider<ViewModelProvider.Factory> viewModelProviderFactoryProvider, Provider<LocationSettingsHelper> locationSettingsProvider) {
        return new FtueActivity_MembersInjector(busProvider, authenticationManagerProvider, navigationListenerProvider, analyticsHelperProvider, crashHelperProvider, viewModelProviderFactoryProvider, locationSettingsProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FtueActivity instance) {
        BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(instance, (CrashHelper) this.crashHelperProvider.get());
        injectViewModelProviderFactory(instance, (ViewModelProvider.Factory) this.viewModelProviderFactoryProvider.get());
        injectLocationSettings(instance, (LocationSettingsHelper) this.locationSettingsProvider.get());
    }

    public static void injectViewModelProviderFactory(FtueActivity instance, ViewModelProvider.Factory viewModelProviderFactory) {
        instance.viewModelProviderFactory = viewModelProviderFactory;
    }

    public static void injectLocationSettings(FtueActivity instance, LocationSettingsHelper locationSettings) {
        instance.locationSettings = locationSettings;
    }
}
