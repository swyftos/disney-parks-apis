package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtilityWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CacheTTlConfigUtil_Factory implements Factory<CacheTTlConfigUtil> {
    private final Provider<Context> appContextProvider;
    private final Provider<SharedPreferenceUtilityWrapper> sharedPreferenceUtilityWrapperProvider;

    public CacheTTlConfigUtil_Factory(Provider<Context> provider, Provider<SharedPreferenceUtilityWrapper> provider2) {
        this.appContextProvider = provider;
        this.sharedPreferenceUtilityWrapperProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CacheTTlConfigUtil m423get() {
        return provideInstance(this.appContextProvider, this.sharedPreferenceUtilityWrapperProvider);
    }

    public static CacheTTlConfigUtil provideInstance(Provider<Context> provider, Provider<SharedPreferenceUtilityWrapper> provider2) {
        return new CacheTTlConfigUtil((Context) provider.get(), (SharedPreferenceUtilityWrapper) provider2.get());
    }

    public static CacheTTlConfigUtil_Factory create(Provider<Context> provider, Provider<SharedPreferenceUtilityWrapper> provider2) {
        return new CacheTTlConfigUtil_Factory(provider, provider2);
    }

    public static CacheTTlConfigUtil newCacheTTlConfigUtil(Context context, SharedPreferenceUtilityWrapper sharedPreferenceUtilityWrapper) {
        return new CacheTTlConfigUtil(context, sharedPreferenceUtilityWrapper);
    }
}
