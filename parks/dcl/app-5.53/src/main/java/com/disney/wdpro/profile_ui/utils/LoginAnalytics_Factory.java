package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LoginAnalytics_Factory implements Factory<LoginAnalytics> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;

    public LoginAnalytics_Factory(Provider<AnalyticsHelper> provider, Provider<AuthenticationManager> provider2, Provider<Context> provider3) {
        this.analyticsHelperProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.contextProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LoginAnalytics get() {
        return newInstance(this.analyticsHelperProvider.get(), this.authenticationManagerProvider.get(), this.contextProvider.get());
    }

    public static LoginAnalytics_Factory create(Provider<AnalyticsHelper> provider, Provider<AuthenticationManager> provider2, Provider<Context> provider3) {
        return new LoginAnalytics_Factory(provider, provider2, provider3);
    }

    public static LoginAnalytics newInstance(AnalyticsHelper analyticsHelper, AuthenticationManager authenticationManager, Context context) {
        return new LoginAnalytics(analyticsHelper, authenticationManager, context);
    }
}
