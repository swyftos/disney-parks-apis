package com.go.disney.disneycruise.app.navigation.viewmodels;

import android.app.Application;
import com.go.disney.disneycruise.analytics.ShipTimeAnalytics;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.data.repository.ShipNetworkServiceRepository;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ShipNetworkViewModel_Factory implements Factory<ShipNetworkViewModel> {
    private final Provider<Application> applicationProvider;
    private final Provider<DclCommonsComponent> dclCommonsComponentProvider;
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
    private final Provider<ShipNetworkServiceRepository> shipNetworkServiceRepositoryProvider;
    private final Provider<ShipTimeAnalytics> shipTimeAnalyticsProvider;

    private ShipNetworkViewModel_Factory(Provider<ShipNetworkServiceRepository> provider, Provider<GtmConfig> provider2, Provider<NetworkConnectionHelper> provider3, Provider<DclCommonsComponent> provider4, Provider<CoroutineDispatcher> provider5, Provider<ShipTimeAnalytics> provider6, Provider<GuestData> provider7, Provider<Application> provider8) {
        this.shipNetworkServiceRepositoryProvider = provider;
        this.gtmConfigProvider = provider2;
        this.networkConnectionHelperProvider = provider3;
        this.dclCommonsComponentProvider = provider4;
        this.defaultDispatcherProvider = provider5;
        this.shipTimeAnalyticsProvider = provider6;
        this.guestDataProvider = provider7;
        this.applicationProvider = provider8;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipNetworkViewModel m43get() {
        return newInstance((ShipNetworkServiceRepository) this.shipNetworkServiceRepositoryProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get(), (DclCommonsComponent) this.dclCommonsComponentProvider.get(), (CoroutineDispatcher) this.defaultDispatcherProvider.get(), (ShipTimeAnalytics) this.shipTimeAnalyticsProvider.get(), (GuestData) this.guestDataProvider.get(), (Application) this.applicationProvider.get());
    }

    public static ShipNetworkViewModel_Factory create(Provider<ShipNetworkServiceRepository> provider, Provider<GtmConfig> provider2, Provider<NetworkConnectionHelper> provider3, Provider<DclCommonsComponent> provider4, Provider<CoroutineDispatcher> provider5, Provider<ShipTimeAnalytics> provider6, Provider<GuestData> provider7, Provider<Application> provider8) {
        return new ShipNetworkViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static ShipNetworkViewModel newInstance(ShipNetworkServiceRepository shipNetworkServiceRepository, GtmConfig gtmConfig, NetworkConnectionHelper networkConnectionHelper, DclCommonsComponent dclCommonsComponent, CoroutineDispatcher coroutineDispatcher, ShipTimeAnalytics shipTimeAnalytics, GuestData guestData, Application application) {
        return new ShipNetworkViewModel(shipNetworkServiceRepository, gtmConfig, networkConnectionHelper, dclCommonsComponent, coroutineDispatcher, shipTimeAnalytics, guestData, application);
    }
}
