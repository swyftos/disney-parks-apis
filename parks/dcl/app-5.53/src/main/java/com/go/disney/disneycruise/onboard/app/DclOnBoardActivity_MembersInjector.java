package com.go.disney.disneycruise.onboard.app;

import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardActivity_MembersInjector implements MembersInjector<DclOnBoardActivity> {
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider2;
    private final Provider<ShipConnectivityLiveData> connectivityLiveDataProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<GlobalEagleViewModelFactory> globalEagleViewModelFactoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<VoyageStateManager> stateManagerProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclOnBoardActivity_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<BannerHelper> bannerHelperProvider2, Provider<ShipConnectivityLiveData> connectivityLiveDataProvider, Provider<VoyageStateManager> stateManagerProvider, Provider<GuestData> guestDataProvider, Provider<GlobalEagleViewModelFactory> globalEagleViewModelFactoryProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.bannerHelperProvider2 = bannerHelperProvider2;
        this.connectivityLiveDataProvider = connectivityLiveDataProvider;
        this.stateManagerProvider = stateManagerProvider;
        this.guestDataProvider = guestDataProvider;
        this.globalEagleViewModelFactoryProvider = globalEagleViewModelFactoryProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
    }

    public void injectMembers(DclOnBoardActivity instance) {
        DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider2.get());
        injectConnectivityLiveData(instance, (ShipConnectivityLiveData) this.connectivityLiveDataProvider.get());
        injectStateManager(instance, (VoyageStateManager) this.stateManagerProvider.get());
        injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        injectGlobalEagleViewModelFactory(instance, (GlobalEagleViewModelFactory) this.globalEagleViewModelFactoryProvider.get());
        injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        injectDclApplicationGlobalActionListener(instance, (DclApplicationGlobalActionListener) this.dclApplicationGlobalActionListenerProvider.get());
    }

    public static MembersInjector<DclOnBoardActivity> create(Provider<BannerHelper> bannerHelperProvider, Provider<BannerHelper> bannerHelperProvider2, Provider<ShipConnectivityLiveData> connectivityLiveDataProvider, Provider<VoyageStateManager> stateManagerProvider, Provider<GuestData> guestDataProvider, Provider<GlobalEagleViewModelFactory> globalEagleViewModelFactoryProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        return new DclOnBoardActivity_MembersInjector(bannerHelperProvider, bannerHelperProvider2, connectivityLiveDataProvider, stateManagerProvider, guestDataProvider, globalEagleViewModelFactoryProvider, voyageShipDataProvider, dclApplicationGlobalActionListenerProvider);
    }

    public static void injectBannerHelper(DclOnBoardActivity instance, BannerHelper bannerHelper) {
        instance.bannerHelper = bannerHelper;
    }

    public static void injectConnectivityLiveData(DclOnBoardActivity instance, ShipConnectivityLiveData connectivityLiveData) {
        instance.connectivityLiveData = connectivityLiveData;
    }

    public static void injectStateManager(DclOnBoardActivity instance, VoyageStateManager stateManager) {
        instance.stateManager = stateManager;
    }

    public static void injectGuestData(DclOnBoardActivity instance, GuestData guestData) {
        instance.guestData = guestData;
    }

    public static void injectGlobalEagleViewModelFactory(DclOnBoardActivity instance, GlobalEagleViewModelFactory globalEagleViewModelFactory) {
        instance.globalEagleViewModelFactory = globalEagleViewModelFactory;
    }

    public static void injectVoyageShipData(DclOnBoardActivity instance, VoyageShipData voyageShipData) {
        instance.voyageShipData = voyageShipData;
    }

    public static void injectDclApplicationGlobalActionListener(DclOnBoardActivity instance, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        instance.dclApplicationGlobalActionListener = dclApplicationGlobalActionListener;
    }
}
