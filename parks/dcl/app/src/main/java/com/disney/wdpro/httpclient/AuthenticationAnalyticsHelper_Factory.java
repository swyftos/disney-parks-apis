package com.disney.wdpro.httpclient;

import com.disney.wdpro.analytics.CrashHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class AuthenticationAnalyticsHelper_Factory implements Factory<AuthenticationAnalyticsHelper> {
    private final Provider<CrashHelper> crashHelperProvider;

    public AuthenticationAnalyticsHelper_Factory(Provider<CrashHelper> provider) {
        this.crashHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationAnalyticsHelper m9733get() {
        return newInstance((CrashHelper) this.crashHelperProvider.get());
    }

    public static AuthenticationAnalyticsHelper_Factory create(Provider<CrashHelper> provider) {
        return new AuthenticationAnalyticsHelper_Factory(provider);
    }

    public static AuthenticationAnalyticsHelper newInstance(CrashHelper crashHelper) {
        return new AuthenticationAnalyticsHelper(crashHelper);
    }
}
