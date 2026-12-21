package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtilityWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CacheTTlConfigUtil_Factory implements Factory<CacheTTlConfigUtil> {
    private final Provider<Context> appContextProvider;
    private final Provider<SharedPreferenceUtilityWrapper> sharedPreferenceUtilityWrapperProvider;

    public CacheTTlConfigUtil_Factory(Provider<Context> provider, Provider<SharedPreferenceUtilityWrapper> provider2) {
        this.appContextProvider = provider;
        this.sharedPreferenceUtilityWrapperProvider = provider2;
    }

    @Override // javax.inject.Provider
    public CacheTTlConfigUtil get() {
        return newInstance(this.appContextProvider.get(), this.sharedPreferenceUtilityWrapperProvider.get());
    }

    public static CacheTTlConfigUtil_Factory create(Provider<Context> provider, Provider<SharedPreferenceUtilityWrapper> provider2) {
        return new CacheTTlConfigUtil_Factory(provider, provider2);
    }

    public static CacheTTlConfigUtil newInstance(Context context, SharedPreferenceUtilityWrapper sharedPreferenceUtilityWrapper) {
        return new CacheTTlConfigUtil(context, sharedPreferenceUtilityWrapper);
    }
}
