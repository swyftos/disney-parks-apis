package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiClient;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiService;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinRemoteDataSource;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclOnBoardPinModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ%\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0011J\u001d\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018J%\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/di/DclOnBoardPinModule;", "", "<init>", "()V", "providePinRemoteDataSource", "Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinRemoteDataSource;", "pinApiClient", "Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinApiClient;", "providePinRemoteDataSource$dcl_onboard_pin_release", "providePinViewModelFactory", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModelFactory;", "pinRepository", "Lcom/go/disney/disneycruise/onboard/pin/data/PinRepository;", "refreshSchedulerLiveData", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "providePinViewModelFactory$dcl_onboard_pin_release", "providePinApiService", "Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinApiService;", "configBaseProxy", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "providePinApiService$dcl_onboard_pin_release", "providePinApiClient", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "pinApiService", "providePinApiClient$dcl_onboard_pin_release", "providePinAnalytics", "Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "providePinAnalytics$dcl_onboard_pin_release", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class DclOnBoardPinModule {
    @Provides
    @DclOnBoardPinScope
    public final PinRemoteDataSource providePinRemoteDataSource$dcl_onboard_pin_release(PinApiClient pinApiClient) {
        Intrinsics.checkNotNullParameter(pinApiClient, "pinApiClient");
        return new PinRemoteDataSource(pinApiClient);
    }

    @Provides
    public final PinViewModelFactory providePinViewModelFactory$dcl_onboard_pin_release(PinRepository pinRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        Intrinsics.checkNotNullParameter(pinRepository, "pinRepository");
        Intrinsics.checkNotNullParameter(refreshSchedulerLiveData, "refreshSchedulerLiveData");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        return new PinViewModelFactory(pinRepository, refreshSchedulerLiveData, shipConnectivityLiveData);
    }

    @Provides
    public final PinApiService providePinApiService$dcl_onboard_pin_release(ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper) {
        Intrinsics.checkNotNullParameter(configBaseProxy, "configBaseProxy");
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Object objCreateService = retrofitHelper.createService(configBaseProxy.getGuestBaseUrl(), PinApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreateService, "createService(...)");
        return (PinApiService) objCreateService;
    }

    @Provides
    @DclOnBoardPinScope
    public final PinApiClient providePinApiClient$dcl_onboard_pin_release(RemoteConfig remoteConfig, GuestData guestData, PinApiService pinApiService) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(pinApiService, "pinApiService");
        return new PinApiClient(remoteConfig, guestData, pinApiService);
    }

    @Provides
    @DclOnBoardPinScope
    public final PinAnalytics providePinAnalytics$dcl_onboard_pin_release(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        return new PinAnalytics(dclOnBoardAnalyticsHelper);
    }
}
