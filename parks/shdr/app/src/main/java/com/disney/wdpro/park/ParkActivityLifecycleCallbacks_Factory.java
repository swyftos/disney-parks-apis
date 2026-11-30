package com.disney.wdpro.park;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkActivityLifecycleCallbacks_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<ACPAPIClient> acpapiClientProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AppConfiguration> appConfigurationProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Set<Class<? extends BaseActivity>>> excludedClassSetProvider;
    private final Provider<ShareServiceManager> shareServiceManagerProvider;

    public ParkActivityLifecycleCallbacks_Factory(Provider<AnalyticsHelper> provider, Provider<AppConfiguration> provider2, Provider<Set<Class<? extends BaseActivity>>> provider3, Provider<ACPAPIClient> provider4, Provider<ACPUtils> provider5, Provider<AuthenticationManager> provider6, Provider<ShareServiceManager> provider7) {
        this.analyticsHelperProvider = provider;
        this.appConfigurationProvider = provider2;
        this.excludedClassSetProvider = provider3;
        this.acpapiClientProvider = provider4;
        this.acpUtilsProvider = provider5;
        this.authenticationManagerProvider = provider6;
        this.shareServiceManagerProvider = provider7;
    }

    public static ParkActivityLifecycleCallbacks_Factory create(Provider<AnalyticsHelper> provider, Provider<AppConfiguration> provider2, Provider<Set<Class<? extends BaseActivity>>> provider3, Provider<ACPAPIClient> provider4, Provider<ACPUtils> provider5, Provider<AuthenticationManager> provider6, Provider<ShareServiceManager> provider7) {
        return new ParkActivityLifecycleCallbacks_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ParkActivityLifecycleCallbacks newParkActivityLifecycleCallbacks(Lazy lazy, AppConfiguration appConfiguration, Set<Class<? extends BaseActivity>> set, ACPAPIClient aCPAPIClient, ACPUtils aCPUtils, AuthenticationManager authenticationManager, ShareServiceManager shareServiceManager) {
        return new ParkActivityLifecycleCallbacks(lazy, appConfiguration, set, aCPAPIClient, aCPUtils, authenticationManager, shareServiceManager);
    }

    public static ParkActivityLifecycleCallbacks provideInstance(Provider<AnalyticsHelper> provider, Provider<AppConfiguration> provider2, Provider<Set<Class<? extends BaseActivity>>> provider3, Provider<ACPAPIClient> provider4, Provider<ACPUtils> provider5, Provider<AuthenticationManager> provider6, Provider<ShareServiceManager> provider7) {
        return new ParkActivityLifecycleCallbacks(DoubleCheck.lazy(provider), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get());
    }

    @Override // javax.inject.Provider
    public ParkActivityLifecycleCallbacks get() {
        return provideInstance(this.analyticsHelperProvider, this.appConfigurationProvider, this.excludedClassSetProvider, this.acpapiClientProvider, this.acpUtilsProvider, this.authenticationManagerProvider, this.shareServiceManagerProvider);
    }
}
