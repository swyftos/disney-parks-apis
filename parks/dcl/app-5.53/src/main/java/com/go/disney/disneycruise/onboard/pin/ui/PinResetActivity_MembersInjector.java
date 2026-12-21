package com.go.disney.disneycruise.onboard.pin.ui;

import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PinResetActivity_MembersInjector implements MembersInjector<PinResetActivity> {
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider2;
    private final Provider<ShipConnectivityLiveData> connectivityLiveDataProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<GlobalEagleViewModelFactory> globalEagleViewModelFactoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<PinAnalytics> pinAnalyticsProvider;
    private final Provider<VoyageStateManager> stateManagerProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private PinResetActivity_MembersInjector(Provider<BannerHelper> provider, Provider<BannerHelper> provider2, Provider<ShipConnectivityLiveData> provider3, Provider<VoyageStateManager> provider4, Provider<GuestData> provider5, Provider<GlobalEagleViewModelFactory> provider6, Provider<VoyageShipData> provider7, Provider<DclApplicationGlobalActionListener> provider8, Provider<PinAnalytics> provider9) {
        this.bannerHelperProvider = provider;
        this.bannerHelperProvider2 = provider2;
        this.connectivityLiveDataProvider = provider3;
        this.stateManagerProvider = provider4;
        this.guestDataProvider = provider5;
        this.globalEagleViewModelFactoryProvider = provider6;
        this.voyageShipDataProvider = provider7;
        this.dclApplicationGlobalActionListenerProvider = provider8;
        this.pinAnalyticsProvider = provider9;
    }

    public void injectMembers(PinResetActivity pinResetActivity) {
        DclBaseActivity_MembersInjector.injectBannerHelper(pinResetActivity, (BannerHelper) this.bannerHelperProvider.get());
        DclOnBoardActivity_MembersInjector.injectBannerHelper(pinResetActivity, (BannerHelper) this.bannerHelperProvider2.get());
        DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(pinResetActivity, (ShipConnectivityLiveData) this.connectivityLiveDataProvider.get());
        DclOnBoardActivity_MembersInjector.injectStateManager(pinResetActivity, (VoyageStateManager) this.stateManagerProvider.get());
        DclOnBoardActivity_MembersInjector.injectGuestData(pinResetActivity, (GuestData) this.guestDataProvider.get());
        DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(pinResetActivity, (GlobalEagleViewModelFactory) this.globalEagleViewModelFactoryProvider.get());
        DclOnBoardActivity_MembersInjector.injectVoyageShipData(pinResetActivity, (VoyageShipData) this.voyageShipDataProvider.get());
        DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(pinResetActivity, (DclApplicationGlobalActionListener) this.dclApplicationGlobalActionListenerProvider.get());
        injectPinAnalytics(pinResetActivity, (PinAnalytics) this.pinAnalyticsProvider.get());
    }

    public static MembersInjector<PinResetActivity> create(Provider<BannerHelper> provider, Provider<BannerHelper> provider2, Provider<ShipConnectivityLiveData> provider3, Provider<VoyageStateManager> provider4, Provider<GuestData> provider5, Provider<GlobalEagleViewModelFactory> provider6, Provider<VoyageShipData> provider7, Provider<DclApplicationGlobalActionListener> provider8, Provider<PinAnalytics> provider9) {
        return new PinResetActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectPinAnalytics(PinResetActivity pinResetActivity, PinAnalytics pinAnalytics) {
        pinResetActivity.pinAnalytics = pinAnalytics;
    }
}
