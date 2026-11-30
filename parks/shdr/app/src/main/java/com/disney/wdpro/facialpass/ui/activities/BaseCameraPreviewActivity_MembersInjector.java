package com.disney.wdpro.facialpass.ui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaseCameraPreviewActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacialPassEnvironment> facialPassEnvironmentProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public BaseCameraPreviewActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassEnvironment> provider6, Provider<ACPUtils> provider7) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.facialPassEnvironmentProvider = provider6;
        this.acpUtilsProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassEnvironment> provider6, Provider<ACPUtils> provider7) {
        return new BaseCameraPreviewActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectAcpUtils(BaseCameraPreviewActivity baseCameraPreviewActivity, ACPUtils aCPUtils) {
        baseCameraPreviewActivity.acpUtils = aCPUtils;
    }

    public static void injectFacialPassEnvironment(BaseCameraPreviewActivity baseCameraPreviewActivity, FacialPassEnvironment facialPassEnvironment) {
        baseCameraPreviewActivity.facialPassEnvironment = facialPassEnvironment;
    }

    public void injectMembers(BaseCameraPreviewActivity baseCameraPreviewActivity) {
        BaseActivity_MembersInjector.injectBus(baseCameraPreviewActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(baseCameraPreviewActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(baseCameraPreviewActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(baseCameraPreviewActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(baseCameraPreviewActivity, this.crashHelperProvider.get());
        injectFacialPassEnvironment(baseCameraPreviewActivity, this.facialPassEnvironmentProvider.get());
        injectAcpUtils(baseCameraPreviewActivity, this.acpUtilsProvider.get());
    }
}
