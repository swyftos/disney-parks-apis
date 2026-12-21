package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AuthenticationMainViewModelFactory_Factory implements Factory<AuthenticationMainViewModelFactory> {
    private final Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<MyAccountAnalytics> myAccountAnalyticsProvider;
    private final Provider<PinAnalytics> pinAnalyticsProvider;
    private final Provider<ShipMessagesManager> shipMessagesManagerProvider;

    private AuthenticationMainViewModelFactory_Factory(Provider<PinAnalytics> pinAnalyticsProvider, Provider<GuestData> guestDataProvider, Provider<ShipMessagesManager> shipMessagesManagerProvider, Provider<MyAccountAnalytics> myAccountAnalyticsProvider, Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider) {
        this.pinAnalyticsProvider = pinAnalyticsProvider;
        this.guestDataProvider = guestDataProvider;
        this.shipMessagesManagerProvider = shipMessagesManagerProvider;
        this.myAccountAnalyticsProvider = myAccountAnalyticsProvider;
        this.atHomeToOnboardEmbarkingProvider = atHomeToOnboardEmbarkingProvider;
    }

    @Override // javax.inject.Provider
    public AuthenticationMainViewModelFactory get() {
        return newInstance(this.pinAnalyticsProvider.get(), this.guestDataProvider.get(), this.shipMessagesManagerProvider.get(), this.myAccountAnalyticsProvider.get(), this.atHomeToOnboardEmbarkingProvider.get());
    }

    public static AuthenticationMainViewModelFactory_Factory create(Provider<PinAnalytics> pinAnalyticsProvider, Provider<GuestData> guestDataProvider, Provider<ShipMessagesManager> shipMessagesManagerProvider, Provider<MyAccountAnalytics> myAccountAnalyticsProvider, Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider) {
        return new AuthenticationMainViewModelFactory_Factory(pinAnalyticsProvider, guestDataProvider, shipMessagesManagerProvider, myAccountAnalyticsProvider, atHomeToOnboardEmbarkingProvider);
    }

    public static AuthenticationMainViewModelFactory newInstance(PinAnalytics pinAnalytics, GuestData guestData, ShipMessagesManager shipMessagesManager, MyAccountAnalytics myAccountAnalytics, AtHomeToOnboardEmbarking atHomeToOnboardEmbarking) {
        return new AuthenticationMainViewModelFactory(pinAnalytics, guestData, shipMessagesManager, myAccountAnalytics, atHomeToOnboardEmbarking);
    }
}
