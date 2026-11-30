package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.guestphotolib.services.GuestImageHttpClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanCancelDSPFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<GuestImageHttpClient> guestImageHttpClientProvider;
    private final Provider<GuestPhotoEnvironment> guestPhotoEnvironmentProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyPlanCancelDSPFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<MyPlanRevampNavigationEntriesProvider> provider8, Provider<GuestPhotoEnvironment> provider9, Provider<GuestImageHttpClient> provider10, Provider<MyPlanTrackingHelper> provider11) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.viewModelFactoryProvider = provider7;
        this.myPlanRevampNavigationEntriesProvider = provider8;
        this.guestPhotoEnvironmentProvider = provider9;
        this.guestImageHttpClientProvider = provider10;
        this.myPlanTrackingHelperProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<MyPlanRevampNavigationEntriesProvider> provider8, Provider<GuestPhotoEnvironment> provider9, Provider<GuestImageHttpClient> provider10, Provider<MyPlanTrackingHelper> provider11) {
        return new MyPlanCancelDSPFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(MyPlanCancelDSPFragment myPlanCancelDSPFragment, ACPUtils aCPUtils) {
        myPlanCancelDSPFragment.acpUtils = aCPUtils;
    }

    public static void injectGuestImageHttpClient(MyPlanCancelDSPFragment myPlanCancelDSPFragment, GuestImageHttpClient guestImageHttpClient) {
        myPlanCancelDSPFragment.guestImageHttpClient = guestImageHttpClient;
    }

    public static void injectGuestPhotoEnvironment(MyPlanCancelDSPFragment myPlanCancelDSPFragment, GuestPhotoEnvironment guestPhotoEnvironment) {
        myPlanCancelDSPFragment.guestPhotoEnvironment = guestPhotoEnvironment;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(MyPlanCancelDSPFragment myPlanCancelDSPFragment, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        myPlanCancelDSPFragment.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanTrackingHelper(MyPlanCancelDSPFragment myPlanCancelDSPFragment, MyPlanTrackingHelper myPlanTrackingHelper) {
        myPlanCancelDSPFragment.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectViewModelFactory(MyPlanCancelDSPFragment myPlanCancelDSPFragment, ViewModelProvider.Factory factory) {
        myPlanCancelDSPFragment.viewModelFactory = factory;
    }

    public void injectMembers(MyPlanCancelDSPFragment myPlanCancelDSPFragment) {
        BaseFragment_MembersInjector.injectBus(myPlanCancelDSPFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(myPlanCancelDSPFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(myPlanCancelDSPFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(myPlanCancelDSPFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(myPlanCancelDSPFragment, this.navigationListenerProvider.get());
        injectAcpUtils(myPlanCancelDSPFragment, this.acpUtilsProvider.get());
        injectViewModelFactory(myPlanCancelDSPFragment, this.viewModelFactoryProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(myPlanCancelDSPFragment, this.myPlanRevampNavigationEntriesProvider.get());
        injectGuestPhotoEnvironment(myPlanCancelDSPFragment, this.guestPhotoEnvironmentProvider.get());
        injectGuestImageHttpClient(myPlanCancelDSPFragment, this.guestImageHttpClientProvider.get());
        injectMyPlanTrackingHelper(myPlanCancelDSPFragment, this.myPlanTrackingHelperProvider.get());
    }
}
