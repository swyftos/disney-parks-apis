package com.disney.wdpro.support.ftue;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.viewmodels.ViewModelFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueFragment_MembersInjector<T extends FtueViewModel> implements MembersInjector<FtueFragment<T>> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FtueActionHelper> ftueActionHelperProvider;
    private final Provider<ActivityResultLauncherRegistration> launcherRegistrationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PermissionsUtil> permissionsUtilProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public FtueFragment_MembersInjector(Provider<StickyEventBus> busProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<CrashHelper> crashHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<ViewModelProvider.Factory> viewModelFactoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<ActivityResultLauncherRegistration> launcherRegistrationProvider) {
        this.busProvider = busProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.crashHelperProvider = crashHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.ftueActionHelperProvider = ftueActionHelperProvider;
        this.permissionsUtilProvider = permissionsUtilProvider;
        this.launcherRegistrationProvider = launcherRegistrationProvider;
    }

    public static <T extends FtueViewModel> MembersInjector<FtueFragment<T>> create(Provider<StickyEventBus> busProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<CrashHelper> crashHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<ViewModelProvider.Factory> viewModelFactoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<ActivityResultLauncherRegistration> launcherRegistrationProvider) {
        return new FtueFragment_MembersInjector(busProvider, analyticsHelperProvider, authenticationManagerProvider, crashHelperProvider, navigationListenerProvider, viewModelFactoryProvider, ftueActionHelperProvider, permissionsUtilProvider, launcherRegistrationProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FtueFragment<T> instance) {
        BaseFragment_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(instance, (CrashHelper) this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        ViewModelFragment_MembersInjector.injectViewModelFactory(instance, (ViewModelProvider.Factory) this.viewModelFactoryProvider.get());
        injectFtueActionHelper(instance, (FtueActionHelper) this.ftueActionHelperProvider.get());
        injectPermissionsUtil(instance, (PermissionsUtil) this.permissionsUtilProvider.get());
        injectLauncherRegistration(instance, (ActivityResultLauncherRegistration) this.launcherRegistrationProvider.get());
    }

    public static <T extends FtueViewModel> void injectFtueActionHelper(FtueFragment<T> instance, FtueActionHelper ftueActionHelper) {
        instance.ftueActionHelper = ftueActionHelper;
    }

    public static <T extends FtueViewModel> void injectPermissionsUtil(FtueFragment<T> instance, PermissionsUtil permissionsUtil) {
        instance.permissionsUtil = permissionsUtil;
    }

    public static <T extends FtueViewModel> void injectLauncherRegistration(FtueFragment<T> instance, ActivityResultLauncherRegistration launcherRegistration) {
        instance.launcherRegistration = launcherRegistration;
    }
}
