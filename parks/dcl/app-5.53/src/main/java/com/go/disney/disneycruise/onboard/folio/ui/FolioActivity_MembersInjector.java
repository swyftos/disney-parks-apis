package com.go.disney.disneycruise.onboard.folio.ui;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioActivity_MembersInjector implements MembersInjector<FolioActivity> {
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider2;
    private final Provider<ShipConnectivityLiveData> connectivityLiveDataProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<GlobalEagleViewModelFactory> globalEagleViewModelFactoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<VoyageStateManager> stateManagerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private FolioActivity_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<BannerHelper> bannerHelperProvider2, Provider<ShipConnectivityLiveData> connectivityLiveDataProvider, Provider<VoyageStateManager> stateManagerProvider, Provider<GuestData> guestDataProvider, Provider<GlobalEagleViewModelFactory> globalEagleViewModelFactoryProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<ViewModelProvider.Factory> viewModelFactoryProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.bannerHelperProvider2 = bannerHelperProvider2;
        this.connectivityLiveDataProvider = connectivityLiveDataProvider;
        this.stateManagerProvider = stateManagerProvider;
        this.guestDataProvider = guestDataProvider;
        this.globalEagleViewModelFactoryProvider = globalEagleViewModelFactoryProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
    }

    public void injectMembers(FolioActivity instance) {
        DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclOnBoardActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider2.get());
        DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(instance, (ShipConnectivityLiveData) this.connectivityLiveDataProvider.get());
        DclOnBoardActivity_MembersInjector.injectStateManager(instance, (VoyageStateManager) this.stateManagerProvider.get());
        DclOnBoardActivity_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(instance, (GlobalEagleViewModelFactory) this.globalEagleViewModelFactoryProvider.get());
        DclOnBoardActivity_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(instance, (DclApplicationGlobalActionListener) this.dclApplicationGlobalActionListenerProvider.get());
        injectViewModelFactory(instance, (ViewModelProvider.Factory) this.viewModelFactoryProvider.get());
    }

    public static MembersInjector<FolioActivity> create(Provider<BannerHelper> bannerHelperProvider, Provider<BannerHelper> bannerHelperProvider2, Provider<ShipConnectivityLiveData> connectivityLiveDataProvider, Provider<VoyageStateManager> stateManagerProvider, Provider<GuestData> guestDataProvider, Provider<GlobalEagleViewModelFactory> globalEagleViewModelFactoryProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<ViewModelProvider.Factory> viewModelFactoryProvider) {
        return new FolioActivity_MembersInjector(bannerHelperProvider, bannerHelperProvider2, connectivityLiveDataProvider, stateManagerProvider, guestDataProvider, globalEagleViewModelFactoryProvider, voyageShipDataProvider, dclApplicationGlobalActionListenerProvider, viewModelFactoryProvider);
    }

    public static void injectViewModelFactory(FolioActivity instance, ViewModelProvider.Factory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
