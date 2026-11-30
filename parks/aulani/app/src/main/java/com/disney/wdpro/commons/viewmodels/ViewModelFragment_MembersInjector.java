package com.disney.wdpro.commons.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ViewModelFragment_MembersInjector<V> implements MembersInjector<ViewModelFragment<V>> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public ViewModelFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
    }

    public static <V> MembersInjector<ViewModelFragment<V>> create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6) {
        return new ViewModelFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public void injectMembers(ViewModelFragment<V> viewModelFragment) {
        BaseFragment_MembersInjector.injectBus(viewModelFragment, (StickyEventBus) this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(viewModelFragment, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(viewModelFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(viewModelFragment, (CrashHelper) this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(viewModelFragment, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        injectViewModelFactory(viewModelFragment, (ViewModelProvider.Factory) this.viewModelFactoryProvider.get());
    }

    public static <V> void injectViewModelFactory(ViewModelFragment<V> viewModelFragment, ViewModelProvider.Factory factory) {
        viewModelFragment.viewModelFactory = factory;
    }
}
