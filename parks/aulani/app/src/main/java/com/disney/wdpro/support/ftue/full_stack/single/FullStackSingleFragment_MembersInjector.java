package com.disney.wdpro.support.ftue.full_stack.single;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.viewmodels.ViewModelFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import com.disney.wdpro.support.ftue.FtueFragment_MembersInjector;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FullStackSingleFragment_MembersInjector implements MembersInjector<FullStackSingleFragment> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FtueActionHelper> ftueActionHelperProvider;
    private final Provider<ActivityResultLauncherRegistration> launcherRegistrationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PermissionsUtil> permissionsUtilProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryAndViewModelProviderFactoryProvider;

    public FullStackSingleFragment_MembersInjector(Provider<StickyEventBus> busProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<CrashHelper> crashHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<ViewModelProvider.Factory> viewModelFactoryAndViewModelProviderFactoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<ActivityResultLauncherRegistration> launcherRegistrationProvider) {
        this.busProvider = busProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.crashHelperProvider = crashHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.viewModelFactoryAndViewModelProviderFactoryProvider = viewModelFactoryAndViewModelProviderFactoryProvider;
        this.ftueActionHelperProvider = ftueActionHelperProvider;
        this.permissionsUtilProvider = permissionsUtilProvider;
        this.launcherRegistrationProvider = launcherRegistrationProvider;
    }

    public static MembersInjector<FullStackSingleFragment> create(Provider<StickyEventBus> busProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<CrashHelper> crashHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<ViewModelProvider.Factory> viewModelFactoryAndViewModelProviderFactoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<ActivityResultLauncherRegistration> launcherRegistrationProvider) {
        return new FullStackSingleFragment_MembersInjector(busProvider, analyticsHelperProvider, authenticationManagerProvider, crashHelperProvider, navigationListenerProvider, viewModelFactoryAndViewModelProviderFactoryProvider, ftueActionHelperProvider, permissionsUtilProvider, launcherRegistrationProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FullStackSingleFragment instance) {
        BaseFragment_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(instance, (CrashHelper) this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        ViewModelFragment_MembersInjector.injectViewModelFactory(instance, (ViewModelProvider.Factory) this.viewModelFactoryAndViewModelProviderFactoryProvider.get());
        FtueFragment_MembersInjector.injectFtueActionHelper(instance, (FtueActionHelper) this.ftueActionHelperProvider.get());
        FtueFragment_MembersInjector.injectPermissionsUtil(instance, (PermissionsUtil) this.permissionsUtilProvider.get());
        FtueFragment_MembersInjector.injectLauncherRegistration(instance, (ActivityResultLauncherRegistration) this.launcherRegistrationProvider.get());
        injectViewModelProviderFactory(instance, (ViewModelProvider.Factory) this.viewModelFactoryAndViewModelProviderFactoryProvider.get());
    }

    public static void injectViewModelProviderFactory(FullStackSingleFragment instance, ViewModelProvider.Factory viewModelProviderFactory) {
        instance.viewModelProviderFactory = viewModelProviderFactory;
    }
}
