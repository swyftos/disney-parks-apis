package com.disney.wdpro.facialpass.ui.views;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facialpass.di.FacialNavigationEntriesProvider;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacialWebView_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacialPassEnvironment> facialPassEnvironmentProvider;
    private final Provider<FacialNavigationEntriesProvider> navigationEntriesProvider;

    public FacialWebView_MembersInjector(Provider<FacialPassEnvironment> provider, Provider<AnalyticsHelper> provider2, Provider<FacialNavigationEntriesProvider> provider3) {
        this.facialPassEnvironmentProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.navigationEntriesProvider = provider3;
    }

    public static MembersInjector create(Provider<FacialPassEnvironment> provider, Provider<AnalyticsHelper> provider2, Provider<FacialNavigationEntriesProvider> provider3) {
        return new FacialWebView_MembersInjector(provider, provider2, provider3);
    }

    public static void injectAnalyticsHelper(FacialWebView facialWebView, AnalyticsHelper analyticsHelper) {
        facialWebView.analyticsHelper = analyticsHelper;
    }

    public static void injectFacialPassEnvironment(FacialWebView facialWebView, FacialPassEnvironment facialPassEnvironment) {
        facialWebView.facialPassEnvironment = facialPassEnvironment;
    }

    public static void injectNavigationEntriesProvider(FacialWebView facialWebView, FacialNavigationEntriesProvider facialNavigationEntriesProvider) {
        facialWebView.navigationEntriesProvider = facialNavigationEntriesProvider;
    }

    public void injectMembers(FacialWebView facialWebView) {
        injectFacialPassEnvironment(facialWebView, this.facialPassEnvironmentProvider.get());
        injectAnalyticsHelper(facialWebView, this.analyticsHelperProvider.get());
        injectNavigationEntriesProvider(facialWebView, this.navigationEntriesProvider.get());
    }
}
