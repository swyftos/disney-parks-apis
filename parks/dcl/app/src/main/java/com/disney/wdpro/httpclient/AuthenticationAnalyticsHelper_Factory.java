package com.disney.wdpro.httpclient;

import com.disney.wdpro.analytics.CrashHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class AuthenticationAnalyticsHelper_Factory implements Factory<AuthenticationAnalyticsHelper> {
    private final Provider<CrashHelper> crashHelperProvider;

    public AuthenticationAnalyticsHelper_Factory(Provider<CrashHelper> provider) {
        this.crashHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public AuthenticationAnalyticsHelper get() {
        return newInstance(this.crashHelperProvider.get());
    }

    public static AuthenticationAnalyticsHelper_Factory create(Provider<CrashHelper> provider) {
        return new AuthenticationAnalyticsHelper_Factory(provider);
    }

    public static AuthenticationAnalyticsHelper newInstance(CrashHelper crashHelper) {
        return new AuthenticationAnalyticsHelper(crashHelper);
    }
}
