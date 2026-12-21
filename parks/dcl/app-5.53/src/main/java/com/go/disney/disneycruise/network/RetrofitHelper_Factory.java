package com.go.disney.disneycruise.network;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.network.interceptors.ResponseErrorInterceptor;
import com.go.disney.disneycruise.network.interceptors.ShipValidationInterceptor;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.List;
import okhttp3.Cache;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class RetrofitHelper_Factory implements Factory<RetrofitHelper> {
    private final Provider<NetworkConnectionHelper> connectionHelperProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<NetworkPreferences> networkPreferencesProvider;
    private final Provider<Cache> okHttpCacheProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<ProxyConfigurations> proxyConfigurationsProvider;
    private final Provider<List<Interceptor>> requestIdentifiersInterceptorsProvider;
    private final Provider<ResponseErrorInterceptor> responseErrorInterceptorProvider;
    private final Provider<ShipValidationInterceptor> shipValidationInterceptorProvider;

    private RetrofitHelper_Factory(Provider<ParkAppConfiguration> provider, Provider<GtmConfig> provider2, Provider<Cache> provider3, Provider<NetworkConnectionHelper> provider4, Provider<ProxyConfigurations> provider5, Provider<NetworkPreferences> provider6, Provider<List<Interceptor>> provider7, Provider<ResponseErrorInterceptor> provider8, Provider<ShipValidationInterceptor> provider9) {
        this.parkAppConfigurationProvider = provider;
        this.gtmConfigProvider = provider2;
        this.okHttpCacheProvider = provider3;
        this.connectionHelperProvider = provider4;
        this.proxyConfigurationsProvider = provider5;
        this.networkPreferencesProvider = provider6;
        this.requestIdentifiersInterceptorsProvider = provider7;
        this.responseErrorInterceptorProvider = provider8;
        this.shipValidationInterceptorProvider = provider9;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RetrofitHelper m1154get() {
        return newInstance((ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (Cache) this.okHttpCacheProvider.get(), (NetworkConnectionHelper) this.connectionHelperProvider.get(), (ProxyConfigurations) this.proxyConfigurationsProvider.get(), (NetworkPreferences) this.networkPreferencesProvider.get(), (List) this.requestIdentifiersInterceptorsProvider.get(), (ResponseErrorInterceptor) this.responseErrorInterceptorProvider.get(), (ShipValidationInterceptor) this.shipValidationInterceptorProvider.get());
    }

    public static RetrofitHelper_Factory create(Provider<ParkAppConfiguration> provider, Provider<GtmConfig> provider2, Provider<Cache> provider3, Provider<NetworkConnectionHelper> provider4, Provider<ProxyConfigurations> provider5, Provider<NetworkPreferences> provider6, Provider<List<Interceptor>> provider7, Provider<ResponseErrorInterceptor> provider8, Provider<ShipValidationInterceptor> provider9) {
        return new RetrofitHelper_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static RetrofitHelper newInstance(ParkAppConfiguration parkAppConfiguration, GtmConfig gtmConfig, Cache cache, NetworkConnectionHelper networkConnectionHelper, ProxyConfigurations proxyConfigurations, NetworkPreferences networkPreferences, List<Interceptor> list, ResponseErrorInterceptor responseErrorInterceptor, ShipValidationInterceptor shipValidationInterceptor) {
        return new RetrofitHelper(parkAppConfiguration, gtmConfig, cache, networkConnectionHelper, proxyConfigurations, networkPreferences, list, responseErrorInterceptor, shipValidationInterceptor);
    }
}
